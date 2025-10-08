package k43;

import android.util.Pair;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.h7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.core.Table;
import com.tencent.wcdb.orm.Field;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import ph5.b0;
import wk5.n0;

/* loaded from: classes10.dex */
public final class d {

    /* renamed from: a */
    public static final d f286250a = new d();

    /* renamed from: b */
    public static final oh5.g f286251b = oh5.h.a(a.f286247d);

    /* renamed from: c */
    public static final List f286252c = b0.c(new Pair("DeviceFileExtInfo", da5.a.f209571b));

    /* renamed from: d */
    public static final oh5.g f286253d = oh5.h.a(c.f286249d);

    /* renamed from: e */
    public static final oh5.g f286254e = oh5.h.a(b.f286248d);

    public final void a(long j16, String str, Integer num) {
        try {
            if (c()) {
                d().deleteObjects(da5.a.f209572c.eq(g(j16, str, num)));
            } else {
                Table tableD = d();
                Field field = da5.a.f209572c;
                tableD.deleteObjects(field.eq(g(j16, str, num)));
                d().deleteObjects(field.eq(g(j16, str, null)));
            }
        } catch (Exception e16) {
            m2.j("MicroMsg.DeviceFileExtInfoDBProvider", "[delete] by msgId:" + j16 + ", talker: " + str + ", fileType: " + num + ", e:" + e16.getMessage(), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final da5.l b(long j16, String talker, int i16) {
        kotlin.jvm.internal.o.g(talker, "talker");
        try {
            if (c()) {
                return (da5.l) d().getFirstObject(da5.a.f209572c.eq(g(j16, talker, Integer.valueOf(i16))));
            }
            Table tableD = d();
            Field field = da5.a.f209572c;
            da5.l lVar = (da5.l) tableD.getFirstObject(field.eq(g(j16, talker, Integer.valueOf(i16))));
            return lVar == null ? (da5.l) d().getFirstObject(field.eq(g(j16, talker, null))) : lVar;
        } catch (Exception e16) {
            m2.j("MicroMsg.DeviceFileExtInfoDBProvider", "[get] by msgId:" + j16 + ", talker: " + talker + ", fileType: " + i16 + ", e:" + e16.getMessage(), null);
            return null;
        }
    }

    public final boolean c() {
        return ((Boolean) ((oh5.n) f286254e).getValue()).booleanValue();
    }

    public final Table d() {
        return (Table) ((oh5.n) f286253d).getValue();
    }

    public final void e(da5.l info) {
        kotlin.jvm.internal.o.g(info, "info");
        try {
            String str = info.f209669a;
            boolean z16 = false;
            if (!(str == null || str.length() == 0)) {
                String str2 = info.f209671c;
                if (!(str2 == null || str2.length() == 0)) {
                    z16 = true;
                }
            }
            if (z16) {
                d().insertOrReplaceObject(info);
                return;
            }
            m2.e("MicroMsg.DeviceFileExtInfoDBProvider", "[insert] invalid, info = " + info, null);
        } catch (Exception e16) {
            m2.e("MicroMsg.DeviceFileExtInfoDBProvider", "[insert] e:" + e16.getMessage(), null);
        }
    }

    public final int f(da5.l lVar) {
        Long l16;
        if (lVar != null) {
            Boolean deleted = lVar.f209672d;
            kotlin.jvm.internal.o.f(deleted, "deleted");
            if (deleted.booleanValue()) {
                return -1;
            }
            try {
                if (w6.k(lVar.f209671c)) {
                    try {
                        x8.v1(w6.F(lVar.f209671c));
                        return 0;
                    } catch (Exception e16) {
                        StringBuilder sb6 = new StringBuilder("[get] openRead error, e:");
                        sb6.append(e16.getMessage());
                        sb6.append(", ");
                        Throwable cause = e16.getCause();
                        sb6.append(cause != null ? cause.getMessage() : null);
                        m2.e("MicroMsg.DeviceFileExtInfoDBProvider", sb6.toString(), null);
                        if (!h7.a(a3.f181960a) || ((l16 = lVar.f209675g) != null && l16.longValue() == 0)) {
                            boolean z16 = x8.f182599a;
                            return -2;
                        }
                        boolean z17 = x8.f182599a;
                        return 1;
                    }
                }
            } catch (Throwable th6) {
                boolean z18 = x8.f182599a;
                throw th6;
            }
        }
        return -1;
    }

    public final String g(long j16, String str, Integer num) throws NoSuchAlgorithmException {
        byte[] bytes;
        if (j16 <= 0) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            return "";
        }
        if (str == null || n0.K(str)) {
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            return "";
        }
        if (str != null) {
            bytes = str.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        } else {
            bytes = null;
        }
        String strG = rj.k.g(bytes);
        if ((strG != null ? strG.length() : 0) < 3) {
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            return "";
        }
        if (!c() && num == null) {
            return j16 + '_' + strG;
        }
        return j16 + '_' + strG + '_' + num;
    }
}

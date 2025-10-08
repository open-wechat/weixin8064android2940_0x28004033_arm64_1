package qu4;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import rg0.j1;
import wk5.n0;
import wq4.dw3;
import wq4.ew3;

/* loaded from: classes10.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f340413a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f340414b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f340415c;

    /* renamed from: d, reason: collision with root package name */
    public static final String f340416d;

    /* renamed from: e, reason: collision with root package name */
    public static final ew3 f340417e;

    /* renamed from: f, reason: collision with root package name */
    public static final ew3 f340418f;

    /* renamed from: g, reason: collision with root package name */
    public static int f340419g;

    /* renamed from: h, reason: collision with root package name */
    public static di5.a f340420h;

    static {
        String string;
        e eVar = new e();
        f340413a = eVar;
        if (a3.q()) {
            string = eVar.a();
        } else {
            Bundle bundle = (Bundle) d0.f(a3.f181961b, null, b.class);
            string = bundle != null ? bundle.getString("data") : null;
            if (string == null) {
                string = "";
            }
        }
        f340414b = string;
        String str = string + "recommend.proto";
        f340415c = str;
        f340416d = string + "history.proto";
        ew3 ew3Var = new ew3();
        f340417e = ew3Var;
        f340418f = new ew3();
        byte[] bArrO = w6.O(str, 0, -1);
        if (bArrO != null) {
            if (!(bArrO.length == 0)) {
                try {
                    ew3Var.parseFrom(bArrO);
                } catch (Exception e16) {
                    m2.n("MicroMsg.LensInfoUserCache", e16, "", new Object[0]);
                }
                m2.j("MicroMsg.LensInfoUserCache", "parseRecommend: " + str + ' ' + ew3Var.f398555d.size(), null);
            }
        }
        ew3 ew3Var2 = f340418f;
        String str2 = f340416d;
        byte[] bArrO2 = w6.O(str2, 0, -1);
        if (bArrO2 != null) {
            if (!(bArrO2.length == 0)) {
                try {
                    ew3Var2.parseFrom(bArrO2);
                } catch (Exception e17) {
                    m2.n("MicroMsg.LensInfoUserCache", e17, "", new Object[0]);
                }
                LinkedList lensInfoList = ew3Var2.f398555d;
                o.f(lensInfoList, "lensInfoList");
                ArrayList arrayList = new ArrayList();
                for (Object obj : lensInfoList) {
                    String str3 = ((dw3) obj).f397704d;
                    if (!(str3 == null || n0.K(str3))) {
                        arrayList.add(obj);
                    }
                }
                LinkedList linkedList = ew3Var2.f398555d;
                linkedList.clear();
                linkedList.addAll(arrayList);
                m2.j("MicroMsg.LensInfoUserCache", "parseHistory: " + str2 + ' ' + linkedList.size(), null);
            }
        }
    }

    public final String a() {
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_STICKER_USER_CACHE_DIR_STRING;
        Object objM = r2VarD.m(y2Var, null);
        String str = objM instanceof String ? (String) objM : null;
        if (x8.K0(str)) {
            str = "lens_" + System.currentTimeMillis();
            j1.u().d().x(y2Var, str);
        }
        return vj0.b.h() + "sticker/data/" + str + '/';
    }

    public final void b() {
        di5.a aVar = f340420h;
        if (aVar != null) {
            aVar.invoke();
        }
        ew3 ew3Var = f340418f;
        byte[] byteArray = ew3Var.toByteArray();
        w6.v(f340414b);
        w6.S(f340416d, byteArray);
        m2.j("MicroMsg.LensInfoUserCache", "saveHistory: " + ew3Var.f398555d.size(), null);
    }

    public final void c(List list) {
        o.g(list, "list");
        ew3 ew3Var = f340417e;
        ew3Var.f398555d.clear();
        ew3Var.f398555d.addAll(list);
        byte[] byteArray = ew3Var.toByteArray();
        w6.v(f340414b);
        w6.S(f340415c, byteArray);
        m2.j("MicroMsg.LensInfoUserCache", "saveRecommend: " + ew3Var.f398555d.size(), null);
    }
}

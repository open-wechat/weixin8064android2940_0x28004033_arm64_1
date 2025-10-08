package qy1;

import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import rj.j;
import rj.l;

/* loaded from: classes8.dex */
public class b {

    /* renamed from: d, reason: collision with root package name */
    public static b f340908d;

    /* renamed from: a, reason: collision with root package name */
    public final j f340909a = new l(50);

    /* renamed from: b, reason: collision with root package name */
    public String f340910b = null;

    /* renamed from: c, reason: collision with root package name */
    public String f340911c = null;

    public static b f() {
        if (f340908d == null) {
            f340908d = new b();
        }
        return f340908d;
    }

    public List a() {
        String[] strArrB;
        ArrayList arrayList = new ArrayList();
        r4 r4VarD = d();
        if (r4VarD != null && (strArrB = r4VarD.b()) != null && strArrB.length > 0) {
            for (String str : strArrB) {
                String string = r4VarD.getString(str, "");
                if (!x8.K0(string)) {
                    a aVar = new a();
                    if (aVar.a(string)) {
                        arrayList.add(aVar);
                    }
                }
            }
        }
        return arrayList;
    }

    public int b(String str, String str2, PString pString) {
        int i16;
        a aVarG;
        HashMap mapB;
        int i17 = 0;
        try {
            i16 = e().getInt(str, 0);
        } catch (Exception unused) {
            i16 = 0;
        }
        if (i16 > 0 && (aVarG = g(i16)) != null && aVarG.c() && (mapB = aVarG.B()) != null && !mapB.isEmpty()) {
            String str3 = (String) mapB.get(str);
            pString.value = str3;
            if (!x8.K0(str3)) {
                i17 = aVarG.f340896d;
            }
        }
        if (i17 <= 0) {
            pString.value = str2;
        }
        return i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public qy1.a c(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 0
            com.tencent.mm.sdk.platformtools.r4 r1 = r5.e()     // Catch: java.lang.Exception -> L9
            int r0 = r1.getInt(r6, r0)     // Catch: java.lang.Exception -> L9
        L9:
            r6 = 0
            if (r0 <= 0) goto L51
            com.tencent.mm.sdk.platformtools.r4 r1 = r5.d()
            if (r1 != 0) goto L13
            goto L47
        L13:
            rj.j r2 = r5.f340909a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            com.tencent.mm.sdk.platformtools.u2 r2 = (com.tencent.mm.sdk.platformtools.u2) r2
            java.lang.Object r3 = r2.get(r3)
            qy1.a r3 = (qy1.a) r3
            if (r3 == 0) goto L24
            goto L48
        L24:
            java.lang.String r3 = java.lang.String.valueOf(r0)
            java.lang.String r4 = ""
            java.lang.String r1 = r1.getString(r3, r4)
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r3 != 0) goto L47
            qy1.a r3 = new qy1.a
            r3.<init>()
            boolean r1 = r3.a(r1)
            if (r1 == 0) goto L47
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.put(r0, r3)
            goto L48
        L47:
            r3 = r6
        L48:
            if (r3 == 0) goto L51
            boolean r0 = r3.c()
            if (r0 == 0) goto L51
            return r3
        L51:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: qy1.b.c(java.lang.String):qy1.a");
    }

    public r4 d() {
        int iM = d.g().m();
        if (iM == 0) {
            return null;
        }
        String str = iM + "_WxExptAppIdMmkv";
        if (!x8.D0(this.f340910b, str)) {
            m2.j("MicroMsg.ExptAppManager", "%s get exptId mmkv change uin old[%s] new[%s]", hashCode() + "", this.f340910b, str);
            this.f340910b = str;
            ((l) this.f340909a).clear();
        }
        return r4.H(this.f340910b);
    }

    public r4 e() {
        int iM = d.g().m();
        if (iM == 0) {
            return null;
        }
        String str = iM + "_WxExptAppKeyMmkv";
        if (!x8.D0(this.f340911c, str)) {
            m2.j("MicroMsg.ExptAppManager", "%s get exptKey mmkv change uin old[%s] new[%s]", hashCode() + "", this.f340911c, str);
            this.f340911c = str;
            ((l) this.f340909a).clear();
        }
        return r4.H(this.f340911c);
    }

    public a g(int i16) {
        r4 r4VarD = d();
        if (r4VarD == null) {
            return null;
        }
        String string = r4VarD.getString(String.valueOf(i16), "");
        if (!x8.K0(string)) {
            a aVar = new a();
            if (aVar.a(string)) {
                return aVar;
            }
        }
        return null;
    }
}

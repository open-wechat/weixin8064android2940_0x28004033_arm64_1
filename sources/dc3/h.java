package dc3;

import ah0.v;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wq4.kr2;
import wq4.lk2;
import wq4.nk2;

/* loaded from: classes9.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f209969a = oh5.h.a(g.f209968d);

    public final String a(lk2 lk2Var, kr2 kr2Var) {
        try {
            m2.j("MicroMsg.NewLife.NewLifeSyncHandler", "createBase64CoverRedDotInfo() called with: ctrlInfo = " + lk2Var + ", showInfo = " + kr2Var, null);
            cc3.a aVar = new cc3.a();
            String str = lk2Var != null ? lk2Var.f404138h : null;
            if (str == null) {
                str = "";
            }
            aVar.w(str);
            aVar.m(lk2Var != null ? lk2Var.f404135e : 0);
            aVar.p(kr2Var.f403373e);
            if (lk2Var != null) {
                nk2 nk2Var = new nk2();
                com.tencent.mm.protobuf.g gVar = lk2Var.f404136f;
                nk2Var.parseFrom(gVar != null ? gVar.f181696a : null);
                aVar.r(v.t(nk2Var.getLong(3)));
            }
            String str2 = lk2Var != null ? lk2Var.f404147t : null;
            if (str2 == null) {
                str2 = "";
            }
            aVar.o(str2);
            String str3 = kr2Var.f403378m;
            if (str3 == null) {
                str3 = "";
            }
            aVar.s(str3);
            String str4 = kr2Var.f403377i;
            if (str4 == null) {
                str4 = "";
            }
            aVar.t(str4);
            aVar.u(kr2Var.f403372d);
            aVar.k(lk2Var != null ? lk2Var.f404153z : 0);
            String string = aVar.toJson().toString();
            o.f(string, "toString(...)");
            m2.j("MicroMsg.NewLife.NewLifeSyncHandler", "createBase64CoverRedDotInfo: ".concat(string), null);
            byte[] bytes = string.getBytes(wk5.c.f393260a);
            o.f(bytes, "getBytes(...)");
            String strEncodeToString = Base64.encodeToString(bytes, 2);
            o.f(strEncodeToString, "encodeToString(...)");
            return strEncodeToString;
        } catch (Exception e16) {
            m2.n("MicroMsg.NewLife.NewLifeSyncHandler", e16, "createBase64CoverRedDotInfo exception", new Object[0]);
            return "";
        }
    }
}

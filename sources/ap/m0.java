package ap;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.LinkedList;
import rd5.t0;
import wq4.al2;
import wq4.fj2;
import wq4.il4;

/* loaded from: classes2.dex */
public abstract class m0 {
    public static void a(i iVar, String username, long j16, String objectNonceId, boolean z16, String str, int i16, di5.l lVar, di5.l lVar2, int i17, Object obj) {
        boolean z17 = (i17 & 8) != 0 ? false : z16;
        String clientId = (i17 & 16) != 0 ? "" : str;
        int i18 = (i17 & 32) != 0 ? 0 : i16;
        di5.l lVar3 = (i17 & 64) != 0 ? null : lVar;
        di5.l lVar4 = (i17 & 128) == 0 ? lVar2 : null;
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(clientId, "clientId");
        ah0.v.S(new zo.l(username, j16, objectNonceId, z17, clientId, i18).j(), new j(lVar3, lVar4, j16));
    }

    public static final void b(i iVar, LinkedList objectIds, al2 contextObj, int i16, int i17, di5.l lVar, di5.l lVar2) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(objectIds, "objectIds");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        new zo.e(objectIds, contextObj, i16, i17).j().i(new l(lVar, lVar2, iVar, contextObj));
    }

    public static final void c(i iVar, al2 al2Var, String finderUsername, il4 item, di5.l lVar, di5.l lVar2) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(item, "item");
        ah0.v.S(new zo.g(al2Var, finderUsername, item).j(), new n(lVar, lVar2));
    }

    public static final void d(i iVar, String userName, long j16, al2 al2Var, long j17, long j18, com.tencent.mm.protobuf.g lastBuffer, int i16, long j19, di5.l lVar, di5.l lVar2, di5.a aVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(lastBuffer, "lastBuffer");
        ah0.v.S(new zo.k(userName, j16, al2Var, j17, j18, lastBuffer, i16, j19, aVar).j(), new q(lVar, lVar2));
    }

    public static void e(i iVar, int i16, int i17, String username, Boolean bool, di5.q qVar, di5.l lVar, int i18, Object obj) {
        if ((i18 & 8) != 0) {
            bool = null;
        }
        if ((i18 & 16) != 0) {
            qVar = null;
        }
        if ((i18 & 32) != 0) {
            lVar = null;
        }
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(username, "username");
        zo.y yVar = new zo.y(i16, i17, username, bool);
        ah0.v.S(yVar.j(), new u(qVar, yVar, lVar));
    }

    public static final void f(i iVar, String userName, int i16, long j16, long j17, al2 contextObj, di5.l lVar, di5.l lVar2) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        new zo.m0(userName, i16, j16, j17, contextObj).j().i(new x(lVar, lVar2));
    }

    public static final void g(i iVar, String filePath, int i16, String str, int i17, androidx.lifecycle.y yVar, di5.q qVar, di5.l lVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        boolean z16 = true;
        if (filePath.length() == 0) {
            m2.e("requestFinderUploadHeadImg", "filePath is null", null);
            if (lVar != null) {
                lVar.invoke(null);
                return;
            }
            return;
        }
        m2.j("requestFinderUploadHeadImg", "filePath " + filePath + " and size: " + x8.e0(w6.l(filePath)) + " total:" + w6.l(filePath), null);
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = 20;
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            ((t0) t0.f344539d).p(new a0(filePath, i16, lVar, yVar, f0Var, qVar));
        } else {
            i(filePath, i16, lVar, yVar, f0Var, qVar, str, i17, 0);
        }
    }

    public static final void i(String str, int i16, di5.l lVar, androidx.lifecycle.y yVar, kotlin.jvm.internal.f0 f0Var, di5.q qVar, String str2, int i17, int i18) {
        ((t0) t0.f344539d).p(new d0(str, i18, i16, str2, i17, lVar, yVar, f0Var, qVar));
    }

    public static void j(i iVar, String userName, String str, String str2, String str3, long j16, int i16, di5.l lVar, di5.l lVar2, int i17, Object obj) {
        String eventName = (i17 & 2) != 0 ? "" : str;
        String eventDesc = (i17 & 4) != 0 ? "" : str2;
        String coverUrl = (i17 & 8) == 0 ? str3 : "";
        long j17 = (i17 & 16) != 0 ? 0L : j16;
        int i18 = (i17 & 32) != 0 ? 0 : i16;
        di5.l lVar3 = (i17 & 64) != 0 ? null : lVar;
        di5.l lVar4 = (i17 & 128) == 0 ? lVar2 : null;
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(eventName, "eventName");
        kotlin.jvm.internal.o.g(eventDesc, "eventDesc");
        kotlin.jvm.internal.o.g(coverUrl, "coverUrl");
        ah0.v.S(new zo.k0(userName, eventName, eventDesc, coverUrl, j17, i18).j(), new i0(lVar3, lVar4));
    }

    public static final void k(i iVar, al2 contextObj, com.tencent.mm.protobuf.g gVar, long j16, float f16, float f17, int i16, fj2 fj2Var, di5.l lVar, di5.l lVar2) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        ah0.v.S(new zo.l0(contextObj, 1, gVar, j16, f16, f17, 0, 0, i16, fj2Var).j(), new j0(lVar, lVar2, iVar, i16));
    }
}

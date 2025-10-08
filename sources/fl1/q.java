package fl1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;
import wq4.kx6;

/* loaded from: classes6.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final q f231303a = new q();

    public final kx6 a(String webId, String str) {
        byte[] bArrJ;
        kotlin.jvm.internal.o.g(webId, "webId");
        p pVar = p.f231301a;
        boolean z16 = str == null || str.length() == 0;
        y3 y3Var = p.f231302b;
        if (!z16 && !y3Var.m(webId)) {
            webId = "";
            String strS = y3Var.s(str, "");
            if (strS != null) {
                webId = strS;
            }
        }
        Object obj = null;
        if (!(webId.length() > 0)) {
            return null;
        }
        r4 r4Var = (r4) y3Var.d(webId);
        if (r4Var != null && r4Var.f(webId) && (bArrJ = r4Var.j(webId)) != null) {
            if (!(bArrJ.length == 0)) {
                try {
                    Object objNewInstance = kx6.class.newInstance();
                    ((com.tencent.mm.protobuf.f) objNewInstance).parseFrom(bArrJ);
                    obj = (com.tencent.mm.protobuf.f) objNewInstance;
                } catch (Exception e16) {
                    m2.n("MultiProcessMMKV.decodeProtoBuffer", e16, "decode ProtoBuffer", new Object[0]);
                }
            }
        }
        return (kx6) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String b(java.lang.String r13, java.lang.String r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fl1.q.b(java.lang.String, java.lang.String, boolean):java.lang.String");
    }
}

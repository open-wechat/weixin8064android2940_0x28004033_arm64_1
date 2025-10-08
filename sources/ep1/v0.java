package ep1;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class v0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public static v0 f222870e;

    /* renamed from: d, reason: collision with root package name */
    public final Map f222871d = new HashMap();

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof r1) {
            r1 r1Var = (r1) n1Var;
            Map map = this.f222871d;
            u0 u0Var = (u0) ((HashMap) map).get(n1Var);
            if (u0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.F2fGetPayUrlManager", "no match callback", null);
                return;
            }
            if (i16 == 0 && i17 == 0) {
                ((hp1.g1) u0Var).a(true, r1Var.f222833e);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.F2fGetPayUrlManager", "net error: %s", r1Var);
                ((hp1.g1) u0Var).a(false, r1Var.f222833e);
            }
            ((HashMap) map).remove(n1Var);
        }
    }
}

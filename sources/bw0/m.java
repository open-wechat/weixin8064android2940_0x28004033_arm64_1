package bw0;

import aw0.k3;
import aw0.m2;
import aw0.n3;
import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes7.dex */
public class m implements j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        q3 q3Var;
        n3 n3VarCa = m2.Ca();
        if (!n3VarCa.f9832e || (q3Var = n3VarCa.f9831d) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoService", "onSceneEnd error!, handler or thread is null!", null);
        } else {
            q3Var.post(new k3(n3VarCa, n1Var, i16, i17));
        }
    }
}

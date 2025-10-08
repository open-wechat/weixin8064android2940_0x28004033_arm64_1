package n50;

import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes.dex */
public class j implements j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (rg0.j1.a()) {
            Object[] objArr = new Object[4];
            objArr[0] = Integer.valueOf(n1Var == null ? -1 : n1Var.getType());
            objArr[1] = Integer.valueOf(i16);
            objArr[2] = Integer.valueOf(i17);
            objArr[3] = str;
            m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv onIDKeyCallback onSceneEnd[%d][%d, %d, %s]", objArr);
            if (i16 == 0 && i17 == 0) {
                ((t0) t0.f344539d).g(new i(this));
            }
        }
    }
}

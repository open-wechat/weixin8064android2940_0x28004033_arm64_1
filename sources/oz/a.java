package oz;

import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class a implements j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        oy1.e.Hb().getClass();
        m2.j("MicroMsg.ExptService.Write", "scene[%d] errType[%d] errCode[%d] errMsg[%s]", Integer.valueOf(n1Var.hashCode()), Integer.valueOf(i16), Integer.valueOf(i17), str);
    }
}

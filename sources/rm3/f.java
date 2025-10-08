package rm3;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import java.util.LinkedList;
import wq4.mr4;

/* loaded from: classes9.dex */
public class f extends iy2.a implements e {
    public f(String str, String str2, boolean z16) {
        this.f275091i = "rtosconfig";
        this.f275088f = str;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str2);
        sb6.append(z.f182626k ? "_arm64-v8a" : "_armeabi-v7a");
        this.f275089g = sb6.toString();
        LinkedList linkedListC = iy2.f.c();
        this.f275090h = linkedListC;
        mr4 mr4Var = new mr4();
        mr4Var.f405113d = "patchId";
        mr4Var.f405114e = r4.G().getString("patch_id", "").toString();
        linkedListC.add(mr4Var);
        this.f275094o = !z16 ? 1 : 0;
    }

    @Override // iy2.a, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        m2.j("MicroMsg.Rtos.NetSceneCheckSoRes", "doScene type:%s, baseId:%s, patchId:%s, scene:%d", this.f275091i, this.f275088f, this.f275089g, Integer.valueOf(this.f275094o));
        return super.doScene(sVar, u0Var);
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Rtos.NetSceneCheckSoRes", "errType:%d errCode:%d errMsg:%s ", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f275087e.onSceneEnd(i17, i18, str, this);
    }
}

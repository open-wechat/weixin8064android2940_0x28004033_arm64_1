package az2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.ipcall.model.IPCallSvrNotifyListener;
import com.tencent.mm.plugin.ipcall.model.q;

/* loaded from: classes13.dex */
public class e extends ty2.b implements q {

    /* renamed from: f */
    public IPCallSvrNotifyListener f10462f = null;

    @Override // ty2.b
    public int[] d() {
        return new int[0];
    }

    @Override // ty2.b
    public int e() {
        return 8;
    }

    @Override // ty2.b
    public void g() {
        this.f10462f.dead();
    }

    @Override // ty2.b
    public void h() {
        IPCallSvrNotifyListener iPCallSvrNotifyListener = new IPCallSvrNotifyListener();
        this.f10462f = iPCallSvrNotifyListener;
        iPCallSvrNotifyListener.f133990d = this;
        iPCallSvrNotifyListener.alive();
    }

    @Override // ty2.b
    public void i(ty2.g gVar) {
    }

    @Override // ty2.b, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
    }
}

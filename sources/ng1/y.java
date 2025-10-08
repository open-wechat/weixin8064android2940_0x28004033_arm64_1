package ng1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import qg1.f0;
import rd5.t0;

/* loaded from: classes14.dex */
public class y implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f311134d;

    public y(d0 d0Var) {
        this.f311134d = d0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        f0 f0Var = (f0) ((hg1.i) n1Var).S();
        if (f0Var.f336754d != 2) {
            return;
        }
        qg1.u uVar = f0Var.f336758h;
        this.f311134d.f311063e.addAll(uVar.f336862o);
        this.f311134d.f311062d.addAll(uVar.f336861n);
        m2.j("MicroMsg.RecoverPCServer", "MediaSize:[%d / %d], digestSize: [%d / %d]", Integer.valueOf(this.f311134d.f311063e.size()), Integer.valueOf(this.f311134d.f311062d.size()), Integer.valueOf(uVar.f336857g), Integer.valueOf(uVar.f336856f));
        if (this.f311134d.f311063e.size() < uVar.f336857g || this.f311134d.f311062d.size() < uVar.f336856f) {
            m2.j("MicroMsg.RecoverPCServer", "send restore info cmd again~", null);
            new og1.b(2).P();
            return;
        }
        d0 d0Var = this.f311134d;
        long j16 = uVar.f336858h;
        d0Var.f311074s = j16;
        m2.j("MicroMsg.RecoverPCServer", "down RestoreInfo complete, convDataSize:%d", Long.valueOf(j16));
        hg1.i.V(3, this);
        ((t0) t0.f344539d).g(new x(this));
    }
}

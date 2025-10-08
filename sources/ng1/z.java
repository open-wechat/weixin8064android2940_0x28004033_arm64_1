package ng1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class z implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f311135d;

    public z(d0 d0Var) {
        this.f311135d = d0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        og1.d dVar = (og1.d) n1Var;
        m2.j("MicroMsg.RecoverPCServer", "onSceneEnd %s, %d, %d", dVar.f319470x, Integer.valueOf(i16), Integer.valueOf(i17));
        synchronized (this.f311135d.f311064f) {
            this.f311135d.f311067i.remove(dVar.f319470x);
            m2.j("MicroMsg.RecoverPCServer", "onSceneEnd left: size:%d", Integer.valueOf(this.f311135d.f311067i.size()));
            if (this.f311135d.f311067i.size() <= 10) {
                this.f311135d.f311064f.notifyAll();
            }
        }
        d0 d0Var = this.f311135d;
        int i18 = d0Var.f311077v + 1;
        d0Var.f311077v = i18;
        if (i18 % 300 == 0) {
            d0Var.e();
        }
        this.f311135d.d();
    }
}

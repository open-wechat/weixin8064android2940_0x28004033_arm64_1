package og1;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import hg1.i;
import qg1.e0;
import qg1.f0;

/* loaded from: classes14.dex */
public class b extends i {

    /* renamed from: u */
    public final e0 f319459u;

    /* renamed from: v */
    public final f0 f319460v;

    public b(int i16) {
        e0 e0Var = new e0();
        this.f319459u = e0Var;
        this.f319460v = new f0();
        e0Var.f336746d = i16;
    }

    @Override // hg1.i
    public f R() {
        return this.f319459u;
    }

    @Override // hg1.i
    public f S() {
        return this.f319460v;
    }

    @Override // hg1.i
    public void U(int i16) {
        f0 f0Var = this.f319460v;
        if (f0Var.f336755e == 0) {
            N(0, 0, "ok");
        } else {
            m2.e("MicroMsg.BakSceneCommand", " type:%d  errCode:%d", Integer.valueOf(this.f319459u.f336746d), Integer.valueOf(f0Var.f336755e));
            N(4, f0Var.f336755e, "fail");
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3;
    }
}

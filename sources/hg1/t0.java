package hg1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class t0 extends i {

    /* renamed from: u, reason: collision with root package name */
    public final qg1.q f261438u;

    /* renamed from: v, reason: collision with root package name */
    public final qg1.r f261439v;

    public t0(String str) {
        qg1.q qVar = new qg1.q();
        this.f261438u = qVar;
        this.f261439v = new qg1.r();
        m2.j("MicroMsg.BackupStartScene", "BackupStartScene, id[%s]", str);
        qVar.f336820d = str;
    }

    @Override // hg1.i
    public com.tencent.mm.protobuf.f R() {
        return this.f261438u;
    }

    @Override // hg1.i
    public com.tencent.mm.protobuf.f S() {
        return this.f261439v;
    }

    @Override // hg1.i
    public void U(int i16) {
        m2.j("MicroMsg.BackupStartScene", "onSceneEnd.", null);
        int i17 = this.f261439v.f336831g;
        if (i17 != 0) {
            N(4, i17, "BackupStartScene onSceneEnd failed");
        } else {
            N(0, i17, "BackupStartScene onSceneEnd success");
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3;
    }
}

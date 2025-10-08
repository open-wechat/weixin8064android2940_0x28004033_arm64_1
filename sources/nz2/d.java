package nz2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import wq4.k43;
import wq4.l43;

/* loaded from: classes.dex */
public class d extends n1 implements l0 {

    /* renamed from: d */
    public final o f315592d;

    /* renamed from: e */
    public u0 f315593e;

    public d() {
        l lVar = new l();
        lVar.f66574a = new k43();
        lVar.f66575b = new l43();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getcontactlabellist";
        lVar.f66577d = 639;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f315592d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f315593e = u0Var;
        return dispatch(sVar, this.f315592d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 639;
    }

    /* JADX WARN: Removed duplicated region for block: B:224:0x02d3  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r17, int r18, int r19, java.lang.String r20, com.tencent.mm.network.v0 r21, byte[] r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 741
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nz2.d.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }
}

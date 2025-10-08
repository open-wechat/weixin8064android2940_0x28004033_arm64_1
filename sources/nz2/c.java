package nz2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import wq4.k80;
import wq4.l80;

/* loaded from: classes.dex */
public class c extends n1 implements l0 {

    /* renamed from: d */
    public final o f315588d;

    /* renamed from: e */
    public u0 f315589e;

    /* renamed from: f */
    public final String f315590f;

    /* renamed from: g */
    public ArrayList f315591g = new ArrayList();

    public c(String str) {
        this.f315590f = null;
        l lVar = new l();
        lVar.f66574a = new k80();
        lVar.f66575b = new l80();
        lVar.f66576c = "/cgi-bin/micromsg-bin/delcontactlabel";
        lVar.f66577d = 636;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f315588d = lVar.a();
        this.f315590f = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f315589e = u0Var;
        o oVar = this.f315588d;
        k80 k80Var = (k80) oVar.f66620a.f66594a;
        String str = this.f315590f;
        k80Var.f402962d = str;
        if (str != null && !x8.K0(str)) {
            k80Var.f402962d = str;
            return dispatch(sVar, oVar, this);
        }
        m2.e("MicroMsg.Label.NetSceneDelContactLabel", "cpan[doScene] label id list is null.", null);
        u0Var.onSceneEnd(3, -1, "[doScene]empty label is list.", this);
        return 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 636;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f315589e.onSceneEnd(i17, i18, str, this);
    }
}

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
import wq4.cf6;
import wq4.df6;
import wq4.yu3;

/* loaded from: classes.dex */
public class f extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f315597d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f315598e;

    /* renamed from: f, reason: collision with root package name */
    public final yu3 f315599f;

    public f(int i16, String str) {
        this.f315599f = null;
        l lVar = new l();
        lVar.f66574a = new cf6();
        lVar.f66575b = new df6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/updatecontactlabel";
        lVar.f66577d = 637;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f315597d = lVar.a();
        if (i16 < 0 || x8.K0(str)) {
            return;
        }
        yu3 yu3Var = new yu3();
        this.f315599f = yu3Var;
        yu3Var.f415539e = i16;
        yu3Var.f415538d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f315598e = u0Var;
        o oVar = this.f315597d;
        cf6 cf6Var = (cf6) oVar.f66620a.f66594a;
        yu3 yu3Var = this.f315599f;
        if (yu3Var != null) {
            cf6Var.f396372d = yu3Var;
            return dispatch(sVar, oVar, this);
        }
        m2.e("MicroMsg.Label.NetSceneUpdateContactLabel", "cpan[doScene] label pair is null.", null);
        u0Var.onSceneEnd(3, -1, "[doScene]empty label pair.", this);
        return 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 637;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f315598e.onSceneEnd(i17, i18, str, this);
    }
}

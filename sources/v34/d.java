package v34;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.a76;
import wq4.b76;

/* loaded from: classes4.dex */
public class d extends f {

    /* renamed from: d, reason: collision with root package name */
    public u0 f378060d;

    /* renamed from: e, reason: collision with root package name */
    public final o f378061e;

    /* renamed from: f, reason: collision with root package name */
    public final String f378062f;

    /* renamed from: g, reason: collision with root package name */
    public final int f378063g;

    /* renamed from: h, reason: collision with root package name */
    public int f378064h;

    /* renamed from: i, reason: collision with root package name */
    public final int f378065i;

    public d(int i16, long j16, int i17, String str, int i18) {
        this.f378065i = 0;
        this.f378065i = i18;
        l lVar = new l();
        lVar.f66574a = new a76();
        lVar.f66575b = new b76();
        lVar.f66576c = "/cgi-bin/micromsg-bin/talkmicaction";
        lVar.f66577d = 334;
        lVar.f66578e = 146;
        lVar.f66579f = 1000000146;
        o oVarA = lVar.a();
        this.f378061e = oVarA;
        a76 a76Var = (a76) oVarA.f66620a.f66594a;
        a76Var.f394510d = i16;
        a76Var.f394511e = j16;
        a76Var.f394512f = i17;
        a76Var.f394513g = (int) x8.i1();
        this.f378063g = i17;
        this.f378062f = str;
        a76Var.f394514h = i18;
    }

    @Override // v34.f
    public String K() {
        return this.f378062f;
    }

    @Override // v34.f
    public int L() {
        return this.f378065i;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f378060d = u0Var;
        return dispatch(sVar, this.f378061e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 334;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 != 0 || i18 != 0) {
            this.f378060d.onSceneEnd(i17, i18, str, this);
        } else {
            this.f378064h = ((b76) this.f378061e.f66621b.f66604a).f395358d;
            this.f378060d.onSceneEnd(i17, i18, str, this);
        }
    }
}

package j24;

import aw0.m2;
import hu0.w2;

/* loaded from: classes4.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f276291d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f276292e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f276293f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f276294g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(f2 f2Var, String str, int i16, int i17) {
        super(0);
        this.f276291d = f2Var;
        this.f276292e = str;
        this.f276293f = i16;
        this.f276294g = i17;
    }

    @Override // di5.a
    public Object invoke() {
        f2 f2Var = this.f276291d;
        z14.h hVar = f2Var.f276307f;
        if (hVar != null) {
            f2Var.f276305d = v14.k0.f377867a.b(hVar);
        }
        ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
        w2 w2VarGa = m2.ga();
        String str = this.f276292e;
        int i16 = this.f276293f;
        int i17 = this.f276294g;
        int iN = w2VarGa.n(str, i16, i17, 0);
        StringBuilder sb6 = new StringBuilder("requestVideoData ");
        sb6.append(str);
        sb6.append(' ');
        sb6.append(i16);
        sb6.append(' ');
        sb6.append(i17);
        sb6.append(' ');
        e24.o oVar = f2Var.f276305d;
        sb6.append(oVar != null ? Integer.valueOf(oVar.field_cacheSize) : null);
        sb6.append(", ret:");
        sb6.append(iN);
        sb6.append(" this:");
        sb6.append(f2Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPlayProxy", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}

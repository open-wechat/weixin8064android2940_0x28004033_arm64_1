package vs0;

import com.tencent.mm.sdk.platformtools.m2;
import j1.u2;
import o2.j2;
import o2.m1;

/* loaded from: classes12.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f385820d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f385821e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f385822f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.r f385823g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.p f385824h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.p f385825i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.p f385826m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f385827n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(u2 u2Var, int i16, float f16, di5.r rVar, di5.p pVar, di5.p pVar2, di5.p pVar3, boolean z16) {
        super(2);
        this.f385820d = u2Var;
        this.f385821e = i16;
        this.f385822f = f16;
        this.f385823g = rVar;
        this.f385824h = pVar;
        this.f385825i = pVar2;
        this.f385826m = pVar3;
        this.f385827n = z16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m1 m1Var;
        int i16;
        m1 m1VarP;
        j2 SubcomposeLayout = (j2) obj;
        long j16 = ((i3.c) obj2).f266494a;
        kotlin.jvm.internal.o.g(SubcomposeLayout, "$this$SubcomposeLayout");
        o2.k0 k0Var = (o2.k0) SubcomposeLayout;
        o2.q0 q0Var = (o2.q0) ph5.n0.X(k0Var.b(4, q1.i.c(578447562, true, new m(this.f385824h))));
        m1 m1VarP2 = q0Var != null ? q0Var.p(j16) : null;
        o2.q0 q0Var2 = (o2.q0) ph5.n0.X(k0Var.b(1, q1.i.c(1921984377, true, new k(this.f385825i))));
        m1 m1VarP3 = q0Var2 != null ? q0Var2.p(j16) : null;
        u2 u2Var = this.f385820d;
        if (m1VarP2 != null && m1VarP2.w() != 0) {
            u2Var.setValue(Integer.valueOf(m1VarP2.w()));
        }
        int iW = m1VarP3 != null ? m1VarP3.w() : 0;
        int iG = i3.c.g(j16) - iW;
        int iG2 = i3.c.g(j16) - this.f385821e;
        int i17 = iW + ((int) this.f385822f);
        oh5.l lVar = (oh5.l) this.f385823g.E(Integer.valueOf(i3.c.h(j16)), Integer.valueOf(iG2), u2Var.getValue(), Integer.valueOf(iW));
        int iIntValue = ((Number) lVar.f319907d).intValue();
        float fFloatValue = ((Number) lVar.f319908e).floatValue();
        m2.j("MicroMsg.SnsTemplateUIPage", "PreviewPageStructure: " + ((Number) u2Var.getValue()).intValue() + ", " + iW + ", " + i17 + ", " + iIntValue + ", " + fFloatValue + ", [" + i3.c.h(j16) + ',' + iG2 + ']', null);
        o2.q0 q0Var3 = (o2.q0) ph5.n0.X(k0Var.b(2, q1.i.c(2016075740, true, new l(this.f385826m))));
        if (q0Var3 != null) {
            m1Var = null;
            i16 = i17;
            m1VarP = q0Var3.p(i3.c.a(j16, 0, 0, 0, Math.max(0, iIntValue), 7, null));
        } else {
            m1Var = null;
            i16 = i17;
            m1VarP = null;
        }
        o2.q0 q0Var4 = (o2.q0) ph5.n0.X(k0Var.b(3, c.f385715a));
        return o2.u0.b(SubcomposeLayout, i3.c.h(j16), i3.c.g(j16), null, new j(m1VarP, fFloatValue, this.f385827n, q0Var4 != null ? q0Var4.p(i3.c.a(j16, 0, 0, 0, i16, 7, null)) : m1Var, m1VarP2, m1VarP3, iG, j16), 4, null);
    }
}

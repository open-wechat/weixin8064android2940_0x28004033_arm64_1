package vs0;

import o2.l1;
import o2.m1;

/* loaded from: classes12.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f385794d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f385795e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f385796f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m1 f385797g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m1 f385798h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m1 f385799i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f385800m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f385801n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m1 m1Var, float f16, boolean z16, m1 m1Var2, m1 m1Var3, m1 m1Var4, int i16, long j16) {
        super(1);
        this.f385794d = m1Var;
        this.f385795e = f16;
        this.f385796f = z16;
        this.f385797g = m1Var2;
        this.f385798h = m1Var3;
        this.f385799i = m1Var4;
        this.f385800m = i16;
        this.f385801n = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m1 m1Var;
        l1 layout = (l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        m1 m1Var2 = this.f385794d;
        if (m1Var2 != null) {
            l1.b(layout, m1Var2, 0, (int) this.f385795e, 0.0f, 4, null);
        }
        if (this.f385796f && (m1Var = this.f385797g) != null) {
            l1.b(layout, m1Var, 0, i3.c.g(this.f385801n) - m1Var.f316013e, 0.0f, 4, null);
        }
        m1 m1Var3 = this.f385798h;
        if (m1Var3 != null) {
            l1.b(layout, m1Var3, 0, 0, 0.0f, 4, null);
        }
        m1 m1Var4 = this.f385799i;
        if (m1Var4 != null) {
            l1.b(layout, m1Var4, 0, this.f385800m, 0.0f, 4, null);
        }
        return oh5.f0.f319900a;
    }
}

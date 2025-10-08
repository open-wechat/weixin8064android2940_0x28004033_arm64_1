package y42;

import android.content.Context;

/* loaded from: classes4.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f429686d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f429687e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0 f429688f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f429689g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f429690h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f429691i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(kotlin.jvm.internal.c0 c0Var, Context context, l0 l0Var, c75.s0 s0Var, boolean z16, String str) {
        super(0);
        this.f429686d = c0Var;
        this.f429687e = context;
        this.f429688f = l0Var;
        this.f429689g = s0Var;
        this.f429690h = z16;
        this.f429691i = str;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f429686d.f292771d) {
            t2.L(t2.f429717a, this.f429687e, this.f429688f, 0, false, this.f429689g, 0.0f, 44, null);
        } else if (this.f429690h) {
            t2.f429717a.C(this.f429687e, this.f429691i);
        }
        return oh5.f0.f319900a;
    }
}

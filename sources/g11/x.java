package g11;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f235090d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f235091e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(AppBrandRuntime appBrandRuntime, a0 a0Var) {
        super(1);
        this.f235090d = appBrandRuntime;
        this.f235091e = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        je.k lifecycle = (je.k) obj;
        kotlin.jvm.internal.o.g(lifecycle, "$this$lifecycle");
        lifecycle.c(new w(this.f235090d, this.f235091e));
        return oh5.f0.f319900a;
    }
}

package g11;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f235088d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f235089e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AppBrandRuntime appBrandRuntime, a0 a0Var) {
        super(0);
        this.f235088d = appBrandRuntime;
        this.f235089e = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        a0.f234981d.remove(this.f235088d, this.f235089e);
        a0.f234982e.remove(this.f235088d.f70470m, this.f235088d);
        return oh5.f0.f319900a;
    }
}

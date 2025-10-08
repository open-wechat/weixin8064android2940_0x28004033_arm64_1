package cb1;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes6.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f21630d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(AppBrandRuntime appBrandRuntime) {
        super(0);
        this.f21630d = appBrandRuntime;
    }

    @Override // di5.a
    public Object invoke() {
        v vVar = this.f21630d.f70493y;
        if (vVar != null) {
            vVar.d().performClick();
        }
        return oh5.f0.f319900a;
    }
}

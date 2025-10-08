package tc1;

import androidx.lifecycle.c1;
import androidx.lifecycle.h1;
import com.tencent.mm.plugin.appbrand.ui.privacy.revoke.AppBrandUserInfoRevokePage;

/* loaded from: classes4.dex */
public final class q0 extends h1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBrandUserInfoRevokePage f363547b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f363548c;

    public q0(AppBrandUserInfoRevokePage appBrandUserInfoRevokePage, String str) {
        this.f363547b = appBrandUserInfoRevokePage;
        this.f363548c = str;
    }

    @Override // androidx.lifecycle.h1, androidx.lifecycle.f1
    public c1 a(Class modelClass) {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        if (kotlin.jvm.internal.o.b(s0.class, modelClass)) {
            return new s0(this.f363547b, this.f363548c, null);
        }
        c1 c1VarA = super.a(modelClass);
        kotlin.jvm.internal.o.f(c1VarA, "create(...)");
        return c1VarA;
    }
}

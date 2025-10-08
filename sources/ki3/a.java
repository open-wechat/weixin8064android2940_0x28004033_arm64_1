package ki3;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public abstract class a implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public final ui3.z f289929d;

    /* renamed from: e, reason: collision with root package name */
    public String f289930e;

    public a(ui3.z status, String str) {
        kotlin.jvm.internal.o.g(status, "status");
        this.f289929d = status;
        this.f289930e = str;
        status.m(this);
    }

    @Override // ki3.r2
    public String name() {
        return TextUtils.isEmpty(this.f289930e) ? getClass().getName() : this.f289930e;
    }

    public final View y(int i16) {
        Object obj = this.f289929d;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewFindViewById = ((ViewGroup) obj).findViewById(i16);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }
}

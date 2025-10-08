package rt2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes10.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f349542d;

    /* renamed from: e */
    public final /* synthetic */ h0 f349543e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(AppCompatActivity appCompatActivity, h0 h0Var) {
        super(0);
        this.f349542d = appCompatActivity;
        this.f349543e = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f349542d;
        kotlin.jvm.internal.o.g(activity, "activity");
        y0 y0Var = (y0) d05.z.f207384a.a(activity).e(y0.class);
        View childAt = this.f349543e.J3().getChildAt(y0Var != null ? y0Var.f349548m : 0);
        return Integer.valueOf(childAt != null ? childAt.getHeight() : 0);
    }
}

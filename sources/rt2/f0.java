package rt2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f349434d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(AppCompatActivity appCompatActivity) {
        super(0);
        this.f349434d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        int iA;
        AppCompatActivity activity = this.f349434d;
        kotlin.jvm.internal.o.g(activity, "activity");
        y0 y0Var = (y0) d05.z.f207384a.a(activity).e(y0.class);
        if (y0Var != null) {
            iA = y0Var.f349548m * (nk.a(y0Var.getContext()) + nk.h(y0Var.getContext()));
        } else {
            iA = 0;
        }
        return Integer.valueOf(iA);
    }
}

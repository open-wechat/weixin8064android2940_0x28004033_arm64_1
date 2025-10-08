package k83;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f287597d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(a1 a1Var) {
        super(0);
        this.f287597d = a1Var;
    }

    @Override // di5.a
    public Object invoke() {
        View viewInflate = this.f287597d.f287265d.getLayoutInflater().inflate(R.layout.f45332c35, (ViewGroup) null, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        return (ConstraintLayout) viewInflate;
    }
}

package pi3;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class u0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f327691d;

    public u0(e1 e1Var) {
        this.f327691d = e1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        int iD;
        e1 e1Var = this.f327691d;
        Object value = ((oh5.n) e1Var.f327557m).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        WeImageView weImageView = (WeImageView) value;
        boolean z16 = ((qe0.o) obj).f335922b;
        ViewGroup viewGroup = e1Var.f327553f;
        if (z16) {
            qe0.z0 z0VarF3 = e1Var.A().F3();
            int iOrdinal = z0VarF3.ordinal();
            if (iOrdinal == 0 || iOrdinal == 3) {
                e1Var.A().U3(qe0.z0.f336002e, false);
            } else {
                e1Var.A().U3(z0VarF3, false);
            }
            iD = is4.a.d(viewGroup.getContext(), R.color.ac7);
        } else {
            iD = is4.a.d(viewGroup.getContext(), R.color.f36102ac5);
        }
        weImageView.setIconColor(iD);
    }
}

package pi3;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class x0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f327702d;

    public x0(e1 e1Var) {
        this.f327702d = e1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        int iD;
        e1 e1Var = this.f327702d;
        Object value = ((oh5.n) e1Var.f327555h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        WeImageView weImageView = (WeImageView) value;
        boolean z16 = ((qe0.o) obj).f335922b;
        ViewGroup viewGroup = e1Var.f327553f;
        if (z16) {
            qe0.e eVarG3 = e1Var.A().G3();
            int iOrdinal = eVarG3.f335863a.ordinal();
            if (iOrdinal == 0 || iOrdinal == 2) {
                e1Var.A().P3(new qe0.e(qe0.h.f335879e, -707825, 2));
            } else {
                e1Var.A().P3(eVarG3);
            }
            iD = is4.a.d(viewGroup.getContext(), R.color.ac7);
        } else {
            iD = is4.a.d(viewGroup.getContext(), R.color.f36102ac5);
        }
        weImageView.setIconColor(iD);
    }
}

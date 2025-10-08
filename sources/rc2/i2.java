package rc2;

import android.widget.TextView;
import com.tencent.mm.R;
import md2.k4;
import x52.nl;

/* loaded from: classes.dex */
public final class i2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f344218d;

    public i2(j2 j2Var) {
        this.f344218d = j2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Long l16 = (Long) obj;
        Long lValueOf = Long.valueOf(((Number) nl.f420577v6.p()).intValue());
        if (!(lValueOf.longValue() > 0)) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            l16 = lValueOf;
        }
        j2 j2Var = this.f344218d;
        TextView textView = j2Var.f344233i;
        kotlin.jvm.internal.o.d(l16);
        textView.setText(l16.longValue() <= 0 ? "" : l16.longValue() >= 100000 ? j2Var.f344228d.getContext().getString(R.string.niz) : k4.f304092a.T(l16.longValue(), 5));
    }
}

package y62;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class b3 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f430271d;

    public b3(h3 h3Var) {
        this.f430271d = h3Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        qd2.m0 m0Var = (qd2.m0) obj;
        h3 h3Var = this.f430271d;
        View viewR3 = h3Var.R3();
        TextView textView = viewR3 != null ? (TextView) viewR3.findViewById(R.id.rfo) : null;
        if (textView == null) {
            return;
        }
        textView.setText(m0Var == null ? h3Var.B3().getString(R.string.moz) : h3Var.B3().getString(R.string.f47727mp0, Integer.valueOf(m0Var.f335606v.getInteger(12)), m0Var.f335608x));
    }
}

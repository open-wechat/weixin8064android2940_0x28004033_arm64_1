package k22;

import android.view.MenuItem;
import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import tw4.t4;

/* loaded from: classes.dex */
public final class y implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f285842d;

    public y(s0 s0Var) {
        this.f285842d = s0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        s0 s0Var = this.f285842d;
        TextView textView = (TextView) s0Var.n(R.id.f8s);
        if (textView == null) {
            return;
        }
        textView.setText(i16 == 0 ? s0Var.f20431e.getString(R.string.f6g) : s0Var.f20431e.getString(R.string.dbf));
    }
}

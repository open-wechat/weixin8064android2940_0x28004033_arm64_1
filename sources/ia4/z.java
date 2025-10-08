package ia4;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes7.dex */
public final class z implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ l0 f269006d;

    public z(l0 l0Var) {
        this.f269006d = l0Var;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (4 != i16 && 66 != keyEvent.getAction()) {
            return false;
        }
        l0.x(this.f269006d);
        return true;
    }
}

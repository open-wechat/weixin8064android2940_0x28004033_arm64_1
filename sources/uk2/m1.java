package uk2;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class m1 implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ s1 f373783d;

    public m1(s1 s1Var) {
        this.f373783d = s1Var;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 3) {
            return true;
        }
        this.f373783d.f373832f.performClick();
        return true;
    }
}

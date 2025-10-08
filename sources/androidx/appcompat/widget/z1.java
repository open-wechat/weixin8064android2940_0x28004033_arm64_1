package androidx.appcompat.widget;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes12.dex */
public class z1 implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ SearchView f5605d;

    public z1(SearchView searchView) {
        this.f5605d = searchView;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        this.f5605d.s();
        return true;
    }
}

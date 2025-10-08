package androidx.appcompat.widget;

import android.view.View;

/* loaded from: classes12.dex */
public class v1 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ SearchView f5590d;

    public v1(SearchView searchView) {
        this.f5590d = searchView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        SearchView searchView = this.f5590d;
        View.OnFocusChangeListener onFocusChangeListener = searchView.R;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(searchView, z16);
        }
    }
}

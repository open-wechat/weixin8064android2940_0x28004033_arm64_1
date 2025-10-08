package g4;

import android.R;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes12.dex */
public class s0 extends u0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f235944a;

    public s0(View view) {
        this.f235944a = view;
    }

    @Override // g4.u0
    public void a() {
        View view = this.f235944a;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // g4.u0
    public void b() {
        final View viewFindViewById;
        View view = this.f235944a;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new Runnable() { // from class: g4.s0$$a
            @Override // java.lang.Runnable
            public final void run() {
                View view2 = viewFindViewById;
                ((InputMethodManager) view2.getContext().getSystemService("input_method")).showSoftInput(view2, 0);
            }
        });
    }
}

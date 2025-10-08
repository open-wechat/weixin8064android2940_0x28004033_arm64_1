package pi2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f327466d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f327467e;

    public a0(View view, TextView textView) {
        this.f327466d = view;
        this.f327467e = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup.LayoutParams layoutParams;
        View view = this.f327466d;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = this.f327467e.getWidth();
        view.setLayoutParams(layoutParams);
    }
}

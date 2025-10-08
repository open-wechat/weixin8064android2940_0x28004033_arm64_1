package s65;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes2.dex */
public final class j1 implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f352517a;

    public j1(View.OnClickListener onClickListener) {
        this.f352517a = onClickListener;
    }

    @Override // s65.i1
    public void a(View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.o.g(view, "view");
        View.OnClickListener onClickListener = this.f352517a;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}

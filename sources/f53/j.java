package f53;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class j implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f226004d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f226005e;

    public j(View view, di5.a aVar) {
        this.f226004d = view;
        this.f226005e = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f226004d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f226005e.invoke();
    }
}

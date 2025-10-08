package ji4;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class f0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f280267d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f280268e;

    public f0(View view, di5.a aVar) {
        this.f280267d = view;
        this.f280268e = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f280267d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f280268e.invoke();
    }
}

package fa;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.transformation.ExpandableBehavior;

/* loaded from: classes12.dex */
public class a implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f227571d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f227572e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t9.a f227573f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ExpandableBehavior f227574g;

    public a(ExpandableBehavior expandableBehavior, View view, int i16, t9.a aVar) {
        this.f227574g = expandableBehavior;
        this.f227571d = view;
        this.f227572e = i16;
        this.f227573f = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        View view = this.f227571d;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        ExpandableBehavior expandableBehavior = this.f227574g;
        if (expandableBehavior.f26258d == this.f227572e) {
            Object obj = this.f227573f;
            expandableBehavior.w((View) obj, view, ((FloatingActionButton) obj).f26135u.f362434b, false);
        }
        return false;
    }
}

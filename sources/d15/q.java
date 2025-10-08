package d15;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes4.dex */
public final class q implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f207532d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f207533e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f207534f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f207535g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v f207536h;

    public q(View view, i iVar, View view2, FrameLayout frameLayout, v vVar) {
        this.f207532d = view;
        this.f207533e = iVar;
        this.f207534f = view2;
        this.f207535g = frameLayout;
        this.f207536h = vVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f207532d.removeOnAttachStateChangeListener(this);
        View view2 = this.f207534f;
        Context context = view2.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f207533e.a(context, view2, this.f207535g, this.f207536h);
    }
}

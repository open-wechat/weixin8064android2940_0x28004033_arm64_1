package jd;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class q implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f279300d;

    public q(o oVar) {
        this.f279300d = oVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        m2.j("Luggage.Game.WAGamePageViewRenderer", "WAGamePageView onAttachedToWindow, notify mb foreground once", null);
        o oVar = this.f279300d;
        oVar.f279266g.getMagicBrush().f();
        oVar.f279266g.post(new p(this, this));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}

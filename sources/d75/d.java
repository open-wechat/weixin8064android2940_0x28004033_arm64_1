package d75;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f208665d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f208666e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f208667f;

    public d(h3 h3Var, View view, i iVar) {
        this.f208665d = h3Var;
        this.f208666e = view;
        this.f208667f = iVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        h3 h3Var = this.f208665d;
        ViewParent parent = h3Var.itemView.getParent();
        RecyclerView recyclerView = parent instanceof RecyclerView ? (RecyclerView) parent : null;
        View view = this.f208666e;
        view.getTop();
        boolean z16 = ((float) view.getBottom()) + view.getTranslationY() > ((float) (recyclerView != null ? recyclerView.getHeight() : 0));
        p pVar = this.f208667f.f208682t;
        if (pVar != null) {
            pVar.invoke(Boolean.valueOf(z16), h3Var);
        }
    }
}

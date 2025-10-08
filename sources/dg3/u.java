package dg3;

import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f211195d;

    public u(z zVar) {
        this.f211195d = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f211195d;
        ViewGroup.LayoutParams layoutParams = zVar.C3().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        Rect rect = new Rect();
        zVar.C3().getGlobalVisibleRect(rect);
        layoutParams2.setMargins(((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin, ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin - (rect.bottom - (zVar.getContext().getResources().getDisplayMetrics().heightPixels - is4.a.b(zVar.getContext(), 108))), ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
        zVar.C3().setLayoutParams(layoutParams2);
        m2.j("NewBizInfoAuthScopeUIC", "adjust btn pos, margin top = " + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin, null);
    }
}

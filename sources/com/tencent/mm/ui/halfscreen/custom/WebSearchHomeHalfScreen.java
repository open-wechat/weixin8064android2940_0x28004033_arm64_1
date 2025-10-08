package com.tencent.mm.ui.halfscreen.custom;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment;
import g4.p0;
import j15.i;
import k15.k1;
import k15.l1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l15.a;
import oh5.g;
import oh5.h;
import oh5.n;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/ui/halfscreen/custom/WebSearchHomeHalfScreen;", "Lcom/tencent/mm/ui/halfscreen/MMHalfScreenDialogFragment;", "Landroid/content/Context;", "activityContext", "Ll15/a;", "halfScreenParam", "<init>", "(Landroid/content/Context;Ll15/a;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class WebSearchHomeHalfScreen extends MMHalfScreenDialogFragment {

    /* renamed from: v, reason: collision with root package name */
    public final g f195700v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSearchHomeHalfScreen(Context activityContext, a halfScreenParam) {
        super(activityContext, halfScreenParam);
        o.g(activityContext, "activityContext");
        o.g(halfScreenParam, "halfScreenParam");
        this.f195700v = h.a(new l1(activityContext));
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public i O(Context context) {
        o.g(context, "context");
        i iVar = new i(context, R.style.f49822jd);
        Window window = iVar.getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
        }
        return iVar;
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public float V() {
        return 0.0f;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        super.dismiss();
        View view = (View) ((n) this.f195700v).getValue();
        if (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null) {
            return;
        }
        viewPropertyAnimatorAlpha.setInterpolator(lw4.h.f301234a.a());
        viewPropertyAnimatorAlpha.setDuration(300L);
        viewPropertyAnimatorAlpha.start();
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        p0.a(view, new k1(this));
    }
}

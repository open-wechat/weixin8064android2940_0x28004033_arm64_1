package androidx.preference;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.c2;

/* loaded from: classes12.dex */
public class d0 extends g4.c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f7483e;

    public d0(e0 e0Var) {
        this.f7483e = e0Var;
    }

    @Override // g4.c
    public void onInitializeAccessibilityNodeInfo(View view, h4.l lVar) {
        Preference preferenceW;
        e0 e0Var = this.f7483e;
        e0Var.f7485h.onInitializeAccessibilityNodeInfo(view, lVar);
        int iT0 = e0Var.f7484g.t0(view);
        c2 adapter = e0Var.f7484g.getAdapter();
        if ((adapter instanceof x) && (preferenceW = ((x) adapter).w(iT0)) != null) {
            preferenceW.w(lVar);
        }
    }

    @Override // g4.c
    public boolean performAccessibilityAction(View view, int i16, Bundle bundle) {
        return this.f7483e.f7485h.performAccessibilityAction(view, i16, bundle);
    }
}

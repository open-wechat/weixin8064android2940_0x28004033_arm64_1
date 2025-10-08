package com.tencent.mm.wallet_core.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.tencent.mm.plugin.wallet_core.ui.t2;
import com.tencent.mm.plugin.wallet_core.ui.u2;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;

/* loaded from: classes10.dex */
public class MMScrollView extends ScrollView implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public p f200733d;

    /* renamed from: e, reason: collision with root package name */
    public o f200734e;

    public MMScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void a(ViewGroup viewGroup, View.OnFocusChangeListener onFocusChangeListener) {
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if ((childAt instanceof WalletFormView) || (childAt instanceof EditHintPasswdView)) {
                childAt.setOnFocusChangeListener(onFocusChangeListener);
            } else if (childAt instanceof ViewGroup) {
                a((ViewGroup) childAt, onFocusChangeListener);
            }
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        if (z16) {
            postDelayed(new n(this, view), 200L);
        }
    }

    @Override // android.view.View
    public void onScrollChanged(int i16, int i17, int i18, int i19) {
        super.onScrollChanged(i16, i17, i18, i19);
        o oVar = this.f200734e;
        if (oVar != null) {
            oVar.onScrollChange(this, i16, i17, i18, i19);
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        p pVar = this.f200733d;
        if (pVar != null && i17 != i19) {
            boolean z16 = i17 < i19;
            u2 u2Var = (u2) pVar;
            u2Var.getClass();
            u2Var.f170599a.f169928z.post(new t2(u2Var, z16 ? 8 : 0));
        }
        super.onSizeChanged(i16, i17, i18, i19);
    }

    public void setOnScrollListener(o oVar) {
        this.f200734e = oVar;
    }

    public void setOnSizeChangeListener(p pVar) {
        if (pVar != null) {
            this.f200733d = pVar;
        }
    }

    public MMScrollView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}

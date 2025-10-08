package com.tencent.mm.ui.statusbar;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.ui.MMActivity;
import s35.a;
import s35.h;
import s35.n;

/* loaded from: classes6.dex */
public abstract class DrawStatusBarActivity extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public h f196644e = null;

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity
    public void initSwipeBack() {
        super.initSwipeBack();
        if (getSwipeBackLayout() == null || getSwipeBackLayout().getChildCount() <= 0) {
            return;
        }
        View childAt = getSwipeBackLayout().getChildAt(0);
        getSwipeBackLayout().removeView(childAt);
        h hVar = new h(this);
        this.f196644e = hVar;
        hVar.addView(childAt, new FrameLayout.LayoutParams(-1, -1));
        getSwipeBackLayout().addView(this.f196644e);
        getSwipeBackLayout().setContentView(this.f196644e);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setActionbarColor(int i16) {
        super.setActionbarColor(i16);
        if (getWindow() != null) {
            a.a(getContentView(), getWindow().getStatusBarColor(), n.h(getWindow()));
        }
    }
}

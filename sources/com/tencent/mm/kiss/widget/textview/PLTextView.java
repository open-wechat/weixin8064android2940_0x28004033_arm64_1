package com.tencent.mm.kiss.widget.textview;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.tencent.mm.sdk.platformtools.x8;
import xg0.c;
import xg0.g;

/* loaded from: classes4.dex */
public class PLTextView extends StaticTextView {

    /* renamed from: e */
    public boolean f64481e;

    public PLTextView(Context context) {
        super(context);
        this.f64481e = true;
    }

    @Override // com.tencent.mm.kiss.widget.textview.StaticTextView
    public void c() {
    }

    @Override // com.tencent.mm.kiss.widget.textview.StaticTextView
    public void d() {
    }

    public void g(CharSequence charSequence) {
    }

    public void h(CharSequence charSequence) {
        f(charSequence, false);
    }

    @Override // com.tencent.mm.kiss.widget.textview.StaticTextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (getLayoutWrapper() != null) {
            getLayoutWrapper().f423348a = false;
        }
    }

    @Override // com.tencent.mm.kiss.widget.textview.StaticTextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // com.tencent.mm.kiss.widget.textview.StaticTextView, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
    }

    public void setIsNeedLayoutCache(boolean z16) {
        this.f64481e = z16;
    }

    @Override // com.tencent.mm.kiss.widget.textview.StaticTextView
    public void setText(CharSequence charSequence) {
        setContentDescription(charSequence);
        if (x8.J0(charSequence)) {
            return;
        }
        if (!this.f64481e) {
            h(charSequence);
            return;
        }
        if (getLayoutWrapper() != null && getLayoutWrapper().f423348a) {
            c.f423322b.c(getConfig(), getLayoutWrapper());
        }
        g gVarB = c.f423322b.b(getConfig(), charSequence);
        if (gVarB == null) {
            h(charSequence);
        } else {
            g(charSequence);
            setTextLayout(gVarB);
        }
    }

    public PLTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64481e = true;
    }

    public PLTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f64481e = true;
    }
}

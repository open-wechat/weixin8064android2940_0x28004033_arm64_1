package com.tencent.mm.kiss.widget.textview;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;
import xg0.c;
import xg0.g;

/* loaded from: classes4.dex */
public class PLSysTextView extends SysTextView {
    public PLSysTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.kiss.widget.textview.SysTextView
    public void f() {
    }

    @Override // com.tencent.mm.kiss.widget.textview.SysTextView
    public void g() {
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (getLayoutWrapper() != null) {
            getLayoutWrapper().f423348a = false;
        }
    }

    @Override // com.tencent.mm.kiss.widget.textview.SysTextView, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // com.tencent.mm.kiss.widget.textview.SysTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
    }

    @Override // com.tencent.mm.kiss.widget.textview.SysTextView, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (x8.J0(charSequence)) {
            return;
        }
        if (getLayoutWrapper() != null && getLayoutWrapper().f423348a) {
            c.f423322b.c(getConfig(), getLayoutWrapper());
        }
        g gVarB = c.f423322b.b(getConfig(), charSequence);
        if (gVarB != null) {
            setTextLayout(gVarB);
        } else {
            h(charSequence, false);
        }
    }

    public PLSysTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}

package com.tencent.mm.plugin.mmsight.ui;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.RecyclerThumbSeekBar;

/* loaded from: classes13.dex */
public class VideoSeekBarEditorView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public RecyclerThumbSeekBar f140462d;

    /* renamed from: e, reason: collision with root package name */
    public Button f140463e;

    /* renamed from: f, reason: collision with root package name */
    public Button f140464f;

    public VideoSeekBarEditorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public final void a(Context context) {
        this.f140462d = (RecyclerThumbSeekBar) findViewById(R.id.p0o);
        this.f140463e = (Button) findViewById(R.id.d6s);
        this.f140464f = (Button) findViewById(R.id.d6w);
    }

    public void b() {
        this.f140462d.g();
        ViewParent parent = this.f140462d.getParent();
        if (parent instanceof LinearLayout) {
            LinearLayout linearLayout = (LinearLayout) parent;
            int iIndexOfChild = linearLayout.indexOfChild(this.f140462d);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f140462d.getLayoutParams();
            linearLayout.removeView(this.f140462d);
            RecyclerThumbSeekBar recyclerThumbSeekBar = new RecyclerThumbSeekBar(getContext());
            this.f140462d = recyclerThumbSeekBar;
            linearLayout.addView(recyclerThumbSeekBar, iIndexOfChild, layoutParams);
        }
    }

    public void setCancelButtonClickListener(View.OnClickListener onClickListener) {
        this.f140463e.setOnClickListener(onClickListener);
    }

    public void setFinishButtonClickListener(View.OnClickListener onClickListener) {
        this.f140464f.setOnClickListener(onClickListener);
    }

    public void setTextColor(String str) {
        if (str != null) {
            this.f140464f.setTextColor(Color.parseColor(str));
        }
    }

    public VideoSeekBarEditorView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context);
    }
}

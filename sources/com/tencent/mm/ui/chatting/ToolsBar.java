package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.imageview.WeImageButton;

/* loaded from: classes7.dex */
public class ToolsBar extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public WeImageButton f186712d;

    /* renamed from: e, reason: collision with root package name */
    public WeImageButton f186713e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageButton f186714f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout.LayoutParams f186715g;

    public ToolsBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(0);
        setGravity(16);
        setBackground(lk.d(getContext(), R.attr.f35165gq));
        this.f186715g = new LinearLayout.LayoutParams(0, getResources().getDimensionPixelSize(R.dimen.f36734j2), 1.0f);
        WeImageButton weImageButton = new WeImageButton(getContext());
        this.f186712d = weImageButton;
        weImageButton.setImageResource(R.drawable.f37960m4);
        this.f186712d.setScaleType(ImageView.ScaleType.CENTER);
        this.f186712d.setBackgroundResource(0);
        this.f186712d.setContentDescription(context.getString(R.string.b4q));
        WeImageButton weImageButton2 = new WeImageButton(getContext());
        this.f186713e = weImageButton2;
        weImageButton2.setImageResource(R.drawable.f37957m1);
        this.f186713e.setScaleType(ImageView.ScaleType.CENTER);
        this.f186713e.setBackgroundResource(0);
        this.f186713e.setContentDescription(context.getString(R.string.b4o));
        WeImageButton weImageButton3 = new WeImageButton(getContext());
        this.f186714f = weImageButton3;
        weImageButton3.setImageResource(R.drawable.f37958m3);
        this.f186714f.setScaleType(ImageView.ScaleType.CENTER);
        this.f186714f.setBackgroundResource(0);
        this.f186714f.setContentDescription(context.getString(R.string.b4p));
        removeAllViews();
        addView(this.f186712d, this.f186715g);
        addView(this.f186713e, this.f186715g);
        addView(this.f186714f, this.f186715g);
    }

    public void a(int i16, View.OnClickListener onClickListener) {
        if (i16 == 0) {
            this.f186712d.setOnClickListener(onClickListener);
            return;
        }
        if (i16 == 1) {
            this.f186713e.setOnClickListener(onClickListener);
        } else if (i16 != 2) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ToolsBar", "set button listener error button index %d", Integer.valueOf(i16));
        } else {
            this.f186714f.setOnClickListener(onClickListener);
        }
    }
}

package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class ProfileDescribeView extends ProfileItemView {

    /* renamed from: e, reason: collision with root package name */
    public TextView f179509e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f179510f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f179511g;

    public ProfileDescribeView(Context context) {
        super(context, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.ProfileItemView
    public void a() {
        this.f179509e = (TextView) findViewById(R.id.ccr);
        this.f179510f = (TextView) findViewById(R.id.cct);
        this.f179511g = (ImageView) findViewById(R.id.cul);
        setClickable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.ProfileItemView
    public int getLayout() {
        return R.layout.cav;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public ProfileDescribeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ProfileDescribeView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}

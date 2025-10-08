package com.tencent.mm.plugin.voip.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class VoipBigIconButton extends FrameLayout {

    /* renamed from: d */
    public final ImageView f167058d;

    /* renamed from: e */
    public final TextView f167059e;

    /* renamed from: f */
    public final Drawable f167060f;

    /* renamed from: g */
    public final Drawable f167061g;

    /* renamed from: h */
    public final Drawable f167062h;

    /* renamed from: i */
    public final Drawable f167063i;

    /* renamed from: m */
    public final Context f167064m;

    /* renamed from: n */
    public final View.OnTouchListener f167065n;

    public VoipBigIconButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f167060f = null;
        this.f167061g = null;
        this.f167062h = null;
        this.f167063i = null;
        p pVar = new p(this);
        this.f167065n = pVar;
        this.f167064m = context;
        LayoutInflater.from(context).inflate(R.layout.bpn, this);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, yc4.q.f434778a, 0, 0);
        try {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            this.f167060f = drawable;
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(1);
            this.f167061g = drawable2;
            Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(2);
            this.f167062h = drawable3;
            Drawable drawable4 = typedArrayObtainStyledAttributes.getDrawable(3);
            this.f167063i = drawable4;
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, -1);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(4, 0);
            String string = resourceId2 != 0 ? getContext().getString(resourceId2) : null;
            this.f167061g = drawable2 == null ? drawable : drawable2;
            this.f167063i = drawable4 == null ? drawable3 : drawable4;
            ImageView imageView = (ImageView) findViewById(R.id.ahe);
            this.f167058d = imageView;
            imageView.setBackgroundDrawable(drawable);
            imageView.setImageDrawable(drawable3);
            imageView.setOnTouchListener(pVar);
            imageView.setContentDescription(string);
            TextView textView = (TextView) findViewById(R.id.ahf);
            this.f167059e = textView;
            if (resourceId != -1) {
                textView.setText(getContext().getString(resourceId));
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z16) {
        this.f167058d.setEnabled(z16);
        this.f167059e.setEnabled(z16);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f167058d.setOnClickListener(onClickListener);
    }
}

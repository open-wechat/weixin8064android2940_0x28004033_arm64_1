package com.tencent.mm.plugin.webview.ui.tools.game.menu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import is4.a;
import lk4.b;
import lk4.c;

/* loaded from: classes6.dex */
public class GameMenuImageButton extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f174732d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f174733e;

    public GameMenuImageButton(Context context) {
        super(context);
        b(context);
    }

    public void a(FrameLayout frameLayout, c cVar) {
        if (getParent() == null && frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 53;
            frameLayout.addView(this, layoutParams);
        }
        ImageView imageView = this.f174732d;
        if (imageView != null) {
            imageView.setOnClickListener(new b(this, cVar));
        }
        this.f174733e = true;
    }

    public final void b(Context context) {
        ImageView imageView = new ImageView(context);
        this.f174732d = imageView;
        imageView.setLayoutParams(new ViewGroup.LayoutParams(a.f(context, R.dimen.f37343a21), a.f(context, R.dimen.f37343a21)));
        this.f174732d.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.f174732d.setImageResource(R.drawable.c6h);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, a.f(context, R.dimen.f37342a20), a.f(context, R.dimen.f37342a20), 0);
        addView(this.f174732d, layoutParams);
    }

    public GameMenuImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context);
    }

    public GameMenuImageButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        b(context);
    }
}

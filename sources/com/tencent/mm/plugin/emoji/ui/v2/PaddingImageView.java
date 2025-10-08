package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class PaddingImageView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f92831d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f92832e;

    /* renamed from: f, reason: collision with root package name */
    public int f92833f;

    public PaddingImageView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.f92833f = is4.a.h(getContext(), R.dimen.i_);
        ImageView imageView = new ImageView(context);
        this.f92831d = imageView;
        int i16 = this.f92833f;
        imageView.setPadding(i16, i16, i16, i16);
        this.f92832e = new ImageView(context);
    }

    public ImageView getImageView() {
        return this.f92831d;
    }

    public ImageView getImageViewFG() {
        return this.f92832e;
    }

    public PaddingImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public PaddingImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context);
    }
}

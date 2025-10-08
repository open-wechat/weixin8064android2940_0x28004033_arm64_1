package com.tencent.mm.plugin.fingerprint.faceid.auth;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DrawFilter;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import bq2.b;
import bq2.c;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes12.dex */
public class FrameAnimatorImageView extends ImageView {

    /* renamed from: d, reason: collision with root package name */
    public Runnable f128782d;

    /* renamed from: e, reason: collision with root package name */
    public final DrawFilter f128783e;

    public FrameAnimatorImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f128782d = null;
        this.f128783e = new PaintFlagsDrawFilter(0, 3);
    }

    public void a(int i16, c cVar) throws Resources.NotFoundException {
        Drawable drawable = a3.f181960a.getResources().getDrawable(i16);
        setImageDrawable(drawable);
        if (drawable instanceof AnimationDrawable) {
            AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
            animationDrawable.start();
            if (cVar != null) {
                cVar.onStart();
            }
            if (animationDrawable.isOneShot()) {
                int duration = 0;
                for (int i17 = 0; i17 < animationDrawable.getNumberOfFrames(); i17++) {
                    duration += animationDrawable.getDuration(i17);
                }
                if (cVar != null) {
                    b bVar = new b(this, cVar);
                    this.f128782d = bVar;
                    x3.i(bVar, duration);
                }
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.setDrawFilter(this.f128783e);
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        x3.l(this.f128782d);
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        x3.l(this.f128782d);
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i16) {
        x3.l(this.f128782d);
        super.setImageResource(i16);
    }

    public FrameAnimatorImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f128782d = null;
        this.f128783e = new PaintFlagsDrawFilter(0, 3);
    }
}

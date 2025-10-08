package com.tencent.mm.plugin.talkroom.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import w34.d0;

/* loaded from: classes13.dex */
public class TalkRoomVolumeMeter extends FrameLayout {

    /* renamed from: d */
    public d0 f162574d;

    /* renamed from: e */
    public ImageView f162575e;

    /* renamed from: f */
    public ImageView f162576f;

    /* renamed from: g */
    public ImageView f162577g;

    /* renamed from: h */
    public FrameLayout f162578h;

    public TalkRoomVolumeMeter(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
    }

    private void setShowErr(boolean z16) {
        this.f162577g.setVisibility(z16 ? 0 : 8);
    }

    private void setShowRed(boolean z16) {
        this.f162574d.f388843w = z16;
    }

    public final void a() {
        this.f162574d = new d0(this, getContext());
        ImageView imageView = new ImageView(getContext());
        this.f162575e = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f162575e.setImageResource(R.drawable.bo6);
        this.f162575e.setVisibility(0);
        ImageView imageView2 = new ImageView(getContext());
        this.f162576f = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.f162576f.setImageResource(R.drawable.bo5);
        this.f162576f.setVisibility(8);
        ImageView imageView3 = new ImageView(getContext());
        this.f162577g = imageView3;
        imageView3.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.f162577g.setImageResource(R.drawable.bo2);
        this.f162577g.setVisibility(8);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f162578h = frameLayout;
        frameLayout.addView(this.f162574d);
        this.f162578h.addView(this.f162576f);
        this.f162578h.setVisibility(8);
        addView(this.f162578h);
        addView(this.f162577g);
        addView(this.f162575e);
        setBackgroundColor(-16777216);
        bringChildToFront(this.f162575e);
    }

    public void setMax(int i16) {
        this.f162574d.f388827d = i16;
    }

    public void setMaxPos(int i16) {
        this.f162574d.f388829f = i16;
    }

    public void setMinPos(int i16) {
        this.f162574d.f388828e = i16;
    }

    public void setShowFlame(boolean z16) {
        Canvas canvasLockCanvas;
        this.f162578h.setVisibility(z16 ? 0 : 8);
        if (z16) {
            d0 d0Var = this.f162574d;
            if (d0Var.f388844x) {
                return;
            }
            d0Var.f388844x = true;
            d0Var.f388838r.c(100L, 100L);
            return;
        }
        d0 d0Var2 = this.f162574d;
        if (d0Var2.f388844x) {
            d0Var2.f388844x = false;
            float f16 = d0Var2.f388841u;
            if (f16 >= d0Var2.f388828e && f16 <= d0Var2.f388829f && d0Var2.f388832i != null && d0Var2.f388831h != null && (canvasLockCanvas = d0Var2.f388830g.lockCanvas()) != null && d0Var2.f388835o != null) {
                canvasLockCanvas.setDrawFilter(d0Var2.f388842v);
                int i16 = (int) 0.0f;
                d0Var2.f388835o.set(0, i16, d0Var2.f388837q, d0Var2.f388836p + i16);
                canvasLockCanvas.drawBitmap(d0Var2.f388843w ? d0Var2.f388832i : d0Var2.f388831h, (Rect) null, d0Var2.f388835o, d0Var2.f388834n);
                d0Var2.f388830g.unlockCanvasAndPost(canvasLockCanvas);
            }
            d0Var2.f388838r.d();
        }
    }

    public void setValue(int i16) {
        d0 d0Var = this.f162574d;
        if (i16 < 0) {
            i16 = 0;
        } else {
            int i17 = d0Var.f388827d;
            if (i16 > i17) {
                i16 = i17;
            }
        }
        d0Var.getClass();
        float f16 = d0Var.f388829f;
        d0Var.f388841u = f16 - ((f16 - d0Var.f388828e) * ((i16 * 1.0f) / d0Var.f388827d));
    }

    public TalkRoomVolumeMeter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }
}

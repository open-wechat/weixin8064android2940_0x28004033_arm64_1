package com.tencent.mm.plugin.voip.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.voip.video.render.VoIPRenderTextureView;

/* loaded from: classes.dex */
public class NewMovableVideoView extends VoIPRenderTextureView {

    /* renamed from: d, reason: collision with root package name */
    public float f167005d;

    /* renamed from: e, reason: collision with root package name */
    public float f167006e;

    /* renamed from: f, reason: collision with root package name */
    public final int f167007f;

    /* renamed from: g, reason: collision with root package name */
    public final int f167008g;

    /* renamed from: h, reason: collision with root package name */
    public long f167009h;

    /* renamed from: i, reason: collision with root package name */
    public View.OnClickListener f167010i;

    public NewMovableVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f167007f = 800;
        this.f167008g = 480;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        motionEvent.getAction();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f167005d = motionEvent.getRawX();
            this.f167006e = motionEvent.getRawY();
            this.f167009h = System.currentTimeMillis();
        } else if (action == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = this.f167009h;
            if (j16 != 0 && jCurrentTimeMillis - j16 < 300 && jCurrentTimeMillis - j16 >= 0 && (onClickListener = this.f167010i) != null) {
                onClickListener.onClick(this);
            }
            g0.INSTANCE.c(11079, 2);
        } else if (action == 2) {
            float rawX = motionEvent.getRawX() - this.f167005d;
            float rawY = motionEvent.getRawY() - this.f167006e;
            if (Math.abs(rawX) > 1.0f || Math.abs(rawY) > 1.0f) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
                int i16 = (int) (layoutParams.rightMargin - rawX);
                int i17 = (int) (layoutParams.topMargin + rawY);
                if (i16 < 0) {
                    i16 = 0;
                } else {
                    int i18 = this.f167008g;
                    if (i16 > i18) {
                        i16 = i18;
                    }
                }
                layoutParams.rightMargin = i16;
                if (i17 < 0) {
                    i17 = 0;
                } else {
                    int i19 = this.f167007f;
                    if (i17 > i19) {
                        i17 = i19;
                    }
                }
                layoutParams.topMargin = i17;
                setLayoutParams(layoutParams);
                this.f167005d = motionEvent.getRawX();
                this.f167006e = motionEvent.getRawY();
            }
        }
        return true;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f167010i = onClickListener;
    }
}

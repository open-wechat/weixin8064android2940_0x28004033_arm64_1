package com.tencent.mm.plugin.appbrand.jsapi.video.progressbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import c71.g1;
import com.tencent.mm.R;
import com.tencent.mm.pointers.PInt;
import r71.g;

/* loaded from: classes14.dex */
public class VideoPlayerSeekBar extends AdVideoPlayerLoadingBar implements g1 {
    public int A;
    public int B;

    /* renamed from: y */
    public final PInt f78738y;

    /* renamed from: z */
    public int f78739z;

    public VideoPlayerSeekBar(Context context) {
        super(context);
        this.f78738y = new PInt();
        this.f78739z = -1;
        this.A = -1;
        this.B = -1;
    }

    public static int f(VideoPlayerSeekBar videoPlayerSeekBar, int i16, PInt pInt) {
        int barPointPaddingLeft = ((FrameLayout.LayoutParams) videoPlayerSeekBar.f78717g.getLayoutParams()).leftMargin - videoPlayerSeekBar.getBarPointPaddingLeft();
        int i17 = i16 - barPointPaddingLeft;
        int i18 = videoPlayerSeekBar.f78722o;
        int barLen = (int) (((i17 * 1.0d) / videoPlayerSeekBar.getBarLen()) * i18);
        pInt.value = barLen;
        if (barLen <= 0) {
            pInt.value = 0;
            if (i17 > barPointPaddingLeft) {
                barPointPaddingLeft = i17;
            }
            return barPointPaddingLeft;
        }
        if (barLen < i18) {
            return i17;
        }
        pInt.value = i18;
        return videoPlayerSeekBar.getBarLen() - (((videoPlayerSeekBar.getBarPointWidth() - videoPlayerSeekBar.getBarPointPaddingLeft()) - videoPlayerSeekBar.getBarPointPaddingRight()) / 2);
    }

    private int getBarPointPaddingLeft() {
        if (this.A == -1) {
            this.A = this.f78718h.getPaddingLeft();
        }
        return this.A;
    }

    private int getBarPointPaddingRight() {
        if (this.B == -1) {
            this.B = this.f78718h.getPaddingRight();
        }
        return this.B;
    }

    public void a(int i16) {
        if (i16 < 0) {
            i16 = 0;
        }
        int i17 = this.f78722o;
        if (i16 >= i17) {
            i16 = i17;
        }
        if (this.f78723p != i16) {
            this.f78723p = i16;
            d();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AdVideoPlayerLoadingBar
    public void b() {
        View viewInflate = View.inflate(getContext(), getLayoutId(), this);
        this.f78715e = viewInflate;
        this.f78716f = (ImageView) viewInflate.findViewById(R.id.kxj);
        this.f78717g = (ImageView) this.f78715e.findViewById(R.id.kxi);
        this.f78718h = (ImageView) this.f78715e.findViewById(R.id.kxm);
        this.f78719i = (ImageView) this.f78715e.findViewById(R.id.kwj);
        this.f78720m = (TextView) this.f78715e.findViewById(R.id.kwl);
        this.f78721n = (TextView) this.f78715e.findViewById(R.id.kxa);
        this.f78718h.setOnTouchListener(new g(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AdVideoPlayerLoadingBar
    public void d() {
        if (this.f78722o == 0 || this.f78726s || this.f78718h == null || getBarLen() == 0) {
            return;
        }
        this.f78720m.setText(c(this.f78723p / 60) + ":" + c(this.f78723p % 60));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f78718h.getLayoutParams();
        int barLen = getBarLen();
        layoutParams.leftMargin = g(this.f78723p, barLen);
        this.f78718h.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f78716f.getLayoutParams();
        layoutParams2.width = (int) (((this.f78723p * 1.0d) / this.f78722o) * barLen);
        this.f78716f.setLayoutParams(layoutParams2);
        requestLayout();
    }

    public int g(int i16, int i17) {
        if (i16 <= 0) {
            return 0;
        }
        int i18 = this.f78722o;
        return i16 >= i18 ? i17 - (((getBarPointWidth() - getBarPointPaddingLeft()) - getBarPointPaddingRight()) / 2) : (int) (((i16 * 1.0d) / i18) * i17);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AdVideoPlayerLoadingBar
    public int getBarPointWidth() {
        if (this.f78739z == -1) {
            this.f78739z = this.f78718h.getWidth();
        }
        return this.f78739z;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AdVideoPlayerLoadingBar
    public int getLayoutId() {
        return R.layout.hi;
    }

    public ImageView getPlayBtn() {
        return this.f78719i;
    }

    public TextView getPlaytimeTv() {
        return this.f78720m;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AdVideoPlayerLoadingBar, c71.f1
    public void setIsPlay(boolean z16) {
        super.setIsPlay(z16);
    }

    public void setPlayBtnOnClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f78719i;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AdVideoPlayerLoadingBar, c71.g1
    public void setVideoTotalTime(int i16) {
        this.f78722o = i16;
        this.f78723p = 0;
        this.f78721n.setText(c(this.f78722o / 60) + ":" + c(this.f78722o % 60));
        d();
    }

    public VideoPlayerSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f78738y = new PInt();
        this.f78739z = -1;
        this.A = -1;
        this.B = -1;
    }

    public VideoPlayerSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f78738y = new PInt();
        this.f78739z = -1;
        this.A = -1;
        this.B = -1;
    }
}

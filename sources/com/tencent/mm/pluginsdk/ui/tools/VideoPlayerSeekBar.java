package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar;
import com.tencent.mm.pointers.PInt;

/* loaded from: classes3.dex */
public class VideoPlayerSeekBar extends AdVideoPlayerLoadingBar implements com.tencent.mm.pluginsdk.ui.f1 {
    public static final /* synthetic */ int D = 0;
    public int A;
    public int B;
    public int C;

    /* renamed from: y, reason: collision with root package name */
    public final PInt f181003y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f181004z;

    public VideoPlayerSeekBar(Context context) {
        super(context);
        this.f181003y = new PInt();
        this.f181004z = false;
        this.A = -1;
        this.B = -1;
        this.C = -1;
    }

    private int getBarPointPaddingLeft() {
        if (this.B == -1) {
            this.B = this.f152723h.getPaddingLeft();
        }
        return this.B;
    }

    private int getBarPointPaddingRight() {
        if (this.C == -1) {
            this.C = this.f152723h.getPaddingRight();
        }
        return this.C;
    }

    public static int w(VideoPlayerSeekBar videoPlayerSeekBar, int i16, PInt pInt) {
        int barPointPaddingLeft = ((FrameLayout.LayoutParams) videoPlayerSeekBar.f152722g.getLayoutParams()).leftMargin - videoPlayerSeekBar.getBarPointPaddingLeft();
        int i17 = i16 - barPointPaddingLeft;
        int i18 = videoPlayerSeekBar.f152727o;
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

    @Override // com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar, oq3.d
    public void a(int i16) {
        if (i16 < 0) {
            i16 = 0;
        }
        int i17 = this.f152727o;
        if (i16 >= i17) {
            i16 = i17;
        }
        if (this.f152728p != i16) {
            this.f152728p = i16;
            o();
        }
    }

    @Override // com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public int getBarPointWidth() {
        if (this.A == -1) {
            this.A = this.f152723h.getWidth();
        }
        return this.A;
    }

    @Override // com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public int getLayoutId() {
        return R.layout.d3n;
    }

    public ImageView getPlayBtn() {
        return this.f152724i;
    }

    public TextView getPlaytimeTv() {
        return this.f152725m;
    }

    @Override // com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public void m() {
        View viewInflate = View.inflate(getContext(), getLayoutId(), this);
        this.f152720e = viewInflate;
        this.f152721f = (ImageView) viewInflate.findViewById(R.id.kxj);
        this.f152722g = (ImageView) this.f152720e.findViewById(R.id.kxi);
        this.f152723h = (ImageView) this.f152720e.findViewById(R.id.kxm);
        this.f152724i = (ImageView) this.f152720e.findViewById(R.id.kwj);
        this.f152725m = (TextView) this.f152720e.findViewById(R.id.kwl);
        this.f152726n = (TextView) this.f152720e.findViewById(R.id.kxa);
        this.f152723h.setOnTouchListener(new i7(this));
    }

    @Override // com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public void o() {
        if (this.f152727o == 0 || this.f152731s || this.f152723h == null || getBarLen() == 0) {
            return;
        }
        setPlayTimeText(this.f152728p);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f152723h.getLayoutParams();
        int barLen = getBarLen();
        layoutParams.leftMargin = x(this.f152728p, barLen);
        this.f152723h.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f152721f.getLayoutParams();
        layoutParams2.width = (int) (((this.f152728p * 1.0d) / this.f152727o) * barLen);
        this.f152721f.setLayoutParams(layoutParams2);
        requestLayout();
    }

    @Override // com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar, oq3.d
    public void setIsPlay(boolean z16) {
        this.f181004z = z16;
        super.setIsPlay(z16);
    }

    public void setPlayBtnOnClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f152724i;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void setPlayTimeText(int i16) {
        this.f152725m.setText(n(i16 / 60) + ":" + n(i16 % 60));
    }

    @Override // com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar, oq3.d, com.tencent.mm.pluginsdk.ui.f1
    public void setVideoTotalTime(int i16) {
        this.f152727o = i16;
        this.f152728p = 0;
        this.f152726n.setText(n(this.f152727o / 60) + ":" + n(this.f152727o % 60));
        o();
    }

    public int x(int i16, int i17) {
        if (i16 <= 0) {
            return 0;
        }
        int i18 = this.f152727o;
        return i16 >= i18 ? i17 - (((getBarPointWidth() - getBarPointPaddingLeft()) - getBarPointPaddingRight()) / 2) : (int) (((i16 * 1.0d) / i18) * i17);
    }

    public VideoPlayerSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f181003y = new PInt();
        this.f181004z = false;
        this.A = -1;
        this.B = -1;
        this.C = -1;
    }

    public VideoPlayerSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f181003y = new PInt();
        this.f181004z = false;
        this.A = -1;
        this.B = -1;
        this.C = -1;
    }
}

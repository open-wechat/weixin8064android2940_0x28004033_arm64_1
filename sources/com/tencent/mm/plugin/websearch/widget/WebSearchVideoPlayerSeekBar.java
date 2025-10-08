package com.tencent.mm.plugin.websearch.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar;
import com.tencent.mm.pluginsdk.ui.f1;
import com.tencent.mm.sdk.platformtools.m2;
import ui4.d;
import ui4.e;
import ui4.f;

/* loaded from: classes3.dex */
public class WebSearchVideoPlayerSeekBar extends AdVideoPlayerLoadingBar implements f1 {
    public static final /* synthetic */ int D = 0;
    public int A;
    public int B;
    public int C;

    /* renamed from: y, reason: collision with root package name */
    public float f171688y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f171689z;

    public WebSearchVideoPlayerSeekBar(Context context) {
        super(context);
        this.f171689z = false;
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

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurProgressBarLen() {
        return this.f152721f.getWidth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurTimeByProgressBar() {
        return (int) (((getCurProgressBarLen() * 1.0d) / getBarLen()) * this.f152727o);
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
    public int getBarLen() {
        return this.f152722g.getWidth();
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
        this.f152723h.setOnTouchListener(new d(this));
        this.f152723h.addOnLayoutChangeListener(new e(this));
        this.f152722g.addOnLayoutChangeListener(new f(this));
    }

    @Override // com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public void o() {
        int barLen;
        if (this.f152727o == 0 || this.f152731s || this.f152723h == null || getBarLen() == 0) {
            return;
        }
        if (this.f152728p == this.f152727o) {
            m2.j("MicroMsg.WebSearch.WebSearchVideoPlayerSeekBar", "test", null);
        }
        this.f152725m.setText(n(this.f152728p / 60) + ":" + n(this.f152728p % 60));
        int i16 = this.f152728p;
        if (i16 <= 0) {
            barLen = 0;
        } else {
            int i17 = this.f152727o;
            barLen = i16 >= i17 ? getBarLen() : (int) (((i16 * 1.0d) / i17) * getBarLen());
        }
        y(barLen);
    }

    @Override // com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar, oq3.d
    public void setIsPlay(boolean z16) {
        this.f171689z = z16;
        super.setIsPlay(z16);
    }

    public void setPlayBtnOnClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f152724i;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    @Override // com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar, oq3.d, com.tencent.mm.pluginsdk.ui.f1
    public void setVideoTotalTime(int i16) {
        this.f152727o = i16;
        this.f152728p = 0;
        this.f152726n.setText(n(this.f152727o / 60) + ":" + n(this.f152727o % 60));
        o();
    }

    public void y(int i16) {
        if (i16 > getBarLen()) {
            i16 = getBarLen();
        } else if (i16 < 0) {
            i16 = 0;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f152723h.getLayoutParams();
        layoutParams.leftMargin = (((FrameLayout.LayoutParams) this.f152722g.getLayoutParams()).leftMargin + (i16 > getBarLen() ? getBarLen() : i16)) - (getBarPointWidth() >>> 1);
        this.f152723h.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f152721f.getLayoutParams();
        layoutParams2.width = i16;
        this.f152721f.setLayoutParams(layoutParams2);
        this.f152723h.requestLayout();
        this.f152721f.requestLayout();
    }

    public WebSearchVideoPlayerSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f171689z = false;
        this.A = -1;
        this.B = -1;
        this.C = -1;
    }

    public WebSearchVideoPlayerSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f171689z = false;
        this.A = -1;
        this.B = -1;
        this.C = -1;
    }
}

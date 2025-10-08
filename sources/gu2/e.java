package gu2;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;

/* loaded from: classes13.dex */
public final class e implements q5.a {

    /* renamed from: a */
    public final RelativeLayout f256128a;

    /* renamed from: b */
    public final MMAnimateView f256129b;

    /* renamed from: c */
    public final MultiTouchImageView f256130c;

    /* renamed from: d */
    public final ProgressBar f256131d;

    /* renamed from: e */
    public final WxImageView f256132e;

    public e(RelativeLayout relativeLayout, MMAnimateView mMAnimateView, MultiTouchImageView multiTouchImageView, ProgressBar progressBar, WxImageView wxImageView) {
        this.f256128a = relativeLayout;
        this.f256129b = mMAnimateView;
        this.f256130c = multiTouchImageView;
        this.f256131d = progressBar;
        this.f256132e = wxImageView;
    }

    @Override // q5.a
    public View h() {
        return this.f256128a;
    }
}

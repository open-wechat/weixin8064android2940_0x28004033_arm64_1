package ir3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import pw3.l0;

/* loaded from: classes4.dex */
public final class a implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f272175d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f272176e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMRoundCornerImageView f272177f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f272178g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f272179h;

    public a(View view, Context context, MMRoundCornerImageView mMRoundCornerImageView, TextView textView, float f16) {
        this.f272175d = view;
        this.f272176e = context;
        this.f272177f = mMRoundCornerImageView;
        this.f272178g = textView;
        this.f272179h = f16;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.halfscreen.AdAddBrandHalfScreenHelper$resizeBrandName$1");
        View view = this.f272175d;
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        int width = view.getWidth();
        Context context = this.f272176e;
        int iB = width - (is4.a.b(context, 40) * 2);
        MMRoundCornerImageView mMRoundCornerImageView = this.f272177f;
        int width2 = iB - mMRoundCornerImageView.getWidth();
        ViewGroup.LayoutParams layoutParams = mMRoundCornerImageView.getLayoutParams();
        l0.b(context, this.f272178g, this.f272179h, width2 - ((layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null) != null ? r3.rightMargin : 0));
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.halfscreen.AdAddBrandHalfScreenHelper$resizeBrandName$1");
        return true;
    }
}

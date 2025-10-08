package v72;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;
import com.tencent.mm.plugin.finder.live.view.GuideSquareLivingCardView;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class o1 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final NestedScrollView f379911a;

    /* renamed from: b, reason: collision with root package name */
    public final LinearLayout f379912b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f379913c;

    /* renamed from: d, reason: collision with root package name */
    public final FinderFixedTextView f379914d;

    /* renamed from: e, reason: collision with root package name */
    public final RelativeLayout f379915e;

    /* renamed from: f, reason: collision with root package name */
    public final WeButton f379916f;

    /* renamed from: g, reason: collision with root package name */
    public final GuideSquareLivingCardView f379917g;

    /* renamed from: h, reason: collision with root package name */
    public final GuideSquareLivingCardView f379918h;

    /* renamed from: i, reason: collision with root package name */
    public final GuideSquareLivingCardView f379919i;

    /* renamed from: j, reason: collision with root package name */
    public final ProgressBar f379920j;

    public o1(NestedScrollView nestedScrollView, WeImageView weImageView, RoundCornerRelativeLayout roundCornerRelativeLayout, LinearLayout linearLayout, TextView textView, FinderFixedTextView finderFixedTextView, RelativeLayout relativeLayout, WeButton weButton, GuideSquareLivingCardView guideSquareLivingCardView, GuideSquareLivingCardView guideSquareLivingCardView2, GuideSquareLivingCardView guideSquareLivingCardView3, LinearLayout linearLayout2, ProgressBar progressBar) {
        this.f379911a = nestedScrollView;
        this.f379912b = linearLayout;
        this.f379913c = textView;
        this.f379914d = finderFixedTextView;
        this.f379915e = relativeLayout;
        this.f379916f = weButton;
        this.f379917g = guideSquareLivingCardView;
        this.f379918h = guideSquareLivingCardView2;
        this.f379919i = guideSquareLivingCardView3;
        this.f379920j = progressBar;
    }

    @Override // q5.a
    public View h() {
        return this.f379911a;
    }
}

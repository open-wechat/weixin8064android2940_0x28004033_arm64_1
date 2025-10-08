package wu3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes4.dex */
public final class b extends h3 {

    /* renamed from: d */
    public final TextView f417347d;

    /* renamed from: e */
    public final View f417348e;

    /* renamed from: f */
    public final ImageView f417349f;

    /* renamed from: g */
    public final FrameLayout f417350g;

    /* renamed from: h */
    public final ImageView f417351h;

    /* renamed from: i */
    public final TextView f417352i;

    /* renamed from: m */
    public int f417353m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(View rootView, int i16, s itemSize) {
        super(rootView);
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(itemSize, "itemSize");
        TextView textView = null;
        if (i16 != 0 && i16 != 1) {
            TextView textView2 = (TextView) rootView.findViewById(R.id.o_r);
            if (textView2 != null) {
                textView2.setTextSize(0, pw3.l0.D(R.dimen.a_g));
                textView = textView2;
            }
            this.f417352i = textView;
            return;
        }
        this.f417349f = (ImageView) rootView.findViewById(R.id.cl6);
        TextView textView3 = (TextView) rootView.findViewById(R.id.obc);
        if (textView3 != null) {
            textView3.setTextSize(0, pw3.l0.D(R.dimen.a_g));
        } else {
            textView3 = null;
        }
        this.f417347d = textView3;
        View viewFindViewById = rootView.findViewById(R.id.oc0);
        if (viewFindViewById != 0) {
            viewFindViewById.getLayoutParams().width = itemSize.a();
            textView = viewFindViewById;
        }
        this.f417348e = textView;
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) rootView.findViewById(R.id.jdk);
        if (roundedCornerFrameLayout != null) {
            roundedCornerFrameLayout.setRadius(is4.a.b(rootView.getContext(), 8));
            roundedCornerFrameLayout.getLayoutParams().width = itemSize.a();
            ViewGroup.LayoutParams layoutParams = roundedCornerFrameLayout.getLayoutParams();
            SnsMethodCalculate.markStartTimeMs("getItemCardHeight", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
            SnsMethodCalculate.markEndTimeMs("getItemCardHeight", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
            layoutParams.height = itemSize.f417475d;
        }
        this.f417350g = (FrameLayout) rootView.findViewById(R.id.oy7);
        ImageView imageView = (ImageView) rootView.findViewById(R.id.p0h);
        this.f417351h = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(is4.a.i(rootView.getContext(), R.raw.shortvideo_play_btn));
        }
        if (imageView == null) {
            return;
        }
        imageView.setContentDescription(rootView.getContext().getString(R.string.hjf));
    }

    public final FrameLayout h() {
        SnsMethodCalculate.markStartTimeMs("getVideoContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
        SnsMethodCalculate.markEndTimeMs("getVideoContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
        return this.f417350g;
    }

    public final ImageView i() {
        SnsMethodCalculate.markStartTimeMs("getVideoStatusIcon", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
        SnsMethodCalculate.markEndTimeMs("getVideoStatusIcon", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
        return this.f417351h;
    }

    public final void j(int i16) {
        SnsMethodCalculate.markStartTimeMs("setIconType", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
        this.f417353m = i16;
        SnsMethodCalculate.markEndTimeMs("setIconType", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$ItemViewHolder");
    }
}

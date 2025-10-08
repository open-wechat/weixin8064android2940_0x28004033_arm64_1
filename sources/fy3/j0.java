package fy3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes4.dex */
public final class j0 extends h3 {

    /* renamed from: d */
    public final MMRoundCornerImageView f234183d;

    /* renamed from: e */
    public final ImageView f234184e;

    /* renamed from: f */
    public final TextView f234185f;

    /* renamed from: g */
    public final View f234186g;

    /* renamed from: h */
    public final ImageView f234187h;

    /* renamed from: i */
    public final View f234188i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.nb2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        MMRoundCornerImageView mMRoundCornerImageView = (MMRoundCornerImageView) viewFindViewById;
        this.f234183d = mMRoundCornerImageView;
        View viewFindViewById2 = itemView.findViewById(R.id.nb4);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.f234184e = imageView;
        View viewFindViewById3 = itemView.findViewById(R.id.nb3);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f234185f = textView;
        View viewFindViewById4 = itemView.findViewById(R.id.naz);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f234186g = viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.nb0);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f234187h = (ImageView) viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.s6y);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f234188i = viewFindViewById6;
        int iWc = l4.Wc();
        h(mMRoundCornerImageView, iWc);
        h(textView, iWc);
        h(viewFindViewById4, iWc);
        h(imageView, iWc / 3);
    }

    public final void h(View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("changeViewSize", "com.tencent.mm.plugin.sns.ui.adapter.StarSlotItemViewHolder");
        kotlin.jvm.internal.o.g(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.width = i16;
        layoutParams2.height = i16;
        view.setLayoutParams(layoutParams2);
        SnsMethodCalculate.markEndTimeMs("changeViewSize", "com.tencent.mm.plugin.sns.ui.adapter.StarSlotItemViewHolder");
    }

    public final TextView i() {
        SnsMethodCalculate.markStartTimeMs("getContentIv", "com.tencent.mm.plugin.sns.ui.adapter.StarSlotItemViewHolder");
        SnsMethodCalculate.markEndTimeMs("getContentIv", "com.tencent.mm.plugin.sns.ui.adapter.StarSlotItemViewHolder");
        return this.f234185f;
    }

    public final MMRoundCornerImageView j() {
        SnsMethodCalculate.markStartTimeMs("getImageIv", "com.tencent.mm.plugin.sns.ui.adapter.StarSlotItemViewHolder");
        SnsMethodCalculate.markEndTimeMs("getImageIv", "com.tencent.mm.plugin.sns.ui.adapter.StarSlotItemViewHolder");
        return this.f234183d;
    }

    public final ImageView k() {
        SnsMethodCalculate.markStartTimeMs("getSightIcon", "com.tencent.mm.plugin.sns.ui.adapter.StarSlotItemViewHolder");
        SnsMethodCalculate.markEndTimeMs("getSightIcon", "com.tencent.mm.plugin.sns.ui.adapter.StarSlotItemViewHolder");
        return this.f234184e;
    }
}

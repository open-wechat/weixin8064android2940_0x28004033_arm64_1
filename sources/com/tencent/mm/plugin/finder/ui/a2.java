package com.tencent.mm.plugin.finder.ui;

import android.text.SpannableString;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.neattextview.textview.view.NeatTextView;

/* loaded from: classes2.dex */
public final class a2 extends com.tencent.mm.plugin.finder.convert.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(c75.s0 holder, BaseFinderFeed currentItem) {
        super(holder, currentItem);
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(currentItem, "currentItem");
    }

    @Override // com.tencent.mm.plugin.finder.convert.b, com.tencent.mm.plugin.finder.convert.n0
    public void a() {
    }

    @Override // com.tencent.mm.plugin.finder.convert.b, com.tencent.mm.plugin.finder.convert.o0
    public void b() {
        SpannableString flowCardDescSpan;
        NeatTextView neatTextView = (NeatTextView) this.f97405d.n(R.id.tgk);
        BaseFinderFeed baseFinderFeed = this.f97406e;
        if (baseFinderFeed.getFeedObject().isLive()) {
            flowCardDescSpan = baseFinderFeed.getFeedObject().getFlowCardDescSpan();
            if (flowCardDescSpan == null) {
                flowCardDescSpan = new SpannableString(baseFinderFeed.getFeedObject().getDescription());
            }
        } else {
            flowCardDescSpan = baseFinderFeed.getFeedObject().getFlowCardDescSpan();
            if (flowCardDescSpan == null) {
                flowCardDescSpan = new SpannableString("");
            }
        }
        if (flowCardDescSpan.length() == 0) {
            if (neatTextView == null) {
                return;
            }
            neatTextView.setVisibility(4);
        } else {
            if (neatTextView != null) {
                neatTextView.setVisibility(0);
            }
            if (neatTextView != null) {
                neatTextView.b(flowCardDescSpan);
            }
        }
    }
}

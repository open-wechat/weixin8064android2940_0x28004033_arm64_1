package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class ob extends mi {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob(MMActivity context, nb presenter, int i16, int i17) {
        super(context, presenter, i16, i17);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public View g() {
        return this.f103030d.findViewById(R.id.dg3);
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public void p(ArrayList data) {
        kotlin.jvm.internal.o.g(data, "data");
        super.p(data);
        RefreshLoadMoreLayout refreshLoadMoreLayoutL = l();
        View viewInflate = com.tencent.mm.ui.ad.b(this.f103030d).inflate(R.layout.bsf, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayoutL.setLoadMoreFooter(viewInflate);
    }
}

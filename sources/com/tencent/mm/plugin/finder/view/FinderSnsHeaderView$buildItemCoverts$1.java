package com.tencent.mm.plugin.finder.view;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.tt;
import com.tencent.mm.plugin.finder.convert.xv;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/finder/view/FinderSnsHeaderView$buildItemCoverts$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderSnsHeaderView$buildItemCoverts$1 implements c75.s {
    final /* synthetic */ FinderSnsHeaderView this$0;

    public FinderSnsHeaderView$buildItemCoverts$1(FinderSnsHeaderView finderSnsHeaderView) {
        this.this$0 = finderSnsHeaderView;
    }

    @Override // c75.s
    public c75.r getItemConvert(int type) throws Resources.NotFoundException {
        if (type == 2004) {
            return new tt();
        }
        if (type != 2015) {
            j42.k.a(this.this$0.f123642d, type);
            return new com.tencent.mm.plugin.finder.convert.l2();
        }
        xv xvVar = new xv();
        FinderSnsHeaderView finderSnsHeaderView = this.this$0;
        xvVar.f99280e = 1;
        float fMin = (Math.min(finderSnsHeaderView.getContext().getResources().getDisplayMetrics().heightPixels, finderSnsHeaderView.getContext().getResources().getDisplayMetrics().widthPixels) - is4.a.b(finderSnsHeaderView.getContext(), 16)) / 3.5f;
        if (fMin <= 0.0f) {
            fMin = finderSnsHeaderView.getContext().getResources().getDimension(R.dimen.by);
        }
        xvVar.f99281f = (int) ((fMin * 4) / 3);
        return xvVar;
    }
}

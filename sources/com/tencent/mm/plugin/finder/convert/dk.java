package com.tencent.mm.plugin.finder.convert;

import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.music.FinderImgFeedMusicTag;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class dk extends ee {
    public final View Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk(View itemView, com.tencent.mm.plugin.finder.feed.j8 contract) {
        super(contract, false, 0, true, 2, null);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(contract, "contract");
        this.Z = itemView;
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void G0(c75.s0 holder, BaseFinderFeed baseFinderFeed) {
        sf2.c1 item = (sf2.c1) baseFinderFeed;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
    }

    @Override // com.tencent.mm.plugin.finder.convert.ee, com.tencent.mm.plugin.finder.convert.od
    /* renamed from: H1 */
    public void I(c75.s0 holder, sf2.c1 item, int i16, int i17) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.I(holder, item, i16, i17);
        ((FinderImageBanner) holder.n(R.id.f41389fs3)).k();
    }

    @Override // com.tencent.mm.plugin.finder.convert.ee, c75.r
    /* renamed from: I1 */
    public void h(c75.s0 holder, sf2.c1 item, int i16, int i17, boolean z16, List list) throws Exception {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        holder.n(R.id.c79).setOnClickListener(new bk(holder));
    }

    @Override // c75.r
    public View c(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        return this.Z;
    }

    @Override // com.tencent.mm.plugin.finder.convert.ee, com.tencent.mm.plugin.finder.convert.od, c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) holder.n(R.id.fs6);
        com.tencent.mm.plugin.finder.view.fq fqVar = com.tencent.mm.plugin.finder.view.fq.f124216e;
        com.tencent.mm.plugin.finder.view.k0 k0Var = new com.tencent.mm.plugin.finder.view.k0();
        k0Var.f124465c = this.f98484f.Z1();
        KeyEvent.Callback callbackN = holder.n(R.id.h8n);
        kotlin.jvm.internal.o.f(callbackN, "getView(...)");
        k0Var.f124464b = (s65.o1) callbackN;
        k0Var.f124463a = recyclerView;
        finderMediaLayout.b(fqVar, k0Var);
        finderMediaLayout.getImageBanner().d(new ck(holder, finderMediaLayout));
    }

    @Override // com.tencent.mm.plugin.finder.convert.ee, com.tencent.mm.plugin.finder.convert.od
    public void j0(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.j0(holder);
        FinderImgFeedMusicTag finderImgFeedMusicTag = (FinderImgFeedMusicTag) holder.n(R.id.agy);
        if (finderImgFeedMusicTag != null) {
            finderImgFeedMusicTag.e();
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void w(c75.s0 holder, BaseFinderFeed baseFinderFeed, int i16) {
        sf2.c1 item = (sf2.c1) baseFinderFeed;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
    }
}

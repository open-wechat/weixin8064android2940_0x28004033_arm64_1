package com.tencent.mm.plugin.finder.ui;

import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderShareGuideShowEvent;
import com.tencent.mm.plugin.finder.convert.bq;
import com.tencent.mm.plugin.finder.feed.FinderLoaderFeedUIContract$Presenter$buildItemCoverts$1;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0016\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002J \u0010\u000f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a8\u0006\u0010"}, d2 = {"com/tencent/mm/plugin/finder/ui/ShareRelPresenter$buildItemCoverts$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "Lc75/s0;", "holder", "position", "Loh5/f0;", "addListener", "Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;", "item", "Lwq4/xm2;", "shareUserInfo", "refreshThankForwardButton", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class ShareRelPresenter$buildItemCoverts$1 implements c75.s {
    private byte _hellAccFlag_;
    final /* synthetic */ zk this$0;

    public ShareRelPresenter$buildItemCoverts$1(zk zkVar) {
        this.this$0 = zkVar;
    }

    public final void addListener(final c75.s0 holder, final int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (holder.itemView.getTag(R.id.g2e) != null) {
            return;
        }
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        final zk zkVar = this.this$0;
        IListener<FinderShareGuideShowEvent> iListener = new IListener<FinderShareGuideShowEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.ui.ShareRelPresenter$buildItemCoverts$1$addListener$1
            {
                this.__eventId = -1456508534;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderShareGuideShowEvent event = (FinderShareGuideShowEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.cd cdVar = event.f51669g;
                if (cdVar != null) {
                    if (i16 == cdVar.f212486a) {
                        com.tencent.mm.sdk.platformtools.m2.j(zkVar.V, "type:" + cdVar.f212487b + " position:" + cdVar.f212486a, null);
                        c75.s0 s0Var = holder;
                        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
                        if (cdVar.f212487b == 1) {
                            if (finderVideoLayout != null) {
                                xm2.h9.c(finderVideoLayout, false, 1, null);
                            }
                            FrameLayout frameLayout = (FrameLayout) s0Var.n(R.id.g2r);
                            if (frameLayout != null) {
                                frameLayout.setVisibility(0);
                            }
                        } else {
                            if (finderVideoLayout != null) {
                                xm2.h9.d(finderVideoLayout, 0, null, null, 7, null);
                            }
                            FrameLayout frameLayout2 = (FrameLayout) s0Var.n(R.id.g2r);
                            if (frameLayout2 != null) {
                                frameLayout2.setVisibility(8);
                            }
                        }
                    }
                }
                return true;
            }
        };
        holder.itemView.setTag(R.id.g2e, iListener);
        this.this$0.X.add(iListener);
        iListener.alive();
    }

    @Override // c75.s
    public c75.r getItemConvert(int type) {
        if (type == 2016) {
            BaseFeedLoader baseFeedLoader = this.this$0.f101244s;
            kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader");
            List list = ((FinderFeedShareRelativeListLoader) baseFeedLoader).N;
            MMActivity context = this.this$0.f101370d;
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
            return new bq(jzVar != null ? jzVar.J3() : null, this.this$0.f101376m, list);
        }
        zk zkVar = this.this$0;
        zkVar.getClass();
        c75.r itemConvert = new FinderLoaderFeedUIContract$Presenter$buildItemCoverts$1(zkVar).getItemConvert(type);
        if (itemConvert instanceof com.tencent.mm.plugin.finder.convert.ag) {
            zk zkVar2 = this.this$0;
            return new ok(this.this$0, this, zkVar2.f101378o, zkVar2.f103123u, zkVar2.f101376m);
        }
        if (!(itemConvert instanceof com.tencent.mm.plugin.finder.convert.ee)) {
            return itemConvert;
        }
        zk zkVar3 = this.this$0;
        return new pk(this.this$0, zkVar3.f103123u, zkVar3.f101376m);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void refreshThankForwardButton(c75.s0 r40, com.tencent.mm.plugin.finder.model.BaseFinderFeed r41, wq4.xm2 r42) {
        /*
            Method dump skipped, instructions count: 677
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.ShareRelPresenter$buildItemCoverts$1.refreshThankForwardButton(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed, wq4.xm2):void");
    }
}

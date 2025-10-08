package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public class z8 extends l0 {

    /* renamed from: r, reason: collision with root package name */
    public final boolean f105372r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f105373s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f105374t;

    /* renamed from: u, reason: collision with root package name */
    public final FinderFeedDetailUIContract$Presenter$feedChangeListener$1 f105375u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f105376v;

    /* renamed from: w, reason: collision with root package name */
    public final di5.l f105377w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.tencent.mm.plugin.finder.feed.FinderFeedDetailUIContract$Presenter$feedChangeListener$1] */
    public z8(int i16, MMActivity context, boolean z16, boolean z17, boolean z18, int i17, kotlin.jvm.internal.i iVar) {
        super(context, 0, 2, null);
        z16 = (i17 & 4) != 0 ? false : z16;
        z17 = (i17 & 8) != 0 ? false : z17;
        kotlin.jvm.internal.o.g(context, "context");
        this.f105372r = z16;
        this.f105373s = z17;
        this.f105374t = new ArrayList();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f105375u = new IListener<FeedUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderFeedDetailUIContract$Presenter$feedChangeListener$1
            {
                this.__eventId = 439877283;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.T(0L, new w8(this.f100284d, event));
                return true;
            }
        };
        this.f105377w = new x8(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void J() {
        r0 r0Var = this.f101373g;
        if (r0Var != null) {
            r0Var.n(this.f105374t);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void L() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void M(r0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.M(callback);
        alive();
        MMActivity activity = this.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((FinderFeedMegaVideoBtnAnimUIC) d05.z.f207384a.a(activity).a(FinderFeedMegaVideoBtnAnimUIC.class)).C3(callback.getRecyclerView());
        r0 r0Var = this.f101373g;
        RecyclerView recyclerView = r0Var != null ? r0Var.getRecyclerView() : null;
        FinderRecyclerView finderRecyclerView = recyclerView instanceof FinderRecyclerView ? (FinderRecyclerView) recyclerView : null;
        if (finderRecyclerView == null) {
            return;
        }
        finderRecyclerView.setSkipsTouchInterceptionListener(this.f105377w);
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0, com.tencent.mm.plugin.finder.feed.j8
    public boolean b0() {
        return this.f105373s;
    }

    @Override // com.tencent.mm.plugin.finder.feed.nn
    public int c(BaseFinderFeed feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        sf2.j5 j5VarL0 = l0();
        return j5VarL0 != null && (feed.getItemId() > j5VarL0.getItemId() ? 1 : (feed.getItemId() == j5VarL0.getItemId() ? 0 : -1)) == 0 ? 0 : -1;
    }

    @Override // com.tencent.mm.plugin.finder.feed.nn
    public ArrayList e() {
        return this.f105374t;
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public c75.s f() {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderFeedDetailUIContract$Presenter$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type != 2) {
                    if (type != 4) {
                        if (type == 9) {
                            z8 z8Var = this.this$0;
                            return new com.tencent.mm.plugin.finder.convert.xe(z8Var.f101378o, z8Var, z8Var.f105372r, 0, 0, 24, null);
                        }
                        if (type != 3001) {
                            if (type != 3002) {
                                j42.k.a(this.this$0.s(), type);
                                return new com.tencent.mm.plugin.finder.convert.l2();
                            }
                        }
                    }
                    z8 z8Var2 = this.this$0;
                    return new com.tencent.mm.plugin.finder.convert.ag(z8Var2.f101378o, z8Var2, z8Var2.f105372r, 0, false, 24, null);
                }
                z8 z8Var3 = this.this$0;
                return new com.tencent.mm.plugin.finder.convert.ee(z8Var3, z8Var3.f105372r, 0, false, 12, null);
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k(BaseFinderFeed feed, tw4.g4 menu, com.tencent.mm.ui.widget.dialog.i1 sheet, c75.s0 holder) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (this.f105373s) {
            menu.b(108, R.string.f46338t0, R.raw.icons_outlined_delete);
            MMActivity context = this.f101370d;
            kotlin.jvm.internal.o.g(context, "context");
            if (feed.getFeedObject().isCommentClose() || !com.tencent.mm.plugin.finder.assist.v4.f97129a.a0(context)) {
                menu.g(107, context.getString(R.string.cwf), R.raw.icons_outlined_comment);
            } else {
                menu.g(106, context.getString(R.string.f47285cv4), R.raw.icons_outlined_comment_close);
            }
        }
        super.k(feed, menu, sheet, holder);
        com.tencent.mm.sdk.platformtools.m2.j(s(), "createSecond MenumentionListSelected : " + feed.getFeedObject().getMentionListSelected(), null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k0() {
    }

    public final sf2.j5 l0() {
        ArrayList arrayList = this.f105374t;
        if (com.tencent.mm.sdk.platformtools.x8.L0(arrayList)) {
            return null;
        }
        return (sf2.j5) arrayList.get(0);
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public boolean o() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0, gj2.a
    public void onDetach() {
        super.onDetach();
        dead();
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public sf2.j5 r(int i16) {
        return l0();
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public DataBuffer t() {
        DataBuffer dataBuffer;
        sf2.j5 j5VarL0 = l0();
        ArrayList arrayList = null;
        byte b16 = 0;
        byte b17 = 0;
        byte b18 = 0;
        if (j5VarL0 != null) {
            dataBuffer = new DataBuffer(j5VarL0, arrayList, 2, b18 == true ? 1 : 0);
        } else {
            dataBuffer = new DataBuffer(b17 == true ? 1 : 0, 1, b16 == true ? 1 : 0);
        }
        return dataBuffer;
    }
}

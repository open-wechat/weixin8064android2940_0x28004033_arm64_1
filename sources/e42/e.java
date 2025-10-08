package e42;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderNativeDramaUnlockEvent;
import com.tencent.mm.plugin.finder.drama.timeline.FinderNativeDramaTimelineContract$Presenter$unlockEvent$1;
import com.tencent.mm.plugin.finder.drama.timeline.FinderNativeDramaTimelineFeedLoader;
import com.tencent.mm.plugin.finder.feed.ji;
import com.tencent.mm.plugin.finder.feed.mi;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.feed.r0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import e42.d;
import e42.e;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.n;
import org.json.JSONException;
import ph5.h0;
import sf2.j5;
import tw4.g4;
import wq4.s04;

/* loaded from: classes2.dex */
public final class e extends ji {
    public final Map A;

    /* renamed from: t, reason: collision with root package name */
    public long f218457t;

    /* renamed from: u, reason: collision with root package name */
    public long f218458u;

    /* renamed from: v, reason: collision with root package name */
    public final s04 f218459v;

    /* renamed from: w, reason: collision with root package name */
    public int f218460w;

    /* renamed from: x, reason: collision with root package name */
    public final FinderNativeDramaTimelineContract$Presenter$unlockEvent$1 f218461x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f218462y;

    /* renamed from: z, reason: collision with root package name */
    public final Map f218463z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.tencent.mm.plugin.finder.drama.timeline.FinderNativeDramaTimelineContract$Presenter$unlockEvent$1] */
    public e(MMActivity context, long j16, long j17, s04 s04Var, int i16) {
        super(context);
        o.g(context, "context");
        this.f218457t = j16;
        this.f218458u = j17;
        this.f218459v = s04Var;
        this.f218460w = i16;
        final MMActivity mMActivity = this.f101370d;
        this.f218461x = new IListener<FinderNativeDramaUnlockEvent>(mMActivity) { // from class: com.tencent.mm.plugin.finder.drama.timeline.FinderNativeDramaTimelineContract$Presenter$unlockEvent$1
            {
                this.__eventId = -1031392004;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                s04 s04Var2;
                LinkedList list;
                FinderNativeDramaUnlockEvent event = (FinderNativeDramaUnlockEvent) iEvent;
                o.g(event, "event");
                e eVar = this.f99518d;
                if (eVar.f218457t == event.f51654g.f213660b && (s04Var2 = eVar.f218459v) != null && (list = s04Var2.getList(0)) != null) {
                    h0.A(list, new d(event));
                }
                return false;
            }
        };
        this.f218463z = new LinkedHashMap();
        this.A = new LinkedHashMap();
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void L() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            BaseFeedLoader.requestLoadMore$default(baseFeedLoader, false, 1, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k(BaseFinderFeed feed, g4 menu, i1 sheet, s0 holder) throws JSONException, Resources.NotFoundException {
        o.g(feed, "feed");
        o.g(menu, "menu");
        o.g(sheet, "sheet");
        o.g(holder, "holder");
        super.k(feed, menu, sheet, holder);
        menu.removeItem(305);
        menu.removeItem(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET);
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k0() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            baseFeedLoader.requestRefresh();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji
    public void n0(BaseFinderFeedLoader model, mi callback) {
        o.g(model, "model");
        o.g(callback, "callback");
        super.n0(model, callback);
        BaseFeedLoader baseFeedLoader = this.f101244s;
        o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.drama.timeline.FinderNativeDramaTimelineFeedLoader");
        FinderNativeDramaTimelineFeedLoader finderNativeDramaTimelineFeedLoader = (FinderNativeDramaTimelineFeedLoader) baseFeedLoader;
        i iVar = (i) callback;
        MMActivity mMActivity = iVar.f103030d;
        View viewFindViewById = mMActivity.findViewById(R.id.lbi);
        o.f(viewFindViewById, "findViewById(...)");
        iVar.f218469r = viewFindViewById;
        View viewFindViewById2 = mMActivity.findViewById(R.id.m2d);
        o.f(viewFindViewById2, "findViewById(...)");
        iVar.f218470s = viewFindViewById2;
        iVar.y();
        finderNativeDramaTimelineFeedLoader.f99530q = new a(finderNativeDramaTimelineFeedLoader, iVar, this);
        alive();
    }

    public final void o0() {
        int i16;
        DataBuffer<T> dataList;
        List dataList2;
        if (this.f218460w != 1) {
            return;
        }
        r0 r0Var = this.f101373g;
        i iVar = r0Var instanceof i ? (i) r0Var : null;
        if (iVar == null || iVar.f218471t == -1) {
            return;
        }
        BaseFeedLoader baseFeedLoader = this.f101244s;
        int size = 0;
        if (baseFeedLoader == null || (dataList2 = baseFeedLoader.getDataList()) == null) {
            i16 = -1;
        } else {
            Iterator it = dataList2.iterator();
            i16 = 0;
            while (it.hasNext()) {
                if (((j5) it.next()).getItemId() == iVar.f218471t) {
                    break;
                } else {
                    i16++;
                }
            }
            i16 = -1;
        }
        iVar.f218471t = -1L;
        BaseFeedLoader baseFeedLoader2 = this.f101244s;
        if (baseFeedLoader2 != null && (dataList = baseFeedLoader2.getDataList()) != 0) {
            size = dataList.size();
        }
        int i17 = (size - 1) - i16;
        m2.j(this.f101243r, "showFeedAfterPromotion " + i16 + ' ' + i17, null);
        if (i16 == -1 || i17 < 0) {
            c2 adapter = iVar.getRecyclerView().getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        } else {
            c2 adapter2 = iVar.getRecyclerView().getAdapter();
            if (adapter2 != null) {
                adapter2.notifyItemRangeInserted(i16 + 1, i17);
            }
        }
        iVar.l().setEnableLoadMore(true);
        RefreshLoadMoreLayout refreshLoadMoreLayoutL = iVar.l();
        View viewInflate = ad.b(this.f101370d).inflate(R.layout.bs8, (ViewGroup) null);
        o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayoutL.setLoadMoreFooter(viewInflate);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0, gj2.a
    public void onDetach() {
        super.onDetach();
        dead();
    }

    public final void r0(String str) {
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((q32.a) ((n) a20.Ia).getValue()).p()).booleanValue()) {
            int i16 = c4.f198366n;
            b4 b4Var = new b4(this.f101370d);
            b4Var.f198353c = str;
            b4Var.c();
        }
        m2.j(this.f101243r, str, null);
    }
}

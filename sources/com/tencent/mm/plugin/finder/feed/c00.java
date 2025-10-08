package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.res.Resources;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ActivityFeedRemoveEvent;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.autogen.events.FinderTagClickEvent;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.music.FinderFollowTopicHeaderView;
import com.tencent.mm.plugin.finder.storage.m20;
import com.tencent.mm.plugin.finder.view.FinderTagView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import wq4.a72;
import wq4.bb2;
import wq4.q04;
import wq4.sr2;
import wq4.vb5;
import wq4.vr2;

/* loaded from: classes2.dex */
public class c00 extends t0 {
    public int A;
    public final FinderTopicFeedUIContract$TopicFeedPresenter$feedProgressListener$1 B;
    public y00.i0 C;
    public final s65.q1 D;

    /* renamed from: i */
    public final String f100569i;

    /* renamed from: m */
    public int f100570m;

    /* renamed from: n */
    public long f100571n;

    /* renamed from: o */
    public String f100572o;

    /* renamed from: p */
    public int f100573p;

    /* renamed from: q */
    public vr2 f100574q;

    /* renamed from: r */
    public long f100575r;

    /* renamed from: s */
    public bb2 f100576s;

    /* renamed from: t */
    public sr2 f100577t;

    /* renamed from: u */
    public int f100578u;

    /* renamed from: v */
    public int f100579v;

    /* renamed from: w */
    public final kz f100580w;

    /* renamed from: x */
    public IListener f100581x;

    /* renamed from: y */
    public IListener f100582y;

    /* renamed from: z */
    public final to2.d2 f100583z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.tencent.mm.plugin.finder.feed.FinderTopicFeedUIContract$TopicFeedPresenter$feedProgressListener$1] */
    public c00(MMActivity context, int i16, int i17, BaseFinderFeedLoader loader) {
        super(context, i16, i17, loader);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(loader, "loader");
        this.f100569i = "Finder.FinderTopicFeedUIContract.TopicFeedPresenter";
        this.f100572o = "";
        vr2 vr2Var = new vr2();
        com.tencent.mm.plugin.finder.view.jj jjVar = FinderTagView.f123659w;
        vr2Var.set(1, -1L);
        this.f100574q = vr2Var;
        this.f100580w = new kz(null, 1, null);
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.d2.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f100583z = (to2.d2) c1VarA;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.B = new IListener<FeedPostProgressEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderTopicFeedUIContract$TopicFeedPresenter$feedProgressListener$1
            {
                this.__eventId = 1870727551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedPostProgressEvent event = (FeedPostProgressEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                c00 c00Var = this.f100325d;
                String str = c00Var.f100569i;
                StringBuilder sb6 = new StringBuilder("feedProgressListener localId:");
                dl.ha haVar = event.f51597g;
                sb6.append(haVar.f213014a);
                sb6.append(", progress:");
                sb6.append(haVar.f213015b);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                BaseFeedLoader baseFeedLoader = c00Var.f103191e;
                kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader");
                ((BaseFinderFeedLoader) baseFeedLoader).updateProgressByLocalId(haVar.f213014a);
                return true;
            }
        };
        this.D = new pz(this, context);
    }

    public final boolean J(vr2 tag) {
        kotlin.jvm.internal.o.g(tag, "tag");
        long j16 = tag.getLong(1);
        com.tencent.mm.plugin.finder.view.jj jjVar = FinderTagView.f123659w;
        return j16 == -1;
    }

    public final void L(di5.a aVar) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        j1 j1Var = this.f103192f;
        if (j1Var != null && (recyclerView2 = j1Var.getRecyclerView()) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "scrollToTop", "(Lkotlin/jvm/functions/Function0;)V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView2.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView2, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "scrollToTop", "(Lkotlin/jvm/functions/Function0;)V", "Undefined", "scrollToPosition", "(I)V");
        }
        j1 j1Var2 = this.f103192f;
        if (j1Var2 == null || (recyclerView = j1Var2.getRecyclerView()) == null) {
            return;
        }
        recyclerView.post(new b00(aVar));
    }

    public final void M(s65.q3 reason) throws Resources.NotFoundException {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        View f200111x;
        TextView textView;
        RefreshLoadMoreLayout refreshLoadMoreLayout2;
        View f200111x2;
        TextView textView2;
        RefreshLoadMoreLayout refreshLoadMoreLayout3;
        View f200111x3;
        TextView textView3;
        TextView textView4;
        kotlin.jvm.internal.o.g(reason, "reason");
        Object obj = reason.f352592e;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader.TopicResponse");
        com.tencent.mm.plugin.finder.feed.model.g9 g9Var = (com.tencent.mm.plugin.finder.feed.model.g9) obj;
        if (g9Var.getHasMore()) {
            j1 j1Var = this.f103192f;
            RefreshLoadMoreLayout refreshLoadMoreLayout4 = j1Var != null ? j1Var.f101166n : null;
            if (refreshLoadMoreLayout4 == null) {
                return;
            }
            refreshLoadMoreLayout4.setEnableLoadMore(true);
            return;
        }
        if (this.f100570m != 7) {
            j1 j1Var2 = this.f103192f;
            if (j1Var2 != null && (refreshLoadMoreLayout2 = j1Var2.f101166n) != null && (f200111x2 = refreshLoadMoreLayout2.getF200111x()) != null && (textView2 = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
                textView2.setText(R.string.el3);
            }
            j1 j1Var3 = this.f103192f;
            if (j1Var3 == null || (refreshLoadMoreLayout = j1Var3.f101166n) == null || (f200111x = refreshLoadMoreLayout.getF200111x()) == null || (textView = (TextView) f200111x.findViewById(R.id.ili)) == null) {
                return;
            }
            textView.setTextColor(this.f103190d.getResources().getColor(R.color.FG_2));
            return;
        }
        BaseFeedLoader baseFeedLoader = this.f103191e;
        int size = baseFeedLoader.getSize();
        String str = "setNoMoreForActivity :" + reason + " response:" + g9Var.f102028b + " size:" + baseFeedLoader.getDataList().size() + " size11: " + size;
        String str2 = this.f100569i;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        j1 j1Var4 = this.f103192f;
        if (j1Var4 == null || (refreshLoadMoreLayout3 = j1Var4.f101166n) == null || (f200111x3 = refreshLoadMoreLayout3.getF200111x()) == null) {
            return;
        }
        Context context = f200111x3.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean zO1 = ((com.tencent.mm.plugin.finder.activity.uic.o) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.activity.uic.o.class)).o1();
        j1 j1Var5 = this.f103192f;
        i00 i00Var = j1Var5 instanceof i00 ? (i00) j1Var5 : null;
        View view = i00Var != null ? i00Var.N : null;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "setNoMoreForActivity size:" + size, null);
        if (size <= 0) {
            View view2 = view;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(f200111x3, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            f200111x3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(f200111x3, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById = view2 != null ? view2.findViewById(R.id.dft) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                View view3 = viewFindViewById;
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = view2 != null ? view2.findViewById(R.id.m2g) : null;
            if (viewFindViewById2 != null) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                View view4 = viewFindViewById2;
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById3 = view2 != null ? view2.findViewById(R.id.lbi) : null;
            if (viewFindViewById3 != null) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                View view5 = viewFindViewById3;
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (zO1) {
                if (view2 == null || (textView4 = (TextView) view2.findViewById(R.id.dft)) == null) {
                    return;
                }
                textView4.setTextColor(f200111x3.getResources().getColor(R.color.BW_100_Alpha_0_3));
                return;
            }
            if (view2 == null || (textView3 = (TextView) view2.findViewById(R.id.dft)) == null) {
                return;
            }
            textView3.setTextColor(f200111x3.getResources().getColor(R.color.FG_2));
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList6.add(0);
        Collections.reverse(arrayList6);
        View view6 = view;
        ie0.a.d(f200111x3, arrayList6.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        f200111x3.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(f200111x3, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById4 = f200111x3.findViewById(R.id.ili);
        if (viewFindViewById4 != null) {
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(viewFindViewById4, arrayList7.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById5 = f200111x3.findViewById(R.id.ilg);
        if (viewFindViewById5 != null) {
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(viewFindViewById5, arrayList8.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (view6 != null) {
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(view6, arrayList9.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedPresenter", "setNoMoreForActivity", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (zO1) {
            int color = f200111x3.getResources().getColor(R.color.BW_100_Alpha_0_3);
            View viewFindViewById6 = f200111x3.findViewById(R.id.bdv);
            if (viewFindViewById6 != null) {
                viewFindViewById6.setBackground(f200111x3.getResources().getDrawable(R.drawable.yr));
            }
            View viewFindViewById7 = f200111x3.findViewById(R.id.i0a);
            if (viewFindViewById7 != null) {
                viewFindViewById7.setBackgroundColor(color);
            }
            View viewFindViewById8 = f200111x3.findViewById(R.id.m3v);
            if (viewFindViewById8 != null) {
                viewFindViewById8.setBackgroundColor(color);
                return;
            }
            return;
        }
        int color2 = f200111x3.getResources().getColor(R.color.FG_2);
        View viewFindViewById9 = f200111x3.findViewById(R.id.bdv);
        if (viewFindViewById9 != null) {
            viewFindViewById9.setBackground(f200111x3.getResources().getDrawable(R.drawable.yt));
        }
        View viewFindViewById10 = f200111x3.findViewById(R.id.i0a);
        if (viewFindViewById10 != null) {
            viewFindViewById10.setBackgroundColor(color2);
        }
        View viewFindViewById11 = f200111x3.findViewById(R.id.m3v);
        if (viewFindViewById11 != null) {
            viewFindViewById11.setBackgroundColor(color2);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public c75.s c() {
        int i16 = this.f100570m;
        if (i16 == 7) {
            return new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderTopicFeedUIContract$TopicFeedPresenter$buildCampaignConvert$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    if (type == -5) {
                        return new com.tencent.mm.plugin.finder.convert.ug();
                    }
                    if (type == -3) {
                        return new com.tencent.mm.plugin.finder.convert.xi();
                    }
                    if (type != 2) {
                        if (type != 4 && type != 9) {
                            if (type != 3001) {
                                if (type != 3002) {
                                    return new com.tencent.mm.plugin.finder.convert.l2();
                                }
                            }
                        }
                        com.tencent.mm.plugin.finder.convert.mj mjVar = new com.tencent.mm.plugin.finder.convert.mj(0, null, null, null, 15, null);
                        mjVar.f98762o = this.this$0.f100580w;
                        return mjVar;
                    }
                    com.tencent.mm.plugin.finder.convert.cg cgVar = new com.tencent.mm.plugin.finder.convert.cg(0, null, null, null, 15, null);
                    cgVar.f98762o = this.this$0.f100580w;
                    return cgVar;
                }
            };
        }
        if (i16 == 15 || i16 == 18) {
            final boolean z16 = i16 == 15;
            final List listI = i16 == 15 ? ph5.c0.i(com.tencent.mm.plugin.finder.convert.gr.f97897f, com.tencent.mm.plugin.finder.convert.gr.f97896e, com.tencent.mm.plugin.finder.convert.gr.f97895d) : ph5.c0.i(com.tencent.mm.plugin.finder.convert.gr.f97899h, com.tencent.mm.plugin.finder.convert.gr.f97896e, com.tencent.mm.plugin.finder.convert.gr.f97895d, com.tencent.mm.plugin.finder.convert.gr.f97900i);
            return new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderTopicFeedUIContract$TopicFeedPresenter$buildMusicConvert$1
                /* JADX WARN: Removed duplicated region for block: B:23:0x0033  */
                @Override // c75.s
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public c75.r getItemConvert(int r7) {
                    /*
                        r6 = this;
                        r0 = 2
                        if (r7 == r0) goto L18
                        r1 = 4
                        if (r7 == r1) goto L18
                        r1 = 9
                        if (r7 == r1) goto L18
                        r1 = 3001(0xbb9, float:4.205E-42)
                        if (r7 == r1) goto L18
                        r1 = 3002(0xbba, float:4.207E-42)
                        if (r7 == r1) goto L18
                        com.tencent.mm.plugin.finder.convert.l2 r7 = new com.tencent.mm.plugin.finder.convert.l2
                        r7.<init>()
                        return r7
                    L18:
                        com.tencent.mm.plugin.finder.convert.ir r7 = new com.tencent.mm.plugin.finder.convert.ir
                        java.util.List<com.tencent.mm.plugin.finder.convert.gr> r1 = r1
                        boolean r2 = r2
                        com.tencent.mm.plugin.finder.feed.c00 r3 = r3
                        com.tencent.mm.plugin.finder.feed.j1 r3 = r3.f103192f
                        boolean r4 = r3 instanceof com.tencent.mm.plugin.finder.feed.i00
                        if (r4 == 0) goto L29
                        com.tencent.mm.plugin.finder.feed.i00 r3 = (com.tencent.mm.plugin.finder.feed.i00) r3
                        goto L2a
                    L29:
                        r3 = 0
                    L2a:
                        r4 = 0
                        if (r3 == 0) goto L33
                        r5 = 1
                        boolean r3 = r3.f101102v
                        if (r3 != r5) goto L33
                        goto L34
                    L33:
                        r5 = r4
                    L34:
                        if (r5 == 0) goto L37
                        r0 = 3
                    L37:
                        r7.<init>(r4, r1, r2, r0)
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.FinderTopicFeedUIContract$TopicFeedPresenter$buildMusicConvert$1.getItemConvert(int):c75.r");
                }
            };
        }
        final rz rzVar = new rz(this);
        final tz tzVar = new tz(this);
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderTopicFeedUIContract$TopicFeedPresenter$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new m20(this.this$0.f103190d, null, 0, null, 14, null).h(type, rzVar, tzVar);
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public s65.q1 e() {
        return this.D;
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void f() {
        j1 j1Var = this.f103192f;
        if (j1Var != null) {
            j1Var.n(this.f103191e.getDataListJustForAdapter());
        }
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<FinderTagClickEvent> iListener = new IListener<FinderTagClickEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderTopicFeedUIContract$TopicFeedPresenter$initViewCallback$1
            {
                this.__eventId = 1775861366;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderTagClickEvent event = (FinderTagClickEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new xz(event, this.f100326d));
                return true;
            }
        };
        this.f100581x = iListener;
        iListener.alive();
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void k() {
        boolean zJ = J(this.f100574q);
        BaseFeedLoader baseFeedLoader = this.f103191e;
        if (zJ) {
            kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader");
            int i16 = this.f100573p;
            int i17 = FinderTopicFeedLoader.B;
            ((FinderTopicFeedLoader) baseFeedLoader).d(i16, null);
            return;
        }
        vb5 vb5Var = new vb5();
        vb5Var.set(0, new LinkedList());
        vb5Var.getList(0).add(this.f100574q);
        kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader");
        ((FinderTopicFeedLoader) baseFeedLoader).d(this.f100573p, vb5Var);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void n(j1 callback) {
        RecyclerView recyclerView;
        kotlin.jvm.internal.o.g(callback, "callback");
        super.n(callback);
        alive();
        j1 j1Var = this.f103192f;
        BaseFeedLoader baseFeedLoader = this.f103191e;
        if (j1Var != null) {
            byte[] byteArrayExtra = j1Var.getActivity().getIntent().getByteArrayExtra("key_topic_poi_location");
            if (byteArrayExtra != null) {
                a72 a72Var = new a72();
                a72Var.parseFrom(byteArrayExtra);
                kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader");
                ((FinderTopicFeedLoader) baseFeedLoader).f101803m = a72Var;
            }
            long longExtra = j1Var.getActivity().getIntent().getLongExtra("key_ref_object_id", 0L);
            if (this.f100570m != 7) {
                kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader");
                ((FinderTopicFeedLoader) baseFeedLoader).f101804n = Long.valueOf(longExtra);
            }
            if (this.f100570m == 4) {
                j1Var.f101166n.getRecyclerView().f(new yz(this, j1Var));
            }
            if (this.f100570m == 7) {
                final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
                IListener<ActivityFeedRemoveEvent> iListener = new IListener<ActivityFeedRemoveEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderTopicFeedUIContract$TopicFeedPresenter$onAttach$1$3
                    {
                        this.__eventId = -478908231;
                    }

                    @Override // com.tencent.mm.sdk.event.IListener
                    public boolean callback(IEvent iEvent) {
                        ActivityFeedRemoveEvent event = (ActivityFeedRemoveEvent) iEvent;
                        kotlin.jvm.internal.o.g(event, "event");
                        ah0.v.V(new zz(event, this.f100327d));
                        return false;
                    }
                };
                this.f100582y = iListener;
                iListener.alive();
            }
        }
        kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader");
        ((FinderTopicFeedLoader) baseFeedLoader).A = new a00(this);
        j1 j1Var2 = this.f103192f;
        if (j1Var2 != null && (recyclerView = j1Var2.getRecyclerView()) != null) {
            fg2.s0 s0Var = (fg2.s0) ((dc5.e) d05.u.f207372a.e(dc5.g.class).c(dc5.e.class));
            MMActivity mMActivity = this.f103190d;
            s0Var.A3(mMActivity);
            j1 j1Var3 = this.f103192f;
            if (j1Var3 instanceof i00) {
            }
            dc5.g gVar = (dc5.g) bv4.n0.c(dc5.g.class);
            List dataListJustForAdapter = baseFeedLoader.getDataListJustForAdapter();
            j1 j1Var4 = this.f103192f;
            kotlin.jvm.internal.o.d(j1Var4);
            y00.i0 i0VarDa = ((vf2.k) gVar).da(mMActivity, recyclerView, dataListJustForAdapter, j1Var4.j());
            this.C = i0VarDa;
            if (i0VarDa != null) {
                ((fg2.i0) i0VarDa).e(null);
            }
        }
        BaseFeedLoader.requestInit$default(baseFeedLoader, false, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0150  */
    @Override // com.tencent.mm.plugin.finder.feed.t0, gj2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDetach() {
        /*
            Method dump skipped, instructions count: 399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.c00.onDetach():void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void r() {
        y00.i0 i0Var = this.C;
        if (i0Var != null) {
            y00.i0.a(i0Var, null, 1, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void s() throws JSONException {
        j1 j1Var = this.f103192f;
        i00 i00Var = j1Var instanceof i00 ? (i00) j1Var : null;
        KeyEvent.Callback callback = i00Var != null ? i00Var.f101105y : null;
        tf2.k0 k0Var = callback instanceof tf2.k0 ? (tf2.k0) callback : null;
        if (k0Var != null) {
            FinderFollowTopicHeaderView finderFollowTopicHeaderView = (FinderFollowTopicHeaderView) k0Var;
            if (finderFollowTopicHeaderView.I == null) {
                Context context = finderFollowTopicHeaderView.getContext();
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                kotlinx.coroutines.l.d(((MMActivity) context).getLifecycleAsyncScope(), null, null, new tf2.o(null), 3, null);
            }
            vi2.p4 p4Var = finderFollowTopicHeaderView.f114509J;
            if (p4Var != null) {
                p4Var.onResume();
            }
        }
        y00.i0 i0Var = this.C;
        if (i0Var != null) {
            ((fg2.i0) i0Var).g();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void t() {
        boolean zJ = J(this.f100574q);
        BaseFeedLoader baseFeedLoader = this.f103191e;
        if (zJ) {
            kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader");
            int i16 = this.f100573p;
            int i17 = FinderTopicFeedLoader.B;
            ((FinderTopicFeedLoader) baseFeedLoader).e(i16, null, -1);
            return;
        }
        vb5 vb5Var = new vb5();
        vb5Var.set(0, new LinkedList());
        vb5Var.getList(0).add(this.f100574q);
        kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader");
        ((FinderTopicFeedLoader) baseFeedLoader).e(this.f100573p, vb5Var, 4);
    }

    public final String v() {
        q04 q04Var;
        List<E> listOfType = this.f103191e.getListOfType(BaseFinderFeed.class);
        if (!(!listOfType.isEmpty()) || (q04Var = (q04) ph5.n0.Y(((BaseFinderFeed) listOfType.get(0)).getFeedObject().getMediaList(), 0)) == null) {
            return "";
        }
        return q04Var.getString(1) + q04Var.getString(19);
    }

    public final vb5 x() {
        if (J(this.f100574q)) {
            return null;
        }
        vb5 vb5Var = new vb5();
        vb5Var.set(0, new LinkedList());
        vb5Var.getList(0).add(this.f100574q);
        return vb5Var;
    }
}

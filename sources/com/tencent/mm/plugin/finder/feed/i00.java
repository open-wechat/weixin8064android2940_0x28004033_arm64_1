package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.dd0;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a72;
import wq4.bb2;
import wq4.hm2;
import wq4.sr2;
import wq4.sw0;
import wq4.vb5;
import wq4.vr2;

/* loaded from: classes2.dex */
public class i00 extends j1 {
    public View A;
    public final oh5.g B;
    public View C;
    public final int D;
    public int E;
    public int F;
    public String G;
    public String H;
    public vr2 I;

    /* renamed from: J */
    public long f101101J;
    public int K;
    public Fragment L;
    public final sf2.t M;
    public View N;
    public boolean P;
    public int Q;
    public final jd0 R;

    /* renamed from: v */
    public final boolean f101102v;

    /* renamed from: w */
    public final lz f101103w;

    /* renamed from: x */
    public final String f101104x;

    /* renamed from: y */
    public View f101105y;

    /* renamed from: z */
    public rl f101106z;

    /* JADX WARN: Illegal instructions before constructor call */
    public i00(MMActivity context, int i16, int i17, boolean z16, boolean z17, lz lzVar, int i18, kotlin.jvm.internal.i iVar) {
        boolean z18 = (i18 & 8) != 0 ? false : z16;
        boolean z19 = (i18 & 16) != 0 ? false : z17;
        lz lzVar2 = (i18 & 32) != 0 ? null : lzVar;
        kotlin.jvm.internal.o.g(context, "context");
        super(context, i16, i17, z18, 0, false, 48, null);
        this.f101102v = z19;
        this.f101103w = lzVar2;
        this.f101104x = "Finder.FinderTopicFeedUIContract.TopicFeedViewCallback";
        this.B = oh5.h.a(new d00(context));
        this.D = -2;
        this.G = "";
        this.H = "";
        this.K = 1;
        this.M = new sf2.t(new vb5());
        this.P = true;
        this.R = new dd0(z19);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0359 A[PHI: r10
  0x0359: PHI (r10v13 int) = (r10v36 int), (r10v37 int) binds: [B:249:0x0357, B:245:0x0350] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0455 A[Catch: JSONException -> 0x04ee, TryCatch #2 {JSONException -> 0x04ee, blocks: (B:271:0x03bc, B:273:0x03cb, B:275:0x03d6, B:278:0x03e4, B:281:0x03f9, B:284:0x040c, B:286:0x0417, B:287:0x041d, B:289:0x0436, B:291:0x0440, B:294:0x0448, B:300:0x0455, B:330:0x04e2, B:301:0x0462, B:303:0x046c, B:306:0x0474, B:307:0x0481, B:309:0x048b, B:311:0x0494, B:313:0x04a4, B:314:0x04b0, B:316:0x04ba, B:318:0x04c0, B:320:0x04c4, B:328:0x04d4, B:331:0x04ea), top: B:348:0x03bc }] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0462 A[Catch: JSONException -> 0x04ee, TryCatch #2 {JSONException -> 0x04ee, blocks: (B:271:0x03bc, B:273:0x03cb, B:275:0x03d6, B:278:0x03e4, B:281:0x03f9, B:284:0x040c, B:286:0x0417, B:287:0x041d, B:289:0x0436, B:291:0x0440, B:294:0x0448, B:300:0x0455, B:330:0x04e2, B:301:0x0462, B:303:0x046c, B:306:0x0474, B:307:0x0481, B:309:0x048b, B:311:0x0494, B:313:0x04a4, B:314:0x04b0, B:316:0x04ba, B:318:0x04c0, B:320:0x04c4, B:328:0x04d4, B:331:0x04ea), top: B:348:0x03bc }] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x04d4 A[Catch: JSONException -> 0x04ee, TryCatch #2 {JSONException -> 0x04ee, blocks: (B:271:0x03bc, B:273:0x03cb, B:275:0x03d6, B:278:0x03e4, B:281:0x03f9, B:284:0x040c, B:286:0x0417, B:287:0x041d, B:289:0x0436, B:291:0x0440, B:294:0x0448, B:300:0x0455, B:330:0x04e2, B:301:0x0462, B:303:0x046c, B:306:0x0474, B:307:0x0481, B:309:0x048b, B:311:0x0494, B:313:0x04a4, B:314:0x04b0, B:316:0x04ba, B:318:0x04c0, B:320:0x04c4, B:328:0x04d4, B:331:0x04ea), top: B:348:0x03bc }] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x04e0  */
    @Override // com.tencent.mm.plugin.finder.feed.j1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D(androidx.recyclerview.widget.c2 r42, android.view.View r43, int r44) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.i00.D(androidx.recyclerview.widget.c2, android.view.View, int):void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void F() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void I(s65.q3 reason) throws JSONException {
        View f200111x;
        kotlin.jvm.internal.o.g(reason, "reason");
        if (this.E == 7) {
            Object obj = reason.f352592e;
            com.tencent.mm.plugin.finder.feed.model.g9 g9Var = obj instanceof com.tencent.mm.plugin.finder.feed.model.g9 ? (com.tencent.mm.plugin.finder.feed.model.g9) obj : null;
            if (!(g9Var != null ? g9Var.getHasMore() : true) && reason.f352595h != 0 && (f200111x = this.f101166n.getF200111x()) != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(f200111x, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "onTopicOnRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                f200111x.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(f200111x, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "onTopicOnRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById = f200111x.findViewById(R.id.ili);
                if (viewFindViewById != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "onTopicOnRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "onTopicOnRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById2 = f200111x.findViewById(R.id.ilg);
                if (viewFindViewById2 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "onTopicOnRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", "onTopicOnRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
        y00.i0 i0Var = ((c00) u()).C;
        if (i0Var != null) {
            ((fg2.i0) i0Var).g();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public boolean K(c75.s0 holder) {
        Object obj;
        kotlin.jvm.internal.o.g(holder, "holder");
        return holder.getItemViewType() == this.D || ((obj = holder.f20434h) != null && kotlin.jvm.internal.o.b(obj, -2));
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public boolean M() {
        return this.P;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public boolean P() {
        return this.E != 7;
    }

    public final synchronized void Q() {
        if (this.C == null) {
            this.C = com.tencent.mm.ui.ad.b(this.f101159d).inflate(R.layout.b27, (ViewGroup) null);
        }
        View view = this.C;
        Objects.toString(view != null ? view.getParent() : null);
        View view2 = this.C;
        if ((view2 != null ? view2.getParent() : null) != null) {
            return;
        }
        if (this.C != null) {
            WxRecyclerAdapter wxRecyclerAdapterJ = j();
            View view3 = this.C;
            kotlin.jvm.internal.o.d(view3);
            wxRecyclerAdapterJ.P(view3, this.D, true);
        }
    }

    public final void R(JSONObject jSONObject) throws JSONException {
        String stringExtra = this.f101159d.getIntent().getStringExtra("key_topic_title");
        if (stringExtra == null) {
            stringExtra = "";
        }
        jSONObject.put("topicid", ah0.v.t(this.f101101J));
        jSONObject.put("topictag", stringExtra);
        jSONObject.put("topictab", this.K);
    }

    public final View S() {
        View view = this.A;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("followTopicFloatHeader");
        throw null;
    }

    public final Intent T(FinderItem finderItem, int i16) {
        String string;
        sw0 sw0Var;
        String username;
        Intent intent = new Intent();
        intent.putExtra("key_topic_type", this.E);
        int i17 = this.E;
        MMActivity mMActivity = this.f101159d;
        if (i17 == 4) {
            sr2 sr2Var = ((c00) u()).f100577t;
            if (sr2Var != null) {
                if (((bb2) sr2Var.getCustom(1)) != null) {
                    bb2 bb2Var = (bb2) sr2Var.getCustom(1);
                    string = String.valueOf(bb2Var != null ? bb2Var.getString(2) : null);
                } else {
                    Object[] objArr = new Object[1];
                    FinderContact finderContact = (FinderContact) sr2Var.getCustom(0);
                    objArr[0] = finderContact != null ? finderContact.getNickname() : null;
                    string = mMActivity.getString(R.string.cxs, objArr);
                    kotlin.jvm.internal.o.d(string);
                }
                intent.putExtra("key_topic_title", string);
                intent.putExtra("KEY_FOLLOW_ID", sr2Var.getString(3));
            }
        } else if (i17 != 7) {
            intent.putExtra("key_topic_title", this.G);
        } else {
            vr2 vr2Var = this.I;
            if (vr2Var != null && (sw0Var = (sw0) vr2Var.getCustom(16)) != null) {
                intent.putExtra("key_activity_name", sw0Var.getString(2));
                FinderContact finderContact2 = (FinderContact) sw0Var.getCustom(1);
                if (finderContact2 == null || (username = finderContact2.getUsername()) == null) {
                    username = "";
                }
                intent.putExtra("key_creator_finder_name", username);
                intent.putExtra("key_activity_id", sw0Var.getLong(0));
                intent.putExtra("key_activity_inner_tab_type", this.K);
                intent.putExtra("key_activity_max_top_count", sw0Var.getInteger(8));
            }
        }
        intent.putExtra("KEY_TOPIC_ID", this.f101101J);
        intent.putExtra("KEY_INNER_TAB_TYPE", this.K);
        intent.putExtra("KEY_CLICK_FEED_ID", finderItem.getId());
        intent.putExtra("KEY_CLICK_FEED_POSITION", i16);
        intent.putExtra("key_ref_object_id", mMActivity.getIntent().getLongExtra("key_ref_object_id", 0L));
        BaseFeedLoader baseFeedLoader = u().f103191e;
        kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader");
        a72 a72Var = ((FinderTopicFeedLoader) baseFeedLoader).f101803m;
        intent.putExtra("KEY_FINDER_LOCATION", a72Var != null ? a72Var.toByteArray() : null);
        BaseFeedLoader baseFeedLoader2 = u().f103191e;
        kotlin.jvm.internal.o.e(baseFeedLoader2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader");
        hm2 hm2Var = ((FinderTopicFeedLoader) baseFeedLoader2).f101806p;
        if (hm2Var != null) {
            intent.putExtra("KEY_SECTION_INFO", hm2Var.toByteArray());
        }
        return intent;
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f101159d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public jd0 l() {
        return this.R;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void n(ArrayList data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (this.E == 5) {
            this.f101106z = new rl(this.f101159d, this.f101166n);
        }
        super.n(data);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public String o(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View p() {
        int i16 = this.E;
        return (i16 == 7 || i16 == 1) ? this.N : this.f101159d.findViewById(R.id.dg3);
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x01d6  */
    @Override // com.tencent.mm.plugin.finder.feed.j1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View r() {
        /*
            Method dump skipped, instructions count: 661
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.i00.r():android.view.View");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public androidx.recyclerview.widget.m2 s() {
        jd0 jd0VarL = l();
        kotlin.jvm.internal.o.e(jd0VarL, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.storage.FinderTopicStaggeredConfig");
        ((dd0) jd0VarL).f119536f = this.Q;
        return l().c();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public RecyclerView.LayoutManager t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return l().d(context);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public CharSequence w(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }
}

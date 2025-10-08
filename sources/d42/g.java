package d42;

import ah0.v;
import ap.l0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderNativeDramaUnlockEvent;
import com.tencent.mm.plugin.finder.drama.promotion.FinderNativeDramaPromotionContract$Presenter$unlockEvent$1;
import com.tencent.mm.plugin.finder.drama.promotion.FinderNativeDramaPromotionFeedLoader;
import com.tencent.mm.plugin.finder.feed.ji;
import com.tencent.mm.plugin.finder.feed.mi;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.r0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.FinderCountDownTextView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r1;
import d05.z;
import d42.f;
import d42.g;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.h0;
import ph5.n0;
import sf2.j5;
import wq4.al2;
import wq4.bj2;
import wq4.cj2;
import wq4.s04;
import wq4.zd2;
import zo.a0;
import zo.t0;

/* loaded from: classes2.dex */
public final class g extends ji {

    /* renamed from: t */
    public final long f208086t;

    /* renamed from: u */
    public final long f208087u;

    /* renamed from: v */
    public final int f208088v;

    /* renamed from: w */
    public s04 f208089w;

    /* renamed from: x */
    public final int f208090x;

    /* renamed from: y */
    public final FinderNativeDramaPromotionContract$Presenter$unlockEvent$1 f208091y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.tencent.mm.plugin.finder.drama.promotion.FinderNativeDramaPromotionContract$Presenter$unlockEvent$1] */
    public g(MMActivity context, long j16, long j17, int i16, s04 s04Var, int i17) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f208086t = j16;
        this.f208087u = j17;
        this.f208088v = i16;
        this.f208089w = s04Var;
        this.f208090x = i17;
        final MMActivity mMActivity = this.f101370d;
        this.f208091y = new IListener<FinderNativeDramaUnlockEvent>(mMActivity) { // from class: com.tencent.mm.plugin.finder.drama.promotion.FinderNativeDramaPromotionContract$Presenter$unlockEvent$1
            {
                this.__eventId = -1031392004;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                s04 s04Var2;
                LinkedList list;
                FinderNativeDramaUnlockEvent event = (FinderNativeDramaUnlockEvent) iEvent;
                o.g(event, "event");
                g gVar = this.f99509d;
                if (gVar.f208086t == event.f51654g.f213660b && (s04Var2 = gVar.f208089w) != null && (list = s04Var2.getList(0)) != null) {
                    h0.A(list, new f(event));
                }
                return false;
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void L() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            BaseFeedLoader.requestLoadMore$default(baseFeedLoader, false, 1, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x000d  */
    @Override // com.tencent.mm.plugin.finder.feed.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean R() {
        /*
            r3 = this;
            com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader r0 = r3.f101244s
            r1 = 0
            if (r0 == 0) goto Ld
            boolean r0 = r0.isEmpty()
            r2 = 1
            if (r0 != r2) goto Ld
            goto Le
        Ld:
            r2 = r1
        Le:
            if (r2 == 0) goto L11
            return r1
        L11:
            boolean r0 = r3.o0(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d42.g.R():boolean");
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
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(callback, "callback");
        super.n0(model, callback);
        if (this.f208089w == null) {
            MMActivity activity = this.f101370d;
            kotlin.jvm.internal.o.g(activity, "activity");
            v.S(new a0(((jz) z.f207384a.a(activity).a(jz.class)).J3(), this.f208086t, this.f208087u, 0, 0L, null).j(), new a(this)).m(activity);
        }
        alive();
    }

    public final boolean o0(boolean z16) {
        FinderItem feedObject;
        FinderObject feedObject2;
        zd2 object_extend;
        bj2 bj2Var;
        cj2 cj2Var;
        List dataList;
        LinkedList list;
        BaseFeedLoader baseFeedLoader = this.f101244s;
        kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.drama.promotion.FinderNativeDramaPromotionFeedLoader");
        FinderNativeDramaPromotionFeedLoader finderNativeDramaPromotionFeedLoader = (FinderNativeDramaPromotionFeedLoader) baseFeedLoader;
        s04 s04Var = this.f208089w;
        BaseFinderFeed baseFinderFeed = null;
        m2.j(this.f101243r, "exit: fromCloseBtn " + z16 + " lockEpisodeEmpty " + ((s04Var == null || (list = s04Var.getList(0)) == null || !list.isEmpty()) ? false : true), null);
        if (finderNativeDramaPromotionFeedLoader.f99512f) {
            return false;
        }
        r0 r0Var = this.f101373g;
        kotlin.jvm.internal.o.e(r0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.drama.promotion.FinderNativeDramaPromotionContract.ViewCallback");
        l lVar = (l) r0Var;
        s0 s0VarW = lVar.w();
        FinderVideoLayout finderVideoLayout = s0VarW != null ? (FinderVideoLayout) s0VarW.n(R.id.e_k) : null;
        if (finderVideoLayout != null && finderVideoLayout.K()) {
            m2.j("FinderNativeDramaPromotion", "exit confirm pause", null);
            finderVideoLayout.L(true, true);
        }
        StringBuilder sb6 = new StringBuilder("exitConfirm:remain countDown time ");
        s0 s0VarW2 = lVar.w();
        FinderCountDownTextView finderCountDownTextView = s0VarW2 != null ? (FinderCountDownTextView) s0VarW2.n(R.id.tq2) : null;
        long integer = 0;
        sb6.append(finderCountDownTextView != null ? finderCountDownTextView.getRemainTimeMs() : 0L);
        m2.j("FinderNativeDramaPromotion", sb6.toString(), null);
        s0 s0VarW3 = lVar.w();
        FinderCountDownTextView finderCountDownTextView2 = s0VarW3 != null ? (FinderCountDownTextView) s0VarW3.n(R.id.tq2) : null;
        long remainTimeMs = finderCountDownTextView2 != null ? finderCountDownTextView2.getRemainTimeMs() : 0L;
        if (remainTimeMs <= 0) {
            s0 s0VarW4 = lVar.w();
            j5 j5Var = s0VarW4 != null ? (j5) s0VarW4.f20435i : null;
            BaseFinderFeed baseFinderFeed2 = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
            if (baseFinderFeed2 == null) {
                BaseFeedLoader baseFeedLoader2 = lVar.f208099r.f101244s;
                com.tencent.mm.plugin.finder.feed.model.internal.r0 r0Var2 = (baseFeedLoader2 == null || (dataList = baseFeedLoader2.getDataList()) == null) ? null : (j5) n0.X(dataList);
                if (r0Var2 instanceof BaseFinderFeed) {
                    baseFinderFeed = (BaseFinderFeed) r0Var2;
                }
            } else {
                baseFinderFeed = baseFinderFeed2;
            }
            if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (feedObject2 = feedObject.getFeedObject()) != null && (object_extend = feedObject2.getObject_extend()) != null && (bj2Var = (bj2) object_extend.getCustom(53)) != null && (cj2Var = (cj2) bj2Var.getCustom(0)) != null) {
                integer = 1000 * cj2Var.getInteger(0);
            }
        } else {
            integer = remainTimeMs;
        }
        MMActivity mMActivity = lVar.f103030d;
        r1 r1Var = new r1(mMActivity);
        Object[] objArr = new Object[1];
        int i16 = (int) (integer / 1000);
        if (i16 < 1) {
            i16 = 1;
        }
        objArr[0] = Integer.valueOf(i16);
        r1Var.t(mMActivity.getString(R.string.npe, objArr));
        r1Var.j(mMActivity.getString(R.string.gqq));
        r1Var.n(mMActivity.getString(R.string.npm));
        r1Var.b(new j(lVar, finderVideoLayout));
        r1Var.o();
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0, gj2.a
    public void onDetach() {
        super.onDetach();
        dead();
    }

    public final void r0(bj2 adGating, long j16) {
        kotlin.jvm.internal.o.g(adGating, "adGating");
        BaseFeedLoader baseFeedLoader = this.f101244s;
        kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.drama.promotion.FinderNativeDramaPromotionFeedLoader");
        FinderNativeDramaPromotionFeedLoader finderNativeDramaPromotionFeedLoader = (FinderNativeDramaPromotionFeedLoader) baseFeedLoader;
        MMActivity activity = this.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        al2 al2VarJ3 = ((jz) z.f207384a.a(activity).a(jz.class)).J3();
        long j17 = finderNativeDramaPromotionFeedLoader.f99511e;
        cj2 cj2Var = (cj2) adGating.getCustom(0);
        if (cj2Var != null) {
            cj2Var.getInteger(2);
        }
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        long j18 = this.f208086t;
        cj2 cj2Var2 = (cj2) adGating.getCustom(0);
        int integer = cj2Var2 != null ? cj2Var2.getInteger(0) : 0;
        d dVar = new d(j17, finderNativeDramaPromotionFeedLoader, this);
        e eVar = new e(this, adGating, j16);
        ma5.g gVarJ = new t0(al2VarJ3, 0, j18, j17, integer, j16).j();
        gVarJ.m(activity);
        v.S(gVarJ, new l0(dVar, eVar));
    }
}

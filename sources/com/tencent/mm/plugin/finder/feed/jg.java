package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class jg implements wa2.p0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f101225a;

    /* renamed from: b, reason: collision with root package name */
    public final j10 f101226b;

    /* renamed from: c, reason: collision with root package name */
    public final wa2.k0 f101227c;

    /* renamed from: d, reason: collision with root package name */
    public final int f101228d;

    /* renamed from: e, reason: collision with root package name */
    public final String f101229e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f101230f;

    /* renamed from: g, reason: collision with root package name */
    public final gg f101231g;

    /* renamed from: h, reason: collision with root package name */
    public final ig f101232h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f101233i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f101234j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f101235k;

    /* renamed from: l, reason: collision with root package name */
    public final oh5.g f101236l;

    /* renamed from: m, reason: collision with root package name */
    public int f101237m;

    /* renamed from: n, reason: collision with root package name */
    public int f101238n;

    /* renamed from: o, reason: collision with root package name */
    public int f101239o;

    /* renamed from: p, reason: collision with root package name */
    public LiveVoiceRoomLayoutView f101240p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f101241q;

    public jg(Context context, j10 coverAbility, wa2.k0 buContextAbility, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(coverAbility, "coverAbility");
        kotlin.jvm.internal.o.g(buContextAbility, "buContextAbility");
        this.f101225a = context;
        this.f101226b = coverAbility;
        this.f101227c = buContextAbility;
        this.f101228d = i16;
        this.f101229e = "Finder.FeedVoiceRoomAdapter";
        this.f101230f = new LinkedList();
        this.f101231g = new gg(this);
        this.f101232h = new ig(this);
        this.f101233i = oh5.h.a(new hg(this));
        this.f101234j = oh5.h.a(new fg(this));
        this.f101235k = oh5.h.a(new eg(this));
        this.f101236l = oh5.h.a(new dg(this));
        new Point(0, 0);
        this.f101241q = oh5.h.a(cg.f100609d);
    }

    @Override // wa2.p0
    public void a(Point curWindowSize, int i16) {
        kotlin.jvm.internal.o.g(curWindowSize, "curWindowSize");
        float f16 = curWindowSize.x / ((Point) ((oh5.n) this.f101241q).getValue()).x;
        float fM = qa2.r.f334077a.m(f16, curWindowSize, i16);
        com.tencent.mm.sdk.platformtools.m2.j(this.f101229e, "updateWindowSize curWindowSize: " + curWindowSize + " scale = " + f16 + " translateY: " + fM, null);
        LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = this.f101240p;
        if (liveVoiceRoomLayoutView != null) {
            liveVoiceRoomLayoutView.setTranslationY(-fM);
        }
        LiveVoiceRoomLayoutView liveVoiceRoomLayoutView2 = this.f101240p;
        if (liveVoiceRoomLayoutView2 != null) {
            liveVoiceRoomLayoutView2.setScaleX(f16);
        }
        LiveVoiceRoomLayoutView liveVoiceRoomLayoutView3 = this.f101240p;
        if (liveVoiceRoomLayoutView3 == null) {
            return;
        }
        liveVoiceRoomLayoutView3.setScaleY(f16);
    }

    @Override // wa2.p0
    public void b(LiveVoiceRoomLayoutView liveVoiceRoomLayoutView) {
        ViewGroup.LayoutParams layoutParams;
        this.f101240p = liveVoiceRoomLayoutView;
        if (liveVoiceRoomLayoutView != null) {
            ((q92.l) ((oh5.n) this.f101236l).getValue()).m(liveVoiceRoomLayoutView);
        }
        if (liveVoiceRoomLayoutView == null || (layoutParams = liveVoiceRoomLayoutView.getLayoutParams()) == null) {
            return;
        }
        oh5.g gVar = this.f101241q;
        layoutParams.width = ((Point) ((oh5.n) gVar).getValue()).x;
        layoutParams.height = ((Point) ((oh5.n) gVar).getValue()).y;
    }

    @Override // wa2.p0
    public void c(tb2.e buContext, int i16, int i17, int i18, int i19, Point curWindowSize, LinkedList dataList) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(curWindowSize, "curWindowSize");
        kotlin.jvm.internal.o.g(dataList, "dataList");
        a(curWindowSize, i19);
        this.f101237m = i16;
        this.f101238n = i17;
        this.f101239o = i18;
        LinkedList linkedList = this.f101230f;
        linkedList.clear();
        linkedList.addAll(dataList);
        e().h(linkedList, new Rect());
    }

    @Override // wa2.p0
    public p82.e d() {
        return (q92.l) ((oh5.n) this.f101236l).getValue();
    }

    public final r92.e e() {
        r92.e eVar;
        int i16 = this.f101237m;
        boolean z16 = false;
        if ((i16 == 0 && this.f101239o == 1) || (i16 == 2 && this.f101238n == 1)) {
            eVar = (r92.e) ((oh5.n) this.f101233i).getValue();
        } else {
            int i17 = this.f101237m;
            int i18 = this.f101238n;
            if (i17 == 2 && i18 == 8) {
                z16 = true;
            }
            eVar = z16 ? (r92.e) ((oh5.n) this.f101235k).getValue() : (r92.e) ((oh5.n) this.f101234j).getValue();
        }
        LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = this.f101240p;
        if (liveVoiceRoomLayoutView != null) {
            liveVoiceRoomLayoutView.setAdapter(eVar);
        }
        return eVar;
    }

    @Override // wa2.p0
    public void onAttach() {
        ((q92.l) ((oh5.n) this.f101236l).getValue()).l();
    }

    @Override // wa2.p0
    public void reset() {
        LinkedList linkedList = this.f101230f;
        if (linkedList.size() > 0) {
            linkedList.clear();
            e().h(linkedList, new Rect());
        }
        ((q92.l) ((oh5.n) this.f101236l).getValue()).n();
    }
}

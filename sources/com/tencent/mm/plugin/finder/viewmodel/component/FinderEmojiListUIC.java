package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UgcEmojiChangedEvent;
import com.tencent.mm.autogen.mmdata.rpt.EmotionPageStruct;
import com.tencent.mm.plugin.finder.feed.model.FinderEmojiListLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.feed.ui.FinderEmojiSelectUI;
import com.tencent.mm.plugin.finder.profile.uic.FinderProfileAllLayoutUIC;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.refresh.FinderProfileLoaderMoreFooter;
import com.tencent.mm.repairer.config.emoji.RepairerConfigEmoticonFinderProfileIsAuthor;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.al2;
import wq4.eo2;
import wq4.ir0;
import wq4.jr0;

/* loaded from: classes9.dex */
public final class FinderEmojiListUIC extends com.tencent.mm.plugin.finder.profile.uic.a6 {
    public GridLayoutManager A;
    public final com.tencent.wechat.aff.emoticon.i B;

    /* renamed from: e */
    public FrameLayout f125503e;

    /* renamed from: f */
    public String f125504f;

    /* renamed from: g */
    public int f125505g;

    /* renamed from: h */
    public int f125506h;

    /* renamed from: i */
    public final oh5.g f125507i;

    /* renamed from: m */
    public final oh5.g f125508m;

    /* renamed from: n */
    public final oh5.g f125509n;

    /* renamed from: o */
    public final oh5.g f125510o;

    /* renamed from: p */
    public WxRecyclerAdapter f125511p;

    /* renamed from: q */
    public final al2 f125512q;

    /* renamed from: r */
    public final oh5.g f125513r;

    /* renamed from: s */
    public final oh5.g f125514s;

    /* renamed from: t */
    public di5.q f125515t;

    /* renamed from: u */
    public final IListener f125516u;

    /* renamed from: v */
    public boolean f125517v;

    /* renamed from: w */
    public boolean f125518w;

    /* renamed from: x */
    public boolean f125519x;

    /* renamed from: y */
    public boolean f125520y;

    /* renamed from: z */
    public boolean f125521z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderEmojiListUIC(AppCompatActivity activity) {
        al2 al2VarJ3;
        Fragment parentFragment;
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125504f = "";
        this.f125507i = oh5.h.a(new pb(this));
        this.f125508m = oh5.h.a(new ob(this));
        this.f125509n = oh5.h.a(new rb(this));
        this.f125510o = oh5.h.a(new bb(this));
        Fragment fragment = getFragment();
        if (fragment == null || (parentFragment = fragment.getParentFragment()) == null) {
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            al2VarJ3 = ((jz) d05.z.f207384a.a(activity2).a(jz.class)).J3();
        } else {
            al2VarJ3 = ((jz) d05.z.f207384a.b(parentFragment).a(jz.class)).J3();
        }
        this.f125512q = al2VarJ3;
        this.f125513r = oh5.h.a(new cb(this));
        this.f125514s = oh5.h.a(new mb(this));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f125516u = new IListener<UgcEmojiChangedEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderEmojiListUIC$eventListener$1
            {
                this.__eventId = -664387125;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                UgcEmojiChangedEvent event = (UgcEmojiChangedEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                event.f52247g.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("FinderEmojiListUIC", "UgcEmojiChangedEvent: null", null);
                this.f125522d.D3().requestRefresh();
                return false;
            }
        };
        this.B = new com.tencent.wechat.aff.emoticon.i();
    }

    public static final boolean B3(FinderEmojiListUIC finderEmojiListUIC) {
        return kotlin.jvm.internal.o.b(finderEmojiListUIC.getUsername(), np2.c.e(finderEmojiListUIC.getContext())) || v55.c1.f378898a.g(new RepairerConfigEmoticonFinderProfileIsAuthor()) == 1;
    }

    public final int C3() {
        jr0 jr0Var;
        LinkedList list;
        Object next;
        eo2 eo2Var;
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        int i16 = ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.Z6).getValue()).p()).intValue() == 1 ? -1272779573 : 0;
        b32.s1 s1VarB = b32.h.f11556a.b(getUsername());
        if (s1VarB == null || (jr0Var = s1VarB.field_bindInfoList) == null || (list = jr0Var.getList(0)) == null) {
            return i16;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ir0) next).getInteger(0) == 5) {
                break;
            }
        }
        ir0 ir0Var = (ir0) next;
        return (ir0Var == null || (eo2Var = (eo2) ir0Var.getCustom(5)) == null) ? i16 : eo2Var.getInteger(0);
    }

    public final FinderEmojiListLoader D3() {
        return (FinderEmojiListLoader) this.f125513r.getValue();
    }

    public final Map E3() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        qq1.c cVar = qq1.c.MainUI;
        map2.put("page_id", 50090);
        map2.put("page_name", "FinderProfileEmoticonTab");
        map.put("cur_page", map2);
        map.put("designer_uin", Integer.valueOf(C3()));
        map.put("emoticon_enter_scene", Integer.valueOf(this.f125506h));
        map.put("enter_isred", Integer.valueOf(this.f125505g));
        map.put("emoticon_sessionid", this.f125504f);
        return map;
    }

    public final y32.l F3() {
        return (y32.l) this.f125509n.getValue();
    }

    public final void G3() {
        if (!this.f125517v) {
            com.tencent.mm.feature.emoji.api.s5 s5Var = (com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class);
            Object obj = ((Map) ((oh5.n) this.f125514s).getValue()).get("emoticonEnterScene");
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 0;
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            String username = ((com.tencent.mm.plugin.finder.profile.uic.n2) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.profile.uic.n2.class)).getUsername();
            ((com.tencent.mm.feature.emoji.b0) s5Var).getClass();
            EmotionPageStruct emotionPageStruct = new EmotionPageStruct();
            emotionPageStruct.f53318d = 4;
            emotionPageStruct.f53320f = iIntValue;
            emotionPageStruct.f53321g = 57;
            emotionPageStruct.f53329o = emotionPageStruct.b("FinderUserName", username, true);
            emotionPageStruct.k();
            this.f125517v = true;
            I3();
            ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).Ba(C3());
        }
        this.f125519x = true;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("page_in", this, E3(), 10, false);
    }

    public final void I3() {
        if (this.f125521z && this.f125517v && !this.f125520y) {
            Object obj = ((Map) ((oh5.n) this.f125514s).getValue()).get("needJumpToSingleEmoji");
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            if (bool != null ? bool.booleanValue() : false) {
                kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
                f0Var.f292775d = -1;
                kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
                f0Var2.f292775d = -1;
                Iterator it = D3().getDataListJustForAdapter().iterator();
                int i16 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    if (((sf2.j5) next) instanceof sf2.n0) {
                        if (f0Var.f292775d == -1) {
                            f0Var.f292775d = i16;
                        }
                        f0Var2.f292775d = i16;
                    }
                    i16 = i17;
                }
                if (f0Var.f292775d >= 0) {
                    AppCompatActivity activity = getActivity();
                    kotlin.jvm.internal.o.g(activity, "activity");
                    AppBarLayout appBarLayoutK3 = ((com.tencent.mm.plugin.finder.profile.uic.i0) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.profile.uic.i0.class)).K3();
                    kotlin.jvm.internal.o.f(appBarLayoutK3, "<get-appBarLayout>(...)");
                    int height = appBarLayoutK3.getHeight() - appBarLayoutK3.getTotalScrollRange();
                    appBarLayoutK3.d(false, true, true);
                    rd5.u0 u0Var = rd5.t0.f344539d;
                    qb qbVar = new qb(this, f0Var, f0Var2, height);
                    rd5.t0 t0Var = (rd5.t0) u0Var;
                    t0Var.getClass();
                    t0Var.z(qbVar, 300L, false);
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.agg;
    }

    public final FinderRefreshLayout getRlLayout() {
        return (FinderRefreshLayout) this.f125507i.getValue();
    }

    public final String getUsername() {
        String stringExtra = getActivity().getIntent().getStringExtra("finder_username");
        return stringExtra == null ? "" : stringExtra;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        di5.q qVar = this.f125515t;
        if (qVar != null) {
            qVar.invoke(Integer.valueOf(i16), Integer.valueOf(i17), intent);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).getClass();
        com.tencent.mm.plugin.emoji.model.q.f92199c.c();
        oh5.g gVar = this.f125514s;
        Object obj = ((Map) ((oh5.n) gVar).getValue()).get("sdkRequestID");
        String strValueOf = obj instanceof String ? (String) obj : null;
        if (strValueOf == null) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        this.f125504f = strValueOf;
        Object obj2 = ((Map) ((oh5.n) gVar).getValue()).get("enterHasRedDot");
        Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
        this.f125505g = num != null ? num.intValue() : 0;
        Object obj3 = ((Map) ((oh5.n) gVar).getValue()).get("emoticonEnterScene");
        Integer num2 = obj3 instanceof Integer ? (Integer) obj3 : null;
        this.f125506h = num2 != null ? num2.intValue() : 0;
        getRlLayout().setOnSimpleAction(new fb(this));
        getRlLayout().z(true);
        View viewFindViewById = findViewById(R.id.dbv);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f125503e = (FrameLayout) viewFindViewById;
        FinderProfileLoaderMoreFooter finderProfileLoaderMoreFooter = new FinderProfileLoaderMoreFooter(getActivity(), null);
        finderProfileLoaderMoreFooter.j(R.layout.bsd);
        getRlLayout().D(finderProfileLoaderMoreFooter);
        this.f125511p = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderEmojiListUIC$initView$2
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == sf2.m0.class.getName().hashCode()) {
                    return new com.tencent.mm.plugin.finder.convert.e2();
                }
                if (type == sf2.n.class.getName().hashCode()) {
                    com.tencent.mm.feature.emoji.api.s5 s5Var = (com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class);
                    androidx.lifecycle.o lifecycle = this.this$0.getLifecycle();
                    boolean z16 = this.this$0.getActivity() instanceof FinderEmojiSelectUI;
                    FinderEmojiListUIC finderEmojiListUIC = this.this$0;
                    String str = finderEmojiListUIC.f125504f;
                    Integer numValueOf = Integer.valueOf(finderEmojiListUIC.f125505g);
                    Integer numValueOf2 = Integer.valueOf(this.this$0.f125506h);
                    FinderEmojiListUIC finderEmojiListUIC2 = this.this$0;
                    gb gbVar = new gb(finderEmojiListUIC2);
                    hb hbVar = new hb(finderEmojiListUIC2);
                    boolean zB3 = FinderEmojiListUIC.B3(finderEmojiListUIC2);
                    ((com.tencent.mm.feature.emoji.b0) s5Var).getClass();
                    return new com.tencent.mm.plugin.emoji.ui.j4(lifecycle, 57, z16, str, numValueOf.intValue(), numValueOf2.intValue(), gbVar, hbVar, zB3);
                }
                if (type == sf2.l0.class.getName().hashCode()) {
                    return new com.tencent.mm.plugin.finder.convert.y1(this.this$0.C3(), this.this$0.D3().f101536i);
                }
                if (type != sf2.n0.class.getName().hashCode()) {
                    if (type == kj2.e.class.hashCode()) {
                        return new com.tencent.mm.plugin.finder.convert.nr();
                    }
                    if (type == kj2.d.class.hashCode()) {
                        return new com.tencent.mm.plugin.finder.convert.mr(this.this$0.C3(), FinderEmojiListUIC.B3(this.this$0), this.this$0.getUsername(), this.this$0.f125504f);
                    }
                    j42.k.a("FinderEmojiListUIC", type);
                    return new com.tencent.mm.plugin.finder.convert.l2();
                }
                Activity context = this.this$0.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                String username = ((com.tencent.mm.plugin.finder.profile.uic.n2) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.profile.uic.n2.class)).getUsername();
                FinderEmojiListUIC finderEmojiListUIC3 = this.this$0;
                return new com.tencent.mm.plugin.finder.convert.g2(username, 57, finderEmojiListUIC3.f125504f, FinderEmojiListUIC.B3(finderEmojiListUIC3));
            }
        }, D3().getDataListJustForAdapter(), true);
        oh5.g gVar2 = this.f125508m;
        ((WxRecyclerView) ((oh5.n) gVar2).getValue()).setPadding(s65.x.a(getContext(), 20.0f), 0, 0, 0);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 3);
        gridLayoutManager.B = new ib(this);
        this.A = gridLayoutManager;
        WxRecyclerView wxRecyclerView = (WxRecyclerView) ((oh5.n) gVar2).getValue();
        wxRecyclerView.setLayoutManager(this.A);
        WxRecyclerAdapter wxRecyclerAdapter = this.f125511p;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("emojiAdapter");
            throw null;
        }
        wxRecyclerView.setAdapter(wxRecyclerAdapter);
        D3().f101534g = new jb(this);
        D3().f101535h = new kb(this);
        FrameLayout frameLayout = this.f125503e;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("stateLayout");
            throw null;
        }
        frameLayout.setBackgroundResource(R.drawable.abi);
        FrameLayout frameLayout2 = this.f125503e;
        if (frameLayout2 == null) {
            kotlin.jvm.internal.o.o("stateLayout");
            throw null;
        }
        frameLayout2.setVisibility(0);
        Dispatcher.register$default(D3(), (ab) ((oh5.n) this.f125510o).getValue(), false, 2, null);
        this.f125516u.alive();
        if (getActivity() instanceof FinderEmojiSelectUI) {
            d05.e.launch$default(this, null, null, new eb(this, null), 3, null);
            return;
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        D3().c(((FinderProfileAllLayoutUIC) d05.z.f207384a.a(activity).a(FinderProfileAllLayoutUIC.class)).f116495f, null);
        BaseFeedLoader.requestInit$default(D3(), false, 1, null);
        D3().requestRefresh();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f125516u.dead();
        D3().unregister((ab) ((oh5.n) this.f125510o).getValue());
        this.B.c();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        if (this.f125519x) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("page_out", this, E3(), 10, false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        boolean z16 = this.f125519x;
        if (!z16 && !this.f125518w) {
            this.f125518w = true;
        } else if (z16) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("page_in", this, E3(), 10, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderEmojiListUIC(Fragment fragment) {
        al2 al2VarJ3;
        Fragment parentFragment;
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f125504f = "";
        this.f125507i = oh5.h.a(new pb(this));
        this.f125508m = oh5.h.a(new ob(this));
        this.f125509n = oh5.h.a(new rb(this));
        this.f125510o = oh5.h.a(new bb(this));
        Fragment fragment2 = getFragment();
        if (fragment2 != null && (parentFragment = fragment2.getParentFragment()) != null) {
            al2VarJ3 = ((jz) d05.z.f207384a.b(parentFragment).a(jz.class)).J3();
        } else {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            al2VarJ3 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
        }
        this.f125512q = al2VarJ3;
        this.f125513r = oh5.h.a(new cb(this));
        this.f125514s = oh5.h.a(new mb(this));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f125516u = new IListener<UgcEmojiChangedEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderEmojiListUIC$eventListener$1
            {
                this.__eventId = -664387125;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                UgcEmojiChangedEvent event = (UgcEmojiChangedEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                event.f52247g.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("FinderEmojiListUIC", "UgcEmojiChangedEvent: null", null);
                this.f125522d.D3().requestRefresh();
                return false;
            }
        };
        this.B = new com.tencent.wechat.aff.emoticon.i();
    }
}

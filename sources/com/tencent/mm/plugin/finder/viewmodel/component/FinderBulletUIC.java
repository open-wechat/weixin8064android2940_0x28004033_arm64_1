package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderCnyPostDanmakuEvent;
import com.tencent.mm.autogen.events.OnFinderCnyPostDanmakuCallbackEvent;
import com.tencent.mm.plugin.finder.megavideo.ui.MegaVideoInputLayout;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderVideoGreenSeekBar;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class FinderBulletUIC extends UIComponent implements f11.a {
    public static final w5 B = new w5(null);
    public static final oh5.g C = oh5.h.a(v5.f128065d);
    public final FinderBulletUIC$danmukuEventListener$1 A;

    /* renamed from: d */
    public final oh5.g f125461d;

    /* renamed from: e */
    public di5.a f125462e;

    /* renamed from: f */
    public int f125463f;

    /* renamed from: g */
    public di5.l f125464g;

    /* renamed from: h */
    public final oh5.g f125465h;

    /* renamed from: i */
    public com.tencent.mm.plugin.finder.feed.j8 f125466i;

    /* renamed from: m */
    public final oh5.g f125467m;

    /* renamed from: n */
    public final oh5.g f125468n;

    /* renamed from: o */
    public final oh5.g f125469o;

    /* renamed from: p */
    public final oh5.g f125470p;

    /* renamed from: q */
    public final ArrayList f125471q;

    /* renamed from: r */
    public e32.c0 f125472r;

    /* renamed from: s */
    public boolean f125473s;

    /* renamed from: t */
    public long f125474t;

    /* renamed from: u */
    public c75.s0 f125475u;

    /* renamed from: v */
    public boolean f125476v;

    /* renamed from: w */
    public long f125477w;

    /* renamed from: x */
    public di5.a f125478x;

    /* renamed from: y */
    public final oh5.g f125479y;

    /* renamed from: z */
    public final p6 f125480z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC$danmukuEventListener$1] */
    public FinderBulletUIC(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125461d = oh5.h.a(new h7(this));
        this.f125465h = oh5.h.a(new j6(this));
        this.f125467m = oh5.h.a(new h6(activity));
        this.f125468n = oh5.h.a(new f6(this));
        this.f125469o = oh5.h.a(new g6(this));
        oh5.h.a(new e6(this));
        this.f125470p = oh5.h.a(new d6(this));
        this.f125471q = new ArrayList();
        this.f125479y = oh5.h.a(q6.f127482d);
        this.f125480z = new p6(this, activity);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.A = new IListener<FinderCnyPostDanmakuEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC$danmukuEventListener$1
            {
                this.__eventId = -2035143965;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                FinderCnyPostDanmakuEvent event = (FinderCnyPostDanmakuEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_POST_DANMUKU_INT;
                int iR = r2VarD.r(y2Var, 0);
                com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_FINDER_POST_DANMUKU_TIME_LONG;
                long jT = r2VarD2.t(y2Var2, 0L);
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                FinderBulletUIC finderBulletUIC = this.f125481d;
                dl.ta taVar = event.f51609g;
                if (jT == 0 || jCurrentTimeMillis - jT > 60) {
                    rg0.j1.u().d().x(y2Var2, Long.valueOf(jCurrentTimeMillis));
                    rg0.j1.u().d().x(y2Var, 1);
                } else {
                    if (iR > 10) {
                        int i16 = taVar.f214147a;
                        String str = taVar.f214148b;
                        w5 w5Var = FinderBulletUIC.B;
                        finderBulletUIC.R3(false, i16, str, false);
                        return true;
                    }
                    rg0.j1.u().d().x(y2Var, Integer.valueOf(iR + 1));
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "danmukuEventListener " + taVar.f214148b + ", " + taVar.f214149c, null);
                c75.s0 s0Var = finderBulletUIC.f125475u;
                if (s0Var == null) {
                    return false;
                }
                c75.c cVar = (c75.c) s0Var.f20435i;
                BaseFinderFeed baseFinderFeed = cVar instanceof BaseFinderFeed ? (BaseFinderFeed) cVar : null;
                if (baseFinderFeed == null) {
                    return false;
                }
                String content = taVar.f214148b;
                kotlin.jvm.internal.o.f(content, "content");
                FinderBulletUIC.F3(finderBulletUIC, content, s0Var, baseFinderFeed, taVar.f214147a, 0L, 16, null);
                return true;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:225:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0369  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void D3(com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC r35, c75.s0 r36, boolean r37, boolean r38, boolean r39, int r40, java.lang.Object r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1041
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC.D3(com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC, c75.s0, boolean, boolean, boolean, int, java.lang.Object):void");
    }

    public static void F3(FinderBulletUIC finderBulletUIC, String str, c75.s0 s0Var, BaseFinderFeed baseFinderFeed, int i16, long j16, int i17, Object obj) throws JSONException {
        FinderBulletUIC finderBulletUIC2;
        int i18 = (i17 & 8) != 0 ? 0 : i16;
        long j17 = (i17 & 16) != 0 ? 0L : j16;
        finderBulletUIC.getClass();
        if (!j42.i0.f(baseFinderFeed.getFeedObject().getFeedObject())) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String string = s0Var.f20431e.getString(R.string.gu4);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            j42.a1.x(context, string);
            com.tencent.mm.sdk.platformtools.m2.s("FinderBulletUIC", "doPostBullet: this feed is close bullet, feedId=".concat(ah0.v.t(baseFinderFeed.getItemId())), null);
            return;
        }
        if (kotlin.jvm.internal.o.b(finderBulletUIC.I3().findViewById(R.id.e_x).getTag(), Boolean.FALSE)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "doPostBullet: reopen bullet switch feedId=" + ah0.v.t(baseFinderFeed.getItemId()) + ", isSelf=" + finderBulletUIC.O3(), null);
            finderBulletUIC2 = finderBulletUIC;
            D3(finderBulletUIC2, s0Var, false, false, true, 4, null);
        } else {
            finderBulletUIC2 = finderBulletUIC;
        }
        finderBulletUIC2.f125473s = false;
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).ga(s0Var, baseFinderFeed.getItemId(), baseFinderFeed.getFeedObject());
        String strD = j42.s.d(finderBulletUIC.getActivity(), j42.i0.F(baseFinderFeed.getFeedObject().getFeedObject()));
        com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "doPostBullet: post feedId=" + ah0.v.t(baseFinderFeed.getItemId()) + ", isSelf=" + finderBulletUIC.O3(), null);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        az.f125793a.c(finderBulletUIC.getContext(), strD, 1, new i6(finderBulletUIC, str, i18, j17));
    }

    public static boolean L3(FinderBulletUIC finderBulletUIC, c75.s0 s0Var, boolean z16, int i16, Object obj) {
        sh shVarF3;
        xm2.n9 n9Var;
        sh shVarF32;
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        View viewI3 = finderBulletUIC.I3();
        if (viewI3 == null || viewI3.getVisibility() != 0) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "hideBulletInputLayout: feedId=" + ah0.v.t(finderBulletUIC.f125474t) + "} " + finderBulletUIC.f125477w, null);
        if (finderBulletUIC.f125473s) {
            AppCompatActivity activity = finderBulletUIC.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            di diVar = (di) d05.z.f207384a.a(activity).e(di.class);
            if (diVar != null && (shVarF3 = diVar.F3()) != null) {
                shVarF3.n(false, 0);
            }
        } else {
            if (s0Var == null || (n9Var = (FinderFullSeekBarLayout) s0Var.n(R.id.ghd)) == null) {
                n9Var = s0Var != null ? (FinderVideoGreenSeekBar) s0Var.n(R.id.frt) : null;
            }
            if (n9Var != null) {
                n9Var.v("exitBulletInput");
            }
            AppCompatActivity activity2 = finderBulletUIC.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            di diVar2 = (di) d05.z.f207384a.a(activity2).e(di.class);
            if (diVar2 != null && (shVarF32 = diVar2.F3()) != null) {
                shVarF32.n(true, 1);
            }
        }
        finderBulletUIC.f125473s = false;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewI3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "hideBulletInputLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewI3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewI3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "hideBulletInputLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        AppCompatActivity activity3 = finderBulletUIC.getActivity();
        kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity3).hideVKB();
        finderBulletUIC.U3(z16);
        finderBulletUIC.Q3(false);
        finderBulletUIC.W3(0);
        MegaVideoInputLayout megaVideoInputLayoutG3 = finderBulletUIC.G3();
        if (megaVideoInputLayoutG3 != null) {
            megaVideoInputLayoutG3.a();
        }
        finderBulletUIC.J3().f197543b = null;
        ViewParent parent = finderBulletUIC.G3().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(finderBulletUIC.I3());
        }
        di5.a aVar = finderBulletUIC.f125478x;
        if (aVar != null) {
            aVar.invoke();
        }
        finderBulletUIC.f125477w = 0L;
        finderBulletUIC.f125478x = null;
        finderBulletUIC.getActivity().getWindow().getDecorView().getViewTreeObserver().removeOnWindowFocusChangeListener(finderBulletUIC.f125480z);
        return true;
    }

    public final void B3(c75.s0 holder, com.tencent.mm.plugin.finder.feed.j8 contract, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(contract, "contract");
        this.f125466i = contract;
        Object obj = holder.f20435i;
        sf2.r1 r1Var = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
        if (r1Var == null) {
            return;
        }
        if (!((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.U().p()).booleanValue() || r1Var.L1()) {
            View viewN = holder.n(R.id.edq);
            if (viewN != null && z16) {
                int iH = com.tencent.mm.ui.nk.h(getActivity());
                ViewGroup.LayoutParams layoutParams = viewN.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iH + getActivity().getResources().getDimensionPixelOffset(R.dimen.do_res_0x7f07013b);
                viewN.requestLayout();
            }
            e32.b0 b0Var = e32.b0.f218143a;
            View itemView = holder.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            e32.c0 c0VarA = b0Var.a(itemView);
            if (c0VarA != null) {
                boolean z17 = false;
                if (r1Var.L1()) {
                    View view = c0VarA.getView();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "bindBullet", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/feed/FinderFeedContract;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "bindBullet", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/feed/FinderFeedContract;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    z17 = true;
                } else {
                    View view2 = c0VarA.getView();
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "bindBullet", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/feed/FinderFeedContract;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "bindBullet", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/feed/FinderFeedContract;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "bindBullet: feedId=" + ah0.v.t(r1Var.getItemId()) + "}, isShowBullet=" + z17, null);
                long longExtra = getIntent().getLongExtra("feed_object_id", 0L);
                long longExtra2 = getIntent().getLongExtra("KEY_BULLET_COMMENT_ID", 0L);
                long longExtra3 = getIntent().getLongExtra("KEY_REPLY_BULLET_COMMENT_ID", 0L);
                long longExtra4 = getIntent().getLongExtra("KEY_REPLY_BULLET_TIMESTAMP", 0L);
                LinkedList linkedList = new LinkedList();
                if (longExtra == r1Var.getItemId()) {
                    if (longExtra3 != 0) {
                        linkedList.add(Long.valueOf(longExtra3));
                    }
                    if (longExtra2 != 0) {
                        linkedList.add(Long.valueOf(longExtra2));
                    }
                }
                if (!linkedList.isEmpty()) {
                    c0VarA.setOnAfterPlaySeekListener(new x5(holder, longExtra4));
                }
                c0VarA.b(r1Var, linkedList);
                c0VarA.getView().post(new y5(holder, r1Var, c0VarA));
                e32.l0 bulletManager = c0VarA.getBulletManager();
                bulletManager.f218212n = new c6(holder, this, r1Var, c0VarA, bulletManager);
            }
        }
    }

    public final void C3(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, boolean z16, boolean z17) throws JSONException {
        xm2.o9 videoView;
        com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "bulletBtnClick: isLightMode=" + z16 + ", isLand=" + z17 + ", " + j42.w.e(baseFinderFeed, true) + ' ' + this.f125477w, null);
        if (!z17) {
            FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
            if ((finderVideoLayout == null || (videoView = finderVideoLayout.getVideoView()) == null || videoView.isPlaying()) ? false : true) {
                Object obj = s0Var.f20435i;
                sf2.r1 r1Var = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
                e32.y yVar = e32.y.f218296a;
                Activity context = getContext();
                Activity context2 = getContext();
                kotlin.jvm.internal.o.g(context2, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context2).a(jz.class)).J3();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("feedid", ah0.v.t(r1Var != null ? r1Var.getItemId() : 0L));
                yVar.a(context, al2VarJ3, "bullet_screen_button", true, jSONObject, (64 & 32) != 0 ? false : false, (64 & 64) != 0 ? -1 : 0);
            }
        }
        fk2.i0 i0Var = fk2.i0.f230361a;
        AppCompatActivity context3 = getActivity();
        kotlin.jvm.internal.o.g(context3, "context");
        jz jzVar = context3 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context3).a(jz.class) : null;
        fk2.i0.h(i0Var, jzVar != null ? jzVar.J3() : null, baseFinderFeed.getFeedObject(), 114, j42.j.a(ph5.b1.d(new oh5.l("feedActionType", 114))), 0, null, 48, null);
        KeyEvent.Callback callbackN = (FinderFullSeekBarLayout) s0Var.n(R.id.ghd);
        if (callbackN == null) {
            callbackN = s0Var.n(R.id.frt);
        }
        if (callbackN != null) {
            xm2.n9 n9Var = (xm2.n9) callbackN;
            this.f125473s = n9Var.getF122924q1();
            xm2.n9.j(n9Var, null, false, 3, null);
        }
        X3(s0Var, baseFinderFeed, z16, z17, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void E3() {
        /*
            r2 = this;
            o55.r r0 = e32.x.f218290b
            if (r0 == 0) goto Lc
            boolean r0 = r0.d()
            r1 = 1
            if (r0 != r1) goto Lc
            goto Ld
        Lc:
            r1 = 0
        Ld:
            if (r1 == 0) goto L16
            o55.r r0 = e32.x.f218290b
            if (r0 == 0) goto L16
            r0.a()
        L16:
            r0 = 0
            e32.x.f218290b = r0
            com.tencent.mm.modelbase.i r1 = e32.x.f218292d
            if (r1 == 0) goto L20
            r1.e()
        L20:
            e32.x.f218292d = r0
            qp2.f r1 = e32.x.f218293e
            if (r1 == 0) goto L29
            r1.b()
        L29:
            e32.x.f218293e = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC.E3():void");
    }

    public final MegaVideoInputLayout G3() {
        return (MegaVideoInputLayout) ((oh5.n) this.f125469o).getValue();
    }

    public final View I3() {
        return (View) ((oh5.n) this.f125467m).getValue();
    }

    public final com.tencent.mm.ui.tools.z3 J3() {
        return (com.tencent.mm.ui.tools.z3) ((oh5.n) this.f125465h).getValue();
    }

    public final ChatFooterPanel K3() {
        Object value = ((oh5.n) this.f125461d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ChatFooterPanel) value;
    }

    public final void M3(c75.s0 s0Var, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "hideOtherViews: feedId=" + ah0.v.t(this.f125474t) + "}\uff0c onlySeekBar=" + z16, null);
        ArrayList<View> arrayList = this.f125471q;
        if (!z16) {
            arrayList.add(s0Var.n(R.id.ee3));
        }
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.g1y);
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            arrayList.add(viewGroup);
        }
        FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) s0Var.n(R.id.ghd);
        if (finderFullSeekBarLayout != null) {
            View floatPlayIcon = finderFullSeekBarLayout.getFloatPlayIcon();
            if (floatPlayIcon != null && floatPlayIcon.getVisibility() == 0) {
                arrayList.add(floatPlayIcon);
            }
            View forwardIcon = finderFullSeekBarLayout.getForwardIcon();
            if (forwardIcon != null && forwardIcon.getVisibility() == 0) {
                arrayList.add(forwardIcon);
            }
            View rewindIcon = finderFullSeekBarLayout.getRewindIcon();
            if (rewindIcon != null && rewindIcon.getVisibility() == 0) {
                arrayList.add(rewindIcon);
            }
        }
        for (View view : arrayList) {
            if (view != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "hideOtherViews", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "hideOtherViews", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    public final boolean N3() {
        return I3().getParent() != null && I3().getVisibility() == 0;
    }

    public final boolean O3() {
        com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f125466i;
        if (j8Var != null) {
            return j8Var.b0();
        }
        return false;
    }

    public final void P3(BaseFinderFeed feed, wq4.sm bulletInfo) {
        int i16;
        int i17;
        int integer;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(bulletInfo, "bulletInfo");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        al2 al2VarJ3 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
        int i18 = bulletInfo.getInteger(9) == 1 ? 1 : 0;
        com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "likeBulletComment " + j42.w.e(feed, true) + " onLike: like_flag:" + bulletInfo.getInteger(9) + ", like_count:" + bulletInfo.getInteger(8), null);
        ld0 ld0Var = new ld0();
        ld0Var.field_feedId = feed.getItemId();
        ld0Var.D0().setCommentId(bulletInfo.getLong(0));
        ld0Var.D0().setLikeFlag(bulletInfo.getInteger(9));
        ld0Var.D0().setLikeCount(bulletInfo.getInteger(8));
        String string = bulletInfo.getString(2);
        if (string == null) {
            string = "";
        }
        ld0Var.D0().setContent(string);
        ld0Var.D0().setContent_type((int) bulletInfo.getLong(1));
        FinderItem finderItemB = com.tencent.mm.plugin.finder.storage.o30.b(FinderItem.Companion, feed.getFeedObject().getFeedObject(), 0, 2, null);
        int i19 = i18 ^ 1;
        m6 m6Var = new m6(bulletInfo, feed, ld0Var);
        if (xp2.d.f425846a.a("like")) {
            i16 = 0;
        } else {
            i16 = 0;
            jm2.m1.f281151h.d(finderItemB.getId(), finderItemB.getObjectNonceId(), ld0Var, i19 != 0 ? jm2.w1.f281229i : jm2.w1.f281230m, j42.i0.F(finderItemB.getFeedObject()), m6Var, al2VarJ3, j42.i0.C(finderItemB.getFeedObject()), null, 0, null);
        }
        bulletInfo.set(9, Integer.valueOf(i19));
        if (i18 != 0) {
            i17 = 8;
            integer = bulletInfo.getInteger(8) - 1;
            if (integer < 0) {
                integer = i16;
            }
        } else {
            i17 = 8;
            integer = bulletInfo.getInteger(8) + 1;
        }
        bulletInfo.set(i17, Integer.valueOf(integer));
    }

    public final void Q3(boolean z16) {
        if (this.f125463f != 2) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "onHideSmileyPanel: feedId=" + ah0.v.t(this.f125474t) + '}', null);
        WeImageView weImageView = (WeImageView) I3().findViewById(R.id.g4v);
        if (weImageView != null) {
            weImageView.setImageResource(this.f125476v ? R.raw.icons_outlined_sticker : R.raw.icons_filled_sticker);
            weImageView.setIconColor(getContext().getResources().getColor(this.f125476v ? R.color.f5 : R.color.an));
        }
        K3().animate().alpha(0.0f).setDuration(220L).setListener(new n6(this)).start();
        if (z16 && this.f125463f == 2) {
            int iC = com.tencent.mm.ui.nk.c(getActivity());
            boolean z17 = getActivity().getResources().getConfiguration().orientation == 1;
            ChatFooterPanel chatFooterPanelK3 = K3();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
            if (z17) {
                layoutParams.bottomMargin = iC;
            } else {
                layoutParams.setMarginEnd(iC);
            }
            chatFooterPanelK3.setLayoutParams(layoutParams);
            MegaVideoInputLayout megaVideoInputLayoutG3 = G3();
            if (megaVideoInputLayoutG3 != null) {
                megaVideoInputLayoutG3.a();
            }
        }
        if (I3().getVisibility() == 0) {
            W3(1);
        }
    }

    public final void R3(boolean z16, int i16, String str, boolean z17) {
        OnFinderCnyPostDanmakuCallbackEvent onFinderCnyPostDanmakuCallbackEvent = new OnFinderCnyPostDanmakuCallbackEvent();
        dl.pm pmVar = onFinderCnyPostDanmakuCallbackEvent.f51916g;
        pmVar.f213857a = i16;
        pmVar.f213858b = z16 ? 1 : 0;
        pmVar.f213859c = str;
        c75.s0 s0Var = this.f125475u;
        c75.c cVar = s0Var != null ? (c75.c) s0Var.f20435i : null;
        BaseFinderFeed baseFinderFeed = cVar instanceof BaseFinderFeed ? (BaseFinderFeed) cVar : null;
        if (baseFinderFeed != null) {
            pmVar.f213860d = baseFinderFeed.getItemId();
        }
        onFinderCnyPostDanmakuCallbackEvent.b(Looper.getMainLooper());
        com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "PostDanmakuCallbackEvent: " + pmVar.f213859c + ", isSuc: " + pmVar.f213858b + ", " + pmVar.f213860d, null);
        c75.s0 s0Var2 = this.f125475u;
        if (s0Var2 != null) {
            Context context = s0Var2.f20431e;
            if (z16) {
                tw4.u7.f(context, context.getString(R.string.m1z), o6.f127258a);
            } else {
                if (z17) {
                    return;
                }
                tw4.u7.n(context, context.getString(R.string.m1y));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void S3(c75.s0 r19, com.tencent.mm.plugin.finder.model.BaseFinderFeed r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC.S3(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed, boolean):void");
    }

    public final void T3(boolean z16, View view, boolean z17) {
        sh shVarF3;
        WeImageView weImageView;
        ImageView imageView = (ImageView) view.findViewById(R.id.e_x);
        WeImageView weImageView2 = (WeImageView) view.findViewById(R.id.g4v);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        yq yqVar = (yq) d05.z.f207384a.a(activity).e(yq.class);
        if (yqVar != null && (weImageView = (WeImageView) yqVar.f128411d.f().n(R.id.g4n)) != null) {
            weImageView.setImageResource(z16 ? R.raw.icons_outlined_channels_bullet_2 : R.raw.icons_outlined_bullet_close);
        }
        MMEditText mMEditText = (MMEditText) view.findViewById(R.id.g4o);
        boolean zO3 = O3();
        imageView.setVisibility(zO3 ? 8 : 0);
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        di diVar = (di) d05.z.f207384a.a(activity2).e(di.class);
        View bulletBtnLayout = (diVar == null || (shVarF3 = diVar.F3()) == null) ? null : shVarF3.getBulletBtnLayout();
        if (bulletBtnLayout != null) {
            bulletBtnLayout.setClickable(true);
        }
        int i16 = R.raw.bullet_screen_on_filled;
        int i17 = z16 ? R.raw.bullet_screen_on_filled : R.raw.bullet_screen_off_filled;
        if (this.f125476v) {
            if (z16) {
                i16 = R.raw.bullet_screen_off_filled;
            }
            imageView.setImageResource(i16);
        } else {
            imageView.setImageResource(i17);
        }
        if (z16 || zO3) {
            weImageView2.setEnabled(true);
            weImageView2.setAlpha(1.0f);
            mMEditText.setHint(R.string.cx_);
            mMEditText.setEnabled(true);
            if (z17) {
                mMEditText.requestFocus();
            }
        }
    }

    public final void U3(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "restoreHiddenViews: feedId=" + ah0.v.t(this.f125474t) + '}', null);
        ArrayList<View> arrayList = this.f125471q;
        for (View view : arrayList) {
            if (view != null && view.getVisibility() == 8) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "restoreHiddenViews", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "restoreHiddenViews", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (z16) {
                    view.animate().cancel();
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(Float.valueOf(0.0f));
                    Collections.reverse(arrayList3);
                    ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "restoreHiddenViews", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view.setAlpha(((Float) arrayList3.get(0)).floatValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "restoreHiddenViews", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view.animate().alpha(1.0f).setDuration(300L).setListener(new d7(view)).start();
                }
            }
        }
        arrayList.clear();
    }

    public final void V3(float f16) {
        e32.c0 c0Var = this.f125472r;
        View view = c0Var != null ? c0Var.getView() : null;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        View view2 = view;
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "setBulletAlpha", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "setBulletAlpha", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public final void W3(int i16) {
        di5.l lVar = this.f125464g;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i16));
        }
        this.f125463f = i16;
    }

    public final void X3(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, boolean z16, boolean z17, long j16) {
        e32.l0 bulletManager;
        sh shVarF3;
        M3(s0Var, false);
        zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        boolean z18 = ((object_extend != null ? object_extend.getLong(30) : 0L) & 4) > 0;
        if (z18) {
            View viewFindViewById = I3().findViewById(R.id.qke);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "showCommentInputContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "showCommentInputContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = I3().findViewById(R.id.g4p);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "showCommentInputContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "showCommentInputContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById3 = I3().findViewById(R.id.g4v);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(4);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "showCommentInputContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "showCommentInputContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById4 = I3().findViewById(R.id.qke);
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "showCommentInputContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "showCommentInputContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById5 = I3().findViewById(R.id.g4p);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "showCommentInputContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "showCommentInputContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById6 = I3().findViewById(R.id.g4v);
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "showCommentInputContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "showCommentInputContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        W3(1);
        this.f125476v = z16;
        ViewParent parent = I3().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(I3());
        }
        View decorView = getActivity().getWindow().getDecorView();
        kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) decorView).addView(I3());
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        di diVar = (di) d05.z.f207384a.a(activity).e(di.class);
        if (diVar != null && (shVarF3 = diVar.F3()) != null) {
            shVarF3.n(false, 4);
        }
        View viewI3 = I3();
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(0);
        Collections.reverse(arrayList7);
        ie0.a.d(viewI3, arrayList7.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "showCommentInputContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewI3.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(viewI3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "showCommentInputContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        I3().animate().cancel();
        View viewI32 = I3();
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList8);
        ie0.a.d(viewI32, arrayList8.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "showCommentInputContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZJ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewI32.setAlpha(((Float) arrayList8.get(0)).floatValue());
        ie0.a.f(viewI32, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC", "showCommentInputContainer", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;ZZJ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        if (!z18) {
            J3().f197543b = G3();
            J3().e();
            EditText editText = (EditText) I3().findViewById(R.id.g4o);
            if (editText != null) {
                editText.setFocusableInTouchMode(true);
                editText.post(new f7(editText, this));
            }
        }
        ((ImageView) I3().findViewById(R.id.e_x)).setVisibility(O3() ? 8 : 0);
        Resources resources = getContext().getResources();
        int dimensionPixelOffset = z17 ? resources.getDimensionPixelOffset(R.dimen.df) : resources.getDimensionPixelOffset(R.dimen.dv);
        MegaVideoInputLayout megaVideoInputLayoutG3 = G3();
        if (z18) {
            megaVideoInputLayoutG3.setPadding(dimensionPixelOffset, megaVideoInputLayoutG3.getPaddingTop(), dimensionPixelOffset, com.tencent.mm.ui.nk.c(com.tencent.mm.sdk.platformtools.a3.f181960a));
        } else {
            megaVideoInputLayoutG3.setPadding(dimensionPixelOffset, megaVideoInputLayoutG3.getPaddingTop(), dimensionPixelOffset, getContext().getResources().getDimensionPixelOffset(R.dimen.dv));
        }
        EditText editText2 = (EditText) I3().findViewById(R.id.g4o);
        int i16 = R.color.u4;
        if (z16) {
            G3().setBackgroundColor(getContext().getResources().getColor(R.color.BW_97));
            editText2.setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_9));
            editText2.setHintTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_3));
        } else {
            G3().setBackground(null);
            editText2.setTextColor(getContext().getResources().getColor(R.color.u6));
            editText2.setHintTextColor(getContext().getResources().getColor(R.color.u4));
        }
        TextView textView = (TextView) G3().findViewById(R.id.g4x);
        Resources resources2 = getContext().getResources();
        if (z16) {
            i16 = R.color.BW_0_Alpha_0_5;
        }
        textView.setTextColor(resources2.getColor(i16));
        WeImageView weImageView = (WeImageView) I3().findViewById(R.id.g4v);
        if (weImageView != null) {
            weImageView.setIconColor(getContext().getResources().getColor(z16 ? R.color.f5 : R.color.an));
            weImageView.setImageResource(z16 ? R.raw.icons_outlined_sticker : R.raw.icons_filled_sticker);
        }
        I3().findViewById(R.id.g4p).setBackgroundResource(z16 ? R.drawable.al2 : R.drawable.al1);
        e32.c0 c0Var = this.f125472r;
        if (c0Var != null && (bulletManager = c0Var.getBulletManager()) != null) {
            long currentPosMs = ((FinderVideoLayout) s0Var.n(R.id.e_k)).getCurrentPosMs();
            com.tencent.mm.sdk.platformtools.m2.j("FinderBulletManager", "recordClickBulletBtnTime: videoTimeMs=" + currentPosMs + ", currentTime=" + bulletManager.f218208g, null);
            long j17 = bulletManager.f218208g;
            if (currentPosMs <= j17) {
                currentPosMs = j17;
            }
            bulletManager.f218213o = currentPosMs;
        }
        LinearLayout linearLayout = (LinearLayout) ((oh5.n) this.f125468n).getValue();
        if (linearLayout != null && !kotlin.jvm.internal.o.b(K3().getParent(), linearLayout)) {
            if (K3().getParent() != null) {
                ViewParent parent2 = K3().getParent();
                kotlin.jvm.internal.o.e(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent2).removeView(K3());
            }
            linearLayout.addView(K3(), new LinearLayout.LayoutParams(-1, 0));
        }
        MegaVideoInputLayout megaVideoInputLayoutG32 = G3();
        if (megaVideoInputLayoutG32 != null) {
            megaVideoInputLayoutG32.setOnKeyboardChange(new g7(s0Var, this));
        }
    }

    public final void Y3() {
        EditText editText = (EditText) I3().findViewById(R.id.g4o);
        if (editText == null) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity).showVKB();
        } else {
            InputMethodManager inputMethodManagerB = com.tencent.mm.plugin.appbrand.widget.input.l5.b(editText);
            if (inputMethodManagerB.showSoftInput(editText, 1)) {
                return;
            }
            inputMethodManagerB.showSoftInput(editText, 2);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (!((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.U().p()).booleanValue()) {
            K3();
        }
        alive();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0011  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDestroy() {
        /*
            r3 = this;
            r0 = 0
            r3.f125472r = r0
            r3.f125475u = r0
            o55.r r1 = e32.x.f218290b
            if (r1 == 0) goto L11
            boolean r1 = r1.d()
            r2 = 1
            if (r1 != r2) goto L11
            goto L12
        L11:
            r2 = 0
        L12:
            if (r2 == 0) goto L1b
            o55.r r1 = e32.x.f218290b
            if (r1 == 0) goto L1b
            r1.a()
        L1b:
            e32.x.f218290b = r0
            com.tencent.mm.modelbase.i r1 = e32.x.f218292d
            if (r1 == 0) goto L24
            r1.e()
        L24:
            e32.x.f218292d = r0
            qp2.f r1 = e32.x.f218293e
            if (r1 == 0) goto L2d
            r1.b()
        L2d:
            e32.x.f218293e = r0
            com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC$danmukuEventListener$1 r0 = r3.A
            r0.dead()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC.onDestroy():void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        J3().d();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        J3().e();
    }
}

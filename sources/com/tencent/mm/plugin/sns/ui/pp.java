package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MusicCheckErrorEvent;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.autogen.events.SnsTranslateFinishEvent;
import com.tencent.mm.autogen.events.SnsTranslateStartEvent;
import com.tencent.mm.autogen.events.SnsUnTranslateEvent;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import wq4.r50;

/* loaded from: classes4.dex */
public class pp implements y4 {
    public final IListener A;
    public final IListener B;
    public final IListener C;
    public final HashMap D;
    public View E;
    public boolean F;
    public final View.OnClickListener G;
    public final View.OnClickListener H;
    public final com.tencent.mm.plugin.sns.ui.widget.b3 I;

    /* renamed from: J */
    public final View.OnClickListener f160242J;
    public final View.OnClickListener K;
    public final View.OnTouchListener L;
    public final ListView M;
    public final IListener N;
    public final IListener O;
    public final List P;

    /* renamed from: a */
    public final w4 f160243a;

    /* renamed from: b */
    public final l1 f160244b;

    /* renamed from: f */
    public final com.tencent.mm.plugin.sns.ui.listener.i f160248f;

    /* renamed from: g */
    public o55.r f160249g;

    /* renamed from: h */
    public View f160250h;

    /* renamed from: i */
    public final MMActivity f160251i;

    /* renamed from: j */
    public final rw f160252j;

    /* renamed from: k */
    public final sk f160253k;

    /* renamed from: l */
    public final int f160254l;

    /* renamed from: m */
    public final boolean f160255m;

    /* renamed from: o */
    public final TranslateAnimation f160257o;

    /* renamed from: p */
    public final TranslateAnimation f160258p;

    /* renamed from: v */
    public final q1 f160264v;

    /* renamed from: w */
    public final boolean f160265w;

    /* renamed from: x */
    public final boolean f160266x;

    /* renamed from: y */
    public final Set f160267y;

    /* renamed from: z */
    public q4 f160268z;

    /* renamed from: c */
    public final LinkedList f160245c = new LinkedList();

    /* renamed from: d */
    public final HashMap f160246d = new HashMap();

    /* renamed from: e */
    public boolean f160247e = false;

    /* renamed from: n */
    public final PBool f160256n = new PBool();

    /* renamed from: q */
    public int f160259q = -1;

    /* renamed from: r */
    public final HashMap f160260r = new HashMap();

    /* renamed from: s */
    public final HashMap f160261s = new HashMap();

    /* renamed from: t */
    public final HashMap f160262t = new HashMap();

    /* renamed from: u */
    public final HashMap f160263u = new HashMap();

    public pp(MMActivity mMActivity, ListView listView, com.tencent.mm.plugin.sns.ui.listener.i iVar, l1 l1Var, int i16, w4 w4Var) {
        this.f160254l = 0;
        this.f160255m = false;
        new com.tencent.mm.sdk.platformtools.q3();
        new HashMap();
        new HashMap();
        this.f160265w = false;
        this.f160266x = false;
        this.f160267y = new HashSet();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.A = new IListener<SnsTranslateStartEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$1
            {
                this.__eventId = 1200144606;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$1");
                SnsTranslateStartEvent snsTranslateStartEvent = (SnsTranslateStartEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$1");
                if (snsTranslateStartEvent instanceof SnsTranslateStartEvent) {
                    dl.cx cxVar = snsTranslateStartEvent.f52188g;
                    int i17 = cxVar.f212521a;
                    pp ppVar = this.f157673d;
                    if (i17 == 1) {
                        String str = cxVar.f212522b;
                        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        ppVar.getClass();
                        SnsMethodCalculate.markStartTimeMs("postDescTranslateStart", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        SnsInfo snsInfoG1 = com.tencent.mm.plugin.sns.model.l4.ic().g1(str);
                        if (snsInfoG1 != null) {
                            String localid = snsInfoG1.getLocalid();
                            HashMap map = ppVar.f160260r;
                            if (map.containsKey(localid) && ((Integer) map.get(localid)).equals(1)) {
                                map.put(localid, 2);
                            }
                            com.tencent.mm.plugin.sns.model.s6.a(str, 2);
                            ppVar.t();
                        }
                        SnsMethodCalculate.markEndTimeMs("postDescTranslateStart", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    } else if (i17 == 2) {
                        String str2 = cxVar.f212522b;
                        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        ppVar.getClass();
                        SnsMethodCalculate.markStartTimeMs("commentTranslateStart", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        com.tencent.mm.plugin.sns.model.s6.a(str2, 2);
                        ppVar.t();
                        SnsMethodCalculate.markEndTimeMs("commentTranslateStart", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$1");
                return false;
            }
        };
        this.B = new IListener<SnsTranslateFinishEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$2
            {
                this.__eventId = 2139223297;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$2");
                SnsTranslateFinishEvent snsTranslateFinishEvent = (SnsTranslateFinishEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$2");
                if (snsTranslateFinishEvent instanceof SnsTranslateFinishEvent) {
                    dl.ax axVar = snsTranslateFinishEvent.f52186g;
                    String str = axVar.f212349b;
                    int i17 = axVar.f212348a;
                    pp ppVar = this.f157676d;
                    if (i17 == 1) {
                        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        ppVar.getClass();
                        SnsMethodCalculate.markStartTimeMs("postDescTranslateFinish", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        com.tencent.mm.plugin.sns.model.s6.a(str, 2);
                        ppVar.t();
                        SnsMethodCalculate.markEndTimeMs("postDescTranslateFinish", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    } else if (i17 == 2) {
                        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        ppVar.getClass();
                        SnsMethodCalculate.markStartTimeMs("commentTranslateFinish", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        com.tencent.mm.plugin.sns.model.s6.a(str, 2);
                        ppVar.t();
                        SnsMethodCalculate.markEndTimeMs("commentTranslateFinish", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$2");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$2");
                return false;
            }
        };
        this.C = new IListener<SnsUnTranslateEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$3
            {
                this.__eventId = -868441523;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$3");
                SnsUnTranslateEvent snsUnTranslateEvent = (SnsUnTranslateEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$3");
                if (snsUnTranslateEvent instanceof SnsUnTranslateEvent) {
                    dl.dx dxVar = snsUnTranslateEvent.f52189g;
                    String str = dxVar.f212661b;
                    int i17 = dxVar.f212660a;
                    pp ppVar = this.f157677d;
                    if (i17 == 1) {
                        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        ppVar.getClass();
                        SnsMethodCalculate.markStartTimeMs("unTranslatePostDesc", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        com.tencent.mm.plugin.sns.model.s6.k(str, 2);
                        ppVar.t();
                        SnsMethodCalculate.markEndTimeMs("unTranslatePostDesc", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    } else if (i17 == 2) {
                        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        ppVar.getClass();
                        SnsMethodCalculate.markStartTimeMs("unTranslateComment", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        com.tencent.mm.plugin.sns.model.s6.k(str, 2);
                        ppVar.t();
                        SnsMethodCalculate.markEndTimeMs("unTranslateComment", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$3");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$3");
                return false;
            }
        };
        HashMap map = new HashMap();
        this.D = map;
        map.put(6, com.tencent.mm.plugin.sns.ui.item.t0.class);
        map.put(2, com.tencent.mm.plugin.sns.ui.item.n0.class);
        map.put(3, com.tencent.mm.plugin.sns.ui.item.n0.class);
        map.put(4, com.tencent.mm.plugin.sns.ui.item.n0.class);
        map.put(5, com.tencent.mm.plugin.sns.ui.item.n0.class);
        map.put(0, com.tencent.mm.plugin.sns.ui.item.n0.class);
        map.put(24, com.tencent.mm.plugin.sns.ui.item.v0.class);
        map.put(1, com.tencent.mm.plugin.sns.ui.item.n0.class);
        map.put(7, com.tencent.mm.plugin.sns.ui.item.n0.class);
        map.put(8, com.tencent.mm.plugin.sns.ui.item.n0.class);
        map.put(9, com.tencent.mm.plugin.sns.ui.item.n0.class);
        map.put(13, com.tencent.mm.plugin.sns.ui.item.m.class);
        map.put(27, com.tencent.mm.plugin.sns.ui.item.a0.class);
        map.put(28, com.tencent.mm.plugin.sns.ui.item.a0.class);
        map.put(29, com.tencent.mm.plugin.sns.ui.item.a0.class);
        map.put(30, com.tencent.mm.plugin.sns.ui.item.a0.class);
        map.put(31, com.tencent.mm.plugin.sns.ui.item.a0.class);
        map.put(32, com.tencent.mm.plugin.sns.ui.item.a0.class);
        map.put(39, com.tencent.mm.plugin.sns.ui.item.a0.class);
        map.put(47, com.tencent.mm.plugin.sns.ui.item.a0.class);
        map.put(41, com.tencent.mm.plugin.sns.ui.item.a0.class);
        map.put(35, com.tencent.mm.plugin.sns.ui.item.a0.class);
        map.put(15, com.tencent.mm.plugin.sns.ui.item.r0.class);
        map.put(10, com.tencent.mm.plugin.sns.ui.item.n0.class);
        map.put(12, com.tencent.mm.plugin.sns.ui.item.n0.class);
        map.put(16, com.tencent.mm.plugin.sns.ui.item.n0.class);
        map.put(17, com.tencent.mm.plugin.sns.ui.item.c0.class);
        map.put(18, com.tencent.mm.plugin.sns.ui.item.u.class);
        map.put(20, com.tencent.mm.plugin.sns.ui.item.p.class);
        map.put(33, com.tencent.mm.plugin.sns.ui.item.p.class);
        map.put(25, com.tencent.mm.plugin.sns.ui.item.p.class);
        map.put(21, com.tencent.mm.plugin.sns.ui.item.e0.class);
        map.put(19, ru3.i.class);
        map.put(22, com.tencent.mm.plugin.sns.ui.item.c1.class);
        map.put(23, ru3.b.class);
        map.put(26, su3.d.class);
        map.put(34, tu3.a.class);
        map.put(42, uu3.p0.class);
        map.put(44, wu3.n.class);
        map.put(40, com.tencent.mm.plugin.sns.ui.item.h0.class);
        this.F = false;
        this.G = new sp(this);
        this.H = new tp(this);
        this.I = new up(this);
        this.f160242J = new vp(this);
        this.K = new wp(this);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.L = new com.tencent.mm.sdk.platformtools.s8();
        new HashMap();
        this.N = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$13
            {
                this.__eventId = -1155728636;
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r6) {
                /*
                    r5 = this;
                    java.lang.String r0 = "callback"
                    java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$13"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    com.tencent.mm.autogen.events.MusicPlayerEvent r6 = (com.tencent.mm.autogen.events.MusicPlayerEvent) r6
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    boolean r2 = r6 instanceof com.tencent.mm.autogen.events.MusicPlayerEvent
                    if (r2 == 0) goto L48
                    dl.ik r6 = r6.f51857g
                    int r6 = r6.f213155a
                    com.tencent.mm.plugin.sns.ui.pp r2 = r5.f157674d
                    if (r6 == 0) goto L43
                    r3 = 1
                    if (r6 == r3) goto L43
                    r3 = 2
                    if (r6 == r3) goto L43
                    r3 = 3
                    if (r6 == r3) goto L43
                    r3 = 4
                    if (r6 == r3) goto L28
                    r3 = 7
                    if (r6 == r3) goto L43
                    goto L48
                L28:
                    com.tencent.mm.plugin.sns.ui.w4 r6 = r2.f160243a
                    r6.notifyDataSetChanged()
                    java.lang.String r6 = "access$1200"
                    java.lang.String r2 = "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r2)
                    java.lang.String r3 = "processPlayError"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r2)
                    x74.l r4 = x74.l.f421331a
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r2)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r2)
                    goto L48
                L43:
                    com.tencent.mm.plugin.sns.ui.w4 r6 = r2.f160243a
                    r6.notifyDataSetChanged()
                L48:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    r6 = 0
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$13.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.O = new IListener<MusicCheckErrorEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$14
            {
                this.__eventId = -1443570203;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$14");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$14");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineBaseAdapter", "musicCheckErrorListener check error", null);
                if (((MusicCheckErrorEvent) iEvent).f51856g.f213042a == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTimeLineBaseAdapter", "musicCheckErrorListener, must has error.", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$14");
                } else {
                    SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    this.f157675d.getClass();
                    SnsMethodCalculate.markStartTimeMs("processPlayError", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    x74.l lVar = x74.l.f421331a;
                    SnsMethodCalculate.markEndTimeMs("processPlayError", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$14");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$14");
                return false;
            }
        };
        this.P = new ArrayList();
        this.f160243a = w4Var;
        this.f160244b = l1Var;
        this.M = listView;
        com.tencent.mm.plugin.sns.model.l4.Na().getClass();
        SnsMethodCalculate.markStartTimeMs("idleStart", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        SnsMethodCalculate.markEndTimeMs("idleStart", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        this.f160251i = mMActivity;
        this.f160248f = iVar;
        LayoutInflater.from(mMActivity);
        new com.tencent.mm.ui.widget.dialog.i1((Context) mMActivity, 1, false);
        new ArrayList();
        new ArrayList();
        this.f160249g = new o55.r(mMActivity);
        this.f160253k = new sk(mMActivity);
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        this.f160257o = translateAnimation;
        translateAnimation.setStartOffset(100L);
        translateAnimation.setDuration(200L);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
        this.f160258p = translateAnimation2;
        translateAnimation2.setStartOffset(100L);
        translateAnimation2.setDuration(200L);
        com.tencent.mm.plugin.sns.model.s7 s7Var = l1Var.f159689d;
        this.f160264v = new q1(mMActivity, 0, s7Var);
        this.f160252j = new rw(mMActivity, new xp(this, w4Var), 0, s7Var);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        try {
            qy1.d dVarG = qy1.d.g();
            iw1.d0 d0Var = iw1.d0.clicfg_gallery_image_edit_icon_hide;
            this.f160254l = com.tencent.mm.sdk.platformtools.x8.D1(dVarG.j("clicfg_sns_like_collapse_lines", "0", false, true), 0);
            this.f160255m = com.tencent.mm.sdk.platformtools.x8.D1(qy1.d.g().j("clicfg_sns_like_collapse_enable", "0", false, true), 0) == 1;
        } catch (NumberFormatException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsTimeLineBaseAdapter", "parse like collapse config error: %s", e16.getMessage());
        }
        this.f160265w = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_SNS_WS_FOLD_DEBUG_INT_SYNC, 0) == 1;
        this.f160266x = true;
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("SnsTimelineMMKV");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineBaseAdapter", "SnsCrashProtect isNeedSkipCrashItem:%s", Boolean.TRUE);
        String string = r4VarH.getString("SnsTimelineMMKVLastShowItemId", "");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.y(150, 91);
            r4VarH.A("SnsTimelineMMKVLastShowItemId", "");
            String string2 = r4VarH.getString("SnsTimelineMMKVLastCrashItemId", "");
            if (com.tencent.mm.sdk.platformtools.x8.K0(string2) || !string2.equals(string)) {
                r4VarH.A("SnsTimelineMMKVLastCrashItemId", string);
                r4VarH.x("SnsTimelineMMKVLastCrashItemCount", 1);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTimeLineBaseAdapter", "SnsCrashProtect, last crash item id:%s, crash time:%s", string, 1);
            } else {
                int i17 = r4VarH.getInt("SnsTimelineMMKVLastCrashItemCount", 0) + 1;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTimeLineBaseAdapter", "SnsCrashProtect, last crash item id:%s, crash time:%s", string, Integer.valueOf(i17));
                if (i17 >= 10) {
                    g0Var.y(150, 92);
                    Set stringSet = r4VarH.getStringSet("SnsTimelineMMKVNeedSkipItem", new HashSet());
                    stringSet = stringSet.size() > 10 ? new HashSet() : stringSet;
                    stringSet.add(string2);
                    r4VarH.B("SnsTimelineMMKVNeedSkipItem", stringSet);
                    r4VarH.A("SnsTimelineMMKVLastCrashItemId", "");
                    r4VarH.x("SnsTimelineMMKVLastCrashItemCount", 0);
                } else {
                    r4VarH.x("SnsTimelineMMKVLastCrashItemCount", i17);
                }
            }
        }
        this.f160267y = r4VarH.getStringSet("SnsTimelineMMKVNeedSkipItem", new HashSet());
    }

    public static ArrayList f(String str) {
        SnsMethodCalculate.markStartTimeMs("getCommentTranslateInfoBySnsId", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        ArrayList arrayList = new ArrayList();
        HashMap map = com.tencent.mm.plugin.sns.model.s6.f154919a;
        SnsMethodCalculate.markStartTimeMs("getTranslateInfoCache", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        HashMap map2 = com.tencent.mm.plugin.sns.model.s6.f154919a;
        SnsMethodCalculate.markEndTimeMs("getTranslateInfoCache", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        if (map2.size() <= 0) {
            SnsMethodCalculate.markEndTimeMs("getCommentTranslateInfoBySnsId", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            return arrayList;
        }
        SnsMethodCalculate.markStartTimeMs("getTranslateInfoCache", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        SnsMethodCalculate.markEndTimeMs("getTranslateInfoCache", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
        for (String str2 : map2.keySet()) {
            if (str2.startsWith(str)) {
                SnsMethodCalculate.markStartTimeMs("getTranslateInfoCache", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
                HashMap map3 = com.tencent.mm.plugin.sns.model.s6.f154919a;
                SnsMethodCalculate.markEndTimeMs("getTranslateInfoCache", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
                com.tencent.mm.plugin.sns.model.r6 r6Var = (com.tencent.mm.plugin.sns.model.r6) map3.get(str2);
                SnsMethodCalculate.markStartTimeMs("isTranslateInfoContainsFlag", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
                z = (r6Var == null || (r6Var.f154891f & 2) == 0) ? false : true;
                SnsMethodCalculate.markEndTimeMs("isTranslateInfoContainsFlag", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
                if (z) {
                    arrayList.add(r6Var);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("getCommentTranslateInfoBySnsId", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        return arrayList;
    }

    public static String l(Context context, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getReditectUrl", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
        String strAa = ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).aa(str, "timeline");
        SnsMethodCalculate.markEndTimeMs("getReditectUrl", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        return strAa;
    }

    public static String o(String str) {
        SnsMethodCalculate.markStartTimeMs("getTruncUrl", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getTruncUrl", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            return str;
        }
        int iIndexOf = str.indexOf("://");
        if (iIndexOf != -1) {
            str = str.substring(iIndexOf + 3);
        }
        int iIndexOf2 = str.indexOf("/");
        if (iIndexOf2 != -1) {
            str = str.substring(0, iIndexOf2);
        }
        SnsMethodCalculate.markEndTimeMs("getTruncUrl", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        return str;
    }

    public static int p(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        int iQ = q(snsInfo, true);
        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        return iQ;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int q(SnsInfo snsInfo, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        TimeLineObject timeLine = snsInfo.getTimeLine();
        if (z16 && snsInfo.isWsFold()) {
            SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            return 22;
        }
        if (timeLine == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTimeLineBaseAdapter", "obj is null", null);
            SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            return 1;
        }
        Object[] objArr = new Object[1];
        String str = timeLine.Id;
        if (str == null) {
            str = "null";
        }
        objArr[0] = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineBaseAdapter", "getViewType Id:%s", objArr);
        r50 r50Var = timeLine.ContentObj;
        if (r50Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTimeLineBaseAdapter", "obj.ContentObj is null", null);
            SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            return 1;
        }
        LinkedList linkedList = r50Var.f408750h;
        int size = linkedList != null ? linkedList.size() : 0;
        if (snsInfo.isPhoto()) {
            if (z16 && timeLine.showFlag == 1) {
                SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                return 12;
            }
            if (snsInfo.isAd() && snsInfo.getAdXml() != null) {
                if (snsInfo.getAdXml().isCardAd()) {
                    if (snsInfo.isDynamicAD()) {
                        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        return 42;
                    }
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return 13;
                }
                if (snsInfo.isFullCardAd()) {
                    int iA = vz3.g.a(snsInfo);
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return iA;
                }
                if (snsInfo.isSphereCardAd()) {
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return 15;
                }
                if (snsInfo.isCombinedGridAD()) {
                    if (snsInfo.isDynamicAD()) {
                        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        return 42;
                    }
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return 34;
                }
                if (snsInfo.isLookbookCardAd()) {
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return 44;
                }
                if (snsInfo.isDynamicAD()) {
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return 42;
                }
            }
            if (size <= 1) {
                SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                return 2;
            }
            if (size <= 3) {
                SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                return 3;
            }
            if (size <= 6) {
                SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                return 4;
            }
            SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            return 5;
        }
        r50 r50Var2 = timeLine.ContentObj;
        int i16 = r50Var2.f408747e;
        if (i16 == 2) {
            SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            return 6;
        }
        if (i16 == 21) {
            SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            return 10;
        }
        if (i16 != 59) {
            if (i16 == 4) {
                wq4.d8 d8Var = timeLine.AppInfo;
                if (kotlin.jvm.internal.o.b("wx5aa333606550dfd5", d8Var != null ? d8Var.f397209d : "")) {
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return 24;
                }
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_new_music_type_flag, v55.y.RepairerConfig_Mv_CardDownLevel_Int, 0) == 1) {
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return 1;
                }
                SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                return 0;
            }
            if (i16 == 5) {
                if (snsInfo.isAd() && snsInfo.getAdXml() != null) {
                    if (snsInfo.getAdXml().isCardAd()) {
                        if (snsInfo.isDynamicAD()) {
                            SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                            return 42;
                        }
                        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        return 13;
                    }
                    if (snsInfo.isFullCardAd()) {
                        int iA2 = vz3.g.a(snsInfo);
                        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        return iA2;
                    }
                    if (snsInfo.isSphereCardAd()) {
                        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        return 15;
                    }
                    if (snsInfo.isCombinedGridAD()) {
                        if (snsInfo.isDynamicAD()) {
                            SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                            return 42;
                        }
                        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        return 34;
                    }
                    if (snsInfo.isLookbookCardAd()) {
                        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        return 44;
                    }
                    if (snsInfo.isDynamicAD()) {
                        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        return 42;
                    }
                }
                SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                return 1;
            }
            if (i16 == 7) {
                SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                return 2;
            }
            if (i16 == 8) {
                SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                return 3;
            }
            if (i16 == 14) {
                SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                return 7;
            }
            if (i16 == 15) {
                if (z16 && timeLine.sightFolded == 1) {
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return 12;
                }
                if (!snsInfo.isAd() || snsInfo.getAdXml() == null) {
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return 9;
                }
                if (snsInfo.getAdXml().isCardAd()) {
                    if (snsInfo.isDynamicAD()) {
                        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        return 42;
                    }
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return 13;
                }
                if (snsInfo.isFullCardAd()) {
                    int iA3 = vz3.g.a(snsInfo);
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return iA3;
                }
                if (snsInfo.isSphereCardAd()) {
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return 15;
                }
                if (snsInfo.isFinderTopicCardAd()) {
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return 23;
                }
                if (snsInfo.isSlideFullCardAd()) {
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return 26;
                }
                if (snsInfo.isCombinedGridAD()) {
                    if (snsInfo.isDynamicAD()) {
                        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        return 42;
                    }
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return 34;
                }
                if (snsInfo.isLookbookCardAd()) {
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return 44;
                }
                if (snsInfo.isDynamicAD()) {
                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                    return 42;
                }
                SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                return 19;
            }
            if (i16 != 28) {
                if (i16 != 29) {
                    if (i16 == 33) {
                        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        return 17;
                    }
                    if (i16 == 34) {
                        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                        return 20;
                    }
                    if (i16 != 55 && i16 != 56) {
                        switch (i16) {
                            case 36:
                                SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                                return 21;
                            case 37:
                            case 38:
                                break;
                            case 39:
                                int i17 = r50Var2.f408760u;
                                if (i17 == 3 || i17 == 100000000) {
                                    SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                                    return 16;
                                }
                                SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                                return 1;
                            default:
                                switch (i16) {
                                    case 42:
                                        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                                        return 24;
                                    case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                                        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                                        return 25;
                                    case 44:
                                    case 46:
                                        break;
                                    case 45:
                                        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                                        return 33;
                                    case 47:
                                        if (z04.f.d(com.tencent.mm.sdk.platformtools.a3.f181960a, timeLine)) {
                                            SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                                            return 24;
                                        }
                                        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                                        return 1;
                                    case 48:
                                        if (z04.f.d(com.tencent.mm.sdk.platformtools.a3.f181960a, timeLine)) {
                                            SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                                            return 40;
                                        }
                                        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                                        return 1;
                                    default:
                                        switch (i16) {
                                            case 50:
                                                break;
                                            case 51:
                                            case 52:
                                            case 53:
                                                break;
                                            default:
                                                SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                                                return 1;
                                        }
                                }
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                return 16;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        return 18;
    }

    public static boolean r(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("isDisplaySummary", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        if (timeLineObject.ContentObj.f408747e == 9) {
            SnsMethodCalculate.markEndTimeMs("isDisplaySummary", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            return true;
        }
        boolean z16 = (com.tencent.mm.plugin.sns.model.d6.k() & 1) <= 0;
        SnsMethodCalculate.markEndTimeMs("isDisplaySummary", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        return z16;
    }

    public boolean a() {
        SnsMethodCalculate.markStartTimeMs("clean", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        LinkedList linkedList = this.f160245c;
        if (linkedList != null) {
            linkedList.clear();
        }
        HashMap map = this.D;
        if (map != null) {
            map.clear();
        }
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).fa();
        xg0.c.f423322b.a();
        if (this.f160256n.value) {
            ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_like_collapse_enable, 0);
        }
        SnsMethodCalculate.markEndTimeMs("clean", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        return true;
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("closePlayer", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        if (com.tencent.mm.plugin.sns.model.l4.Fd()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTimeLineBaseAdapter", "is invalid to getSnsInfoStorage", null);
            SnsMethodCalculate.markEndTimeMs("closePlayer", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        } else {
            com.tencent.mm.plugin.sns.model.l4.Na().getClass();
            SnsMethodCalculate.markStartTimeMs("idleStop", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            SnsMethodCalculate.markEndTimeMs("idleStop", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            SnsMethodCalculate.markEndTimeMs("closePlayer", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        }
    }

    public View c(int i16, View view) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        e04.b.f217659a.c(i16, view != null);
        SnsInfo item = this.f160243a.getItem(i16);
        View viewD = d(item, i16, this.f160244b.m() == 1 ? q(item, false) : p(item), view);
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        return viewD;
    }

    /* JADX WARN: Removed duplicated region for block: B:277:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x068e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View d(com.tencent.mm.plugin.sns.storage.SnsInfo r30, int r31, int r32, android.view.View r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1826
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.pp.d(com.tencent.mm.plugin.sns.storage.SnsInfo, int, int, android.view.View):android.view.View");
    }

    public void e(LinearLayout linearLayout, Runnable runnable, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("doWhileSendLiked", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        WeImageView weImageView = (WeImageView) linearLayout.findViewById(R.id.qc);
        if (weImageView == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTimeLineBaseAdapter", "no likedView to scale !", null);
            SnsMethodCalculate.markEndTimeMs("doWhileSendLiked", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            return;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.5f, 1.0f, 1.5f, 1, 0.5f, 1, 0.5f);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.5f, 1.0f, 1.5f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(100L);
        scaleAnimation.setRepeatCount(0);
        scaleAnimation.setFillAfter(true);
        scaleAnimation2.setDuration(100L);
        scaleAnimation2.setRepeatCount(0);
        scaleAnimation2.setFillAfter(true);
        weImageView.clearAnimation();
        weImageView.startAnimation(scaleAnimation);
        scaleAnimation.setAnimationListener(new qp(this, weImageView, scaleAnimation2));
        scaleAnimation2.setAnimationListener(new rp(this, linearLayout, runnable, snsInfo));
        SnsMethodCalculate.markEndTimeMs("doWhileSendLiked", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
    }

    public int g() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        int count = this.f160243a.getCount();
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        return count;
    }

    public w4 h() {
        SnsMethodCalculate.markStartTimeMs("getITimelineAdapter", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        SnsMethodCalculate.markEndTimeMs("getITimelineAdapter", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        return this.f160243a;
    }

    public SnsInfo i(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        SnsInfo item = this.f160243a.getItem(i16);
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        return item;
    }

    public int j(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        SnsInfo item = this.f160243a.getItem(i16);
        int iQ = this.f160244b.m() == 1 ? q(item, false) : p(item);
        SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        return iQ;
    }

    public o55.r k() {
        SnsMethodCalculate.markStartTimeMs("getPopupMenu", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        o55.r rVar = this.f160249g;
        if (rVar != null) {
            rVar.a();
        }
        o55.r rVar2 = new o55.r(this.f160251i);
        this.f160249g = rVar2;
        rVar2.L = new pp$$a();
        rVar2.M = new pp$$b();
        SnsMethodCalculate.markEndTimeMs("getPopupMenu", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        return rVar2;
    }

    public SnsCommentCollapseLayout m() {
        SnsMethodCalculate.markStartTimeMs("getTextView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        LinkedList linkedList = this.f160245c;
        if (linkedList.size() == 0) {
            SnsCommentCollapseLayout snsCommentCollapseLayout = new SnsCommentCollapseLayout(this.f160251i);
            SnsMethodCalculate.markEndTimeMs("getTextView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            return snsCommentCollapseLayout;
        }
        SnsCommentCollapseLayout snsCommentCollapseLayout2 = (SnsCommentCollapseLayout) linkedList.removeFirst();
        SnsMethodCalculate.markEndTimeMs("getTextView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        return snsCommentCollapseLayout2;
    }

    public q4 n() {
        SnsMethodCalculate.markStartTimeMs("getTimeline", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        LayoutInflater.Factory factory = this.f160251i;
        if (factory instanceof q4) {
            q4 q4Var = (q4) factory;
            SnsMethodCalculate.markEndTimeMs("getTimeline", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            return q4Var;
        }
        q4 q4Var2 = this.f160268z;
        if (q4Var2 != null) {
            SnsMethodCalculate.markEndTimeMs("getTimeline", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            return q4Var2;
        }
        SnsMethodCalculate.markEndTimeMs("getTimeline", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        return null;
    }

    public boolean s(int i16) {
        SnsMethodCalculate.markStartTimeMs("isInVis", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        SnsMethodCalculate.markStartTimeMs("getFirstVisiblePosition", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        ListView listView = this.M;
        int firstVisiblePosition = listView.getFirstVisiblePosition() - 1;
        SnsMethodCalculate.markEndTimeMs("getFirstVisiblePosition", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        if (i16 >= firstVisiblePosition) {
            SnsMethodCalculate.markStartTimeMs("getLastVisiblePosition", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            int lastVisiblePosition = listView.getLastVisiblePosition() - 1;
            SnsMethodCalculate.markEndTimeMs("getLastVisiblePosition", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            if (i16 <= lastVisiblePosition) {
                SnsMethodCalculate.markEndTimeMs("isInVis", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("isInVis", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        return false;
    }

    public void t() {
        SnsMethodCalculate.markStartTimeMs("notifyDataSetChanged", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineBaseAdapter", "notifyDataSetChanged: ", null);
        this.f160243a.notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("notifyDataSetChanged", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
    }

    public void u() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        this.A.dead();
        this.B.dead();
        this.C.dead();
        this.N.dead();
        this.O.dead();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
    }

    public void v() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        this.A.alive();
        this.B.alive();
        this.C.alive();
        this.N.alive();
        this.O.alive();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
    }

    public void w(String str, yp ypVar) {
        SnsMethodCalculate.markStartTimeMs("registerLikedCallback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        if (ypVar != null) {
            this.f160262t.put(str, ypVar);
        }
        SnsMethodCalculate.markEndTimeMs("registerLikedCallback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
    }

    public void x(boolean z16, String str) {
        HashMap map;
        SnsMethodCalculate.markStartTimeMs("updateCollapseLikeTextBySelf", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        yp ypVar = (yp) this.f160262t.get(str);
        if (ypVar != null && com.tencent.mm.sdk.platformtools.x8.D0(ypVar.getKey(), str)) {
            SnsLikesTextView snsLikesTextView = (SnsLikesTextView) ypVar;
            SnsMethodCalculate.markStartTimeMs("onLiked", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
            if (snsLikesTextView.f157474n > 0 && (map = snsLikesTextView.f157479s) != null) {
                Integer num = (Integer) map.get(snsLikesTextView.f157467d);
                if (num == null) {
                    snsLikesTextView.f157479s.put(snsLikesTextView.f157467d, 0);
                } else if (z16) {
                    if (num.intValue() == 1) {
                        snsLikesTextView.f157479s.put(snsLikesTextView.f157467d, 3);
                        snsLikesTextView.a();
                    }
                } else if (num.intValue() == 3) {
                    snsLikesTextView.f157479s.put(snsLikesTextView.f157467d, 1);
                    snsLikesTextView.a();
                }
            }
            SnsMethodCalculate.markEndTimeMs("onLiked", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
        }
        SnsMethodCalculate.markEndTimeMs("updateCollapseLikeTextBySelf", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
    }

    public void y() {
        SnsMethodCalculate.markStartTimeMs("updateShowIntercation", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        this.F = !this.F;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineBaseAdapter", "updateShowIntercation, current showIntercation = " + this.F, null);
        SnsMethodCalculate.markEndTimeMs("updateShowIntercation", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
    }
}

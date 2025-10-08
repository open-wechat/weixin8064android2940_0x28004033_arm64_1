package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CloseSnsCommentViewEvent;
import com.tencent.mm.autogen.events.SnsAdListScrollEvent;
import com.tencent.mm.autogen.events.SnsInputScrollEvent;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.kc5;
import wq4.mv5;
import wq4.nh5;

/* loaded from: classes4.dex */
public class l1 {
    public static final List B = new LinkedList();
    public final IListener A;

    /* renamed from: a */
    public final Context f159686a;

    /* renamed from: b */
    public ListView f159687b;

    /* renamed from: c */
    public mt3.a1 f159688c;

    /* renamed from: d */
    public final com.tencent.mm.plugin.sns.model.s7 f159689d;

    /* renamed from: e */
    public boolean f159690e;

    /* renamed from: i */
    public boolean f159694i;

    /* renamed from: k */
    public pp f159696k;

    /* renamed from: l */
    public SnsCommentFooter f159697l;

    /* renamed from: m */
    public FrameLayout f159698m;

    /* renamed from: n */
    public hy f159699n;

    /* renamed from: o */
    public mh f159700o;

    /* renamed from: r */
    public final String f159703r;

    /* renamed from: s */
    public dy f159704s;

    /* renamed from: t */
    public j f159705t;

    /* renamed from: u */
    public ex3.b f159706u;

    /* renamed from: v */
    public m7 f159707v;

    /* renamed from: w */
    public iy f159708w;

    /* renamed from: x */
    public final com.tencent.mm.plugin.sns.ui.listener.i f159709x;

    /* renamed from: z */
    public final IListener f159711z;

    /* renamed from: f */
    public boolean f159691f = false;

    /* renamed from: g */
    public k1 f159692g = null;

    /* renamed from: h */
    public boolean f159693h = true;

    /* renamed from: j */
    public final boolean f159695j = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_timeline_item_mask, true);

    /* renamed from: p */
    public boolean f159701p = false;

    /* renamed from: q */
    public String f159702q = "";

    /* renamed from: y */
    public com.tencent.mm.ui.widget.dialog.r3 f159710y = null;

    public l1(Context context, int i16, String str, int i17, String str2) {
        this.f159694i = true;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<CloseSnsCommentViewEvent> iListener = new IListener<CloseSnsCommentViewEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.BaseTimeLine$2
            {
                this.__eventId = -879166970;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$2");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$2");
                dy dyVar = this.f156517d.f159704s;
                if (dyVar != null) {
                    dyVar.d();
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$2");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$2");
                return false;
            }
        };
        this.f159711z = iListener;
        IListener<SnsAdListScrollEvent> iListener2 = new IListener<SnsAdListScrollEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.BaseTimeLine$3
            {
                this.__eventId = 574649668;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ListView listView;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$3");
                SnsAdListScrollEvent snsAdListScrollEvent = (SnsAdListScrollEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$3");
                if ((snsAdListScrollEvent instanceof SnsAdListScrollEvent) && (listView = this.f156518d.f159687b) != null) {
                    listView.requestDisallowInterceptTouchEvent(!snsAdListScrollEvent.f52134g.f212341a);
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$3");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$3");
                return false;
            }
        };
        this.A = iListener2;
        SnsMethodCalculate.markStartTimeMs("useNew", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_SNS_USE_NEW_GALLERY_FOOTER_INT_SYNC, 0);
        if (iR == 0) {
            iR = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_enhance_like_gallery, 2);
        }
        if (iR == 1) {
            this.f159694i = false;
        } else {
            this.f159694i = true;
        }
        SnsMethodCalculate.markEndTimeMs("useNew", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        this.f159686a = context;
        this.f159703r = nt0.w1.s();
        com.tencent.mm.plugin.sns.model.s7 s7Var = new com.tencent.mm.plugin.sns.model.s7(1);
        this.f159689d = s7Var;
        com.tencent.mm.plugin.sns.statistics.o oVar = new com.tencent.mm.plugin.sns.statistics.o(i16, str, i17, str2);
        SnsMethodCalculate.markStartTimeMs("buildBrowseInfoHelper", "com.tencent.mm.plugin.sns.model.TimelineContext");
        s7Var.f154921a = oVar;
        SnsMethodCalculate.markEndTimeMs("buildBrowseInfoHelper", "com.tencent.mm.plugin.sns.model.TimelineContext");
        b1 b1Var = new b1(this, 0, (Activity) context, s7Var);
        this.f159709x = b1Var;
        SnsMethodCalculate.markStartTimeMs("addListener", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        b1Var.f159803k.b();
        b1Var.V.alive();
        b1Var.W.alive();
        SnsMethodCalculate.markEndTimeMs("addListener", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iListener.alive();
        iListener2.alive();
    }

    public static /* synthetic */ Context a(l1 l1Var) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        Context context = l1Var.f159686a;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        return context;
    }

    public final void b(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("checkFeedCommentEmojiEnable", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        if (snsInfo == null || snsInfo.getTimeLine() == null || snsInfo.getTimeLine().ContentObj == null || (snsInfo.getTimeLine().ContentObj.f408751i & 128) != 0) {
            this.f159697l.setFeedEmojiCommentEnable(false);
        } else {
            this.f159697l.setFeedEmojiCommentEnable(true);
        }
        SnsMethodCalculate.markEndTimeMs("checkFeedCommentEmojiEnable", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
    }

    public void c() {
        SnsMethodCalculate.markStartTimeMs("clean", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        com.tencent.mm.plugin.sns.ui.listener.i iVar = this.f159709x;
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("removeListener", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar.f159803k.r();
        iVar.V.dead();
        iVar.W.dead();
        SnsMethodCalculate.markEndTimeMs("removeListener", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        SnsCommentFooter snsCommentFooter = this.f159697l;
        if (snsCommentFooter != null) {
            snsCommentFooter.w();
        }
        this.f159711z.dead();
        this.A.dead();
        SnsMethodCalculate.markEndTimeMs("clean", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
    }

    public final int d(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("genCommentFlag", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        Iterator it = B.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            t1 t1Var = (t1) it.next();
            if (com.tencent.mm.sdk.platformtools.x8.D0(t1Var.f160631a, str)) {
                i16 = t1Var.f160633c;
                break;
            }
        }
        SnsMethodCalculate.markEndTimeMs("genCommentFlag", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        return i16;
    }

    public final void e() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("initComment", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        if (this.f159701p) {
            SnsMethodCalculate.markEndTimeMs("initComment", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            return;
        }
        this.f159701p = true;
        hy hyVar = this.f159699n;
        if (hyVar != null) {
            this.f159697l.setAfterEditAction(hyVar.f158736k);
        }
        this.f159697l.setOnCommentSendImp(new c1(this));
        SnsCommentFooter snsCommentFooter = this.f159697l;
        d1 d1Var = new d1(this);
        snsCommentFooter.getClass();
        SnsMethodCalculate.markStartTimeMs("setBackKeyListener", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        d55.g gVar = snsCommentFooter.f157341h;
        if (gVar != null) {
            gVar.setBackListener(d1Var);
            SnsMethodCalculate.markEndTimeMs("setBackKeyListener", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        } else {
            SnsMethodCalculate.markEndTimeMs("setBackKeyListener", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        }
        SnsMethodCalculate.markEndTimeMs("initComment", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
    }

    public final boolean f(kc5 kc5Var) {
        SnsMethodCalculate.markStartTimeMs("isRemindInfoValid", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        if (kc5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseTimeLine", "isRemindInfoValid called with: remindInfo = [null]", null);
            SnsMethodCalculate.markEndTimeMs("isRemindInfoValid", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            return false;
        }
        if (kc5Var.f403035d == 0 && kc5Var.f403040i == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseTimeLine", "isRemindInfoValid called with: remindInfo.ADGroupId = [" + kc5Var.f403035d + "] remindInfo.ADGroupId64 = [" + kc5Var.f403040i + "]", null);
            SnsMethodCalculate.markEndTimeMs("isRemindInfoValid", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            return false;
        }
        nh5 nh5Var = kc5Var.f403038g;
        if (nh5Var == null || !nh5Var.f405661g) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseTimeLine", "isRemindInfoValid called with: paidInfo is blank!", null);
            SnsMethodCalculate.markEndTimeMs("isRemindInfoValid", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            return false;
        }
        nh5 nh5Var2 = kc5Var.f403039h;
        if (nh5Var2 != null && nh5Var2.f405661g) {
            SnsMethodCalculate.markEndTimeMs("isRemindInfoValid", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseTimeLine", "isRemindInfoValid called with: extraInfo is blank!", null);
        SnsMethodCalculate.markEndTimeMs("isRemindInfoValid", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        return false;
    }

    public void g() {
        SnsMethodCalculate.markStartTimeMs("onTouchIdleArea", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        if (!this.f159701p) {
            SnsMethodCalculate.markEndTimeMs("onTouchIdleArea", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            return;
        }
        if (this.f159697l.getVisibility() != 8) {
            this.f159697l.setVisibility(8);
        }
        pp ppVar = this.f159696k;
        ppVar.getClass();
        SnsMethodCalculate.markStartTimeMs("hideContainer", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        View view = ppVar.f160250h;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter", "hideContainer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter", "hideContainer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ppVar.f160250h = null;
        SnsMethodCalculate.markEndTimeMs("hideContainer", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        SnsMethodCalculate.markEndTimeMs("onTouchIdleArea", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 673
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.l1.h():void");
    }

    public void i(BaseTimeLineItem.BaseViewHolder baseViewHolder, SnsInfo snsInfo, mv5 mv5Var) throws Resources.NotFoundException {
        zx3.c cVar;
        zx3.p pVar;
        SnsMethodCalculate.markStartTimeMs("performAdAtFriendClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        this.f159702q = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseTimeLine", "[performAdAtFriendClick] onCommentClick:  commentkey " + this.f159702q + " " + baseViewHolder.f159360d + " position:" + baseViewHolder.f159358c, null);
        b(snsInfo);
        this.f159697l.setTag(snsInfo);
        e();
        this.f159697l.setVisibility(0);
        this.f159697l.D(0);
        this.f159697l.setCommentHint("");
        if (snsInfo != null && snsInfo.isFireworkCheerAd() && (cVar = snsInfo.getAdXml().adSocialInfo) != null && (pVar = cVar.f447926m) != null && !com.tencent.mm.sdk.platformtools.x8.K0(pVar.b())) {
            this.f159697l.setCommentHint(cVar.f447926m.b());
        }
        this.f159697l.setCommentInfo(mv5Var);
        this.f159697l.setSnsInfo(snsInfo);
        SnsMethodCalculate.markStartTimeMs("isAtBtnVisible", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        if (rq3.v.f348650d == 1) {
            SnsMethodCalculate.markEndTimeMs("isAtBtnVisible", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            z = true;
        } else if (snsInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseTimeLine", "isAtBtnVisible called with: snsInfo = [null]", null);
            SnsMethodCalculate.markEndTimeMs("isAtBtnVisible", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        } else {
            AdSnsInfo adSnsInfo = snsInfo.getAdSnsInfo();
            if (adSnsInfo == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseTimeLine", "isAtBtnVisible called with: adSnsInfo = [null]", null);
                SnsMethodCalculate.markEndTimeMs("isAtBtnVisible", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            } else {
                wq4.i3 remindInfoGroup = adSnsInfo.getRemindInfoGroup();
                if (remindInfoGroup == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseTimeLine", "isAtBtnVisible called with: remindInfoGroup = [null]", null);
                    SnsMethodCalculate.markEndTimeMs("isAtBtnVisible", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
                } else {
                    z = f(remindInfoGroup.f401303d) || f(remindInfoGroup.f401304e);
                    SnsMethodCalculate.markEndTimeMs("isAtBtnVisible", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
                }
            }
        }
        this.f159697l.K(z);
        this.f159697l.J(B, "");
        this.f159697l.post(new e1(this));
        k(baseViewHolder);
        SnsMethodCalculate.markEndTimeMs("performAdAtFriendClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
    }

    public void j(BaseTimeLineItem.BaseViewHolder baseViewHolder, SnsInfo snsInfo, mv5 mv5Var) throws Resources.NotFoundException {
        zx3.c cVar;
        zx3.p pVar;
        SnsMethodCalculate.markStartTimeMs("performCommentIconClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        String str = baseViewHolder.f159360d;
        this.f159702q = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseTimeLine", "[performCommentIconClick] onCommentClick:  commentkey " + this.f159702q + " " + baseViewHolder.f159360d + " position:" + baseViewHolder.f159358c, null);
        b(snsInfo);
        this.f159697l.setTag(snsInfo);
        e();
        this.f159697l.setVisibility(0);
        this.f159697l.D(d(str, 0));
        this.f159697l.setCommentInfo(mv5Var);
        this.f159697l.setSnsInfo(snsInfo);
        snsInfo.getTimeLine();
        String string = this.f159686a.getString(R.string.jgp);
        if (snsInfo.isFireworkCheerAd() && (cVar = snsInfo.getAdXml().adSocialInfo) != null && (pVar = cVar.f447926m) != null && !com.tencent.mm.sdk.platformtools.x8.K0(pVar.b())) {
            string = cVar.f447926m.b();
        }
        this.f159697l.setCommentHint(string);
        this.f159697l.J(B, str);
        this.f159697l.post(new f1(this));
        this.f159697l.K(false);
        k(baseViewHolder);
        SnsMethodCalculate.markEndTimeMs("performCommentIconClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
    }

    public final void k(BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        int height;
        SnsMethodCalculate.markStartTimeMs("scrollComment", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        Context context = this.f159686a;
        int iB = is4.a.b(context, 8);
        if (baseViewHolder.M != null) {
            height = (baseViewHolder.Q.getHeight() - baseViewHolder.M.getBottom()) + iB;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseTimeLine", "comment item bottom = " + baseViewHolder.M.getBottom(), null);
        } else {
            height = 0;
        }
        hy hyVar = this.f159699n;
        if (hyVar != null) {
            hyVar.f158726a = baseViewHolder.f159358c;
            hyVar.f158727b = baseViewHolder.f159370i.getHeight() - height;
            baseViewHolder.M = null;
            this.f159699n.f158728c = baseViewHolder.f159370i.getTop();
            this.f159699n.f158729d = this.f159687b.getBottom();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseTimeLine", "originalTop:" + this.f159699n.f158728c, null);
            SnsMethodCalculate.markStartTimeMs("scrollToKeyBoard", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            hy hyVar2 = this.f159699n;
            if (hyVar2 == null) {
                SnsMethodCalculate.markEndTimeMs("scrollToKeyBoard", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            } else {
                if (!(context instanceof MMActivity)) {
                    hyVar2.e();
                } else if (((MMActivity) context).keyboardState() == 1) {
                    this.f159699n.e();
                } else {
                    this.f159690e = true;
                }
                SnsMethodCalculate.markEndTimeMs("scrollToKeyBoard", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            }
        } else {
            SnsInputScrollEvent snsInputScrollEvent = new SnsInputScrollEvent();
            View view = baseViewHolder.M;
            dl.yv yvVar = snsInputScrollEvent.f52158g;
            if (view != null) {
                yvVar.f214683a = view;
                this.f159697l.setOutsideScrollView(null);
            } else {
                yvVar.f214683a = baseViewHolder.f159370i;
                this.f159697l.setOutsideScrollView(null);
            }
            yvVar.f214684b = this.f159697l;
            snsInputScrollEvent.e();
        }
        SnsMethodCalculate.markEndTimeMs("scrollComment", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
    }

    public void l(mt3.a1 a1Var) {
        SnsMethodCalculate.markStartTimeMs("setSnsAdStatistic", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        this.f159688c = a1Var;
        com.tencent.mm.plugin.sns.ui.listener.i iVar = this.f159709x;
        if (iVar != null) {
            iVar.U(a1Var);
        }
        SnsMethodCalculate.markEndTimeMs("setSnsAdStatistic", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
    }

    public int m() {
        SnsMethodCalculate.markStartTimeMs("timelineScene", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        SnsMethodCalculate.markEndTimeMs("timelineScene", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        return 0;
    }

    public boolean n() {
        SnsMethodCalculate.markStartTimeMs("useWrapper", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        StringBuilder sb6 = new StringBuilder("BaseTimeLine useWrapper() = ");
        boolean z16 = this.f159695j;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseTimeLine", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("useWrapper", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        return z16;
    }
}

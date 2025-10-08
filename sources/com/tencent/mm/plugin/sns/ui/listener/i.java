package com.tencent.mm.plugin.sns.ui.listener;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.app.f7;
import com.tencent.mm.autogen.events.SnsAdLivingStreamJumpEvent;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.model.k4;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.TagImageView;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.oa;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.rw;
import com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog;
import com.tencent.mm.plugin.sns.ui.zp;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import ly3.i1;
import ly3.n1;
import nr3.i4;
import rg0.j1;
import vr.v1;
import wq4.m1;
import wq4.q1;
import wq4.q84;

/* loaded from: classes4.dex */
public abstract class i {
    public h1 A;
    public h1 B;
    public h1 C;
    public h1 D;
    public h1 E;
    public h1 F;
    public View.OnClickListener G;
    public View.OnClickListener H;
    public View.OnClickListener I;

    /* renamed from: J */
    public View.OnClickListener f159792J;
    public View.OnClickListener K;
    public View.OnClickListener L;
    public View.OnClickListener M;
    public View.OnClickListener N;
    public AdapterView.OnItemClickListener O;
    public AdapterView.OnItemClickListener P;
    public final View.OnClickListener Q = new u(this);
    public final View.OnClickListener R = new r0(this);
    public View.OnClickListener S;
    public zp T;
    public int U;
    public final IListener V;
    public final IListener W;
    public final View.OnClickListener X;

    /* renamed from: a */
    public final int f159793a;

    /* renamed from: b */
    public final Activity f159794b;

    /* renamed from: c */
    public final k4 f159795c;

    /* renamed from: d */
    public volatile ly3.y f159796d;

    /* renamed from: e */
    public volatile ly3.w f159797e;

    /* renamed from: f */
    public volatile ky3.j f159798f;

    /* renamed from: g */
    public volatile ky3.i f159799g;

    /* renamed from: h */
    public mt3.a1 f159800h;

    /* renamed from: i */
    public SnsGroupDialog f159801i;

    /* renamed from: j */
    public au3.n f159802j;

    /* renamed from: k */
    public c f159803k;

    /* renamed from: l */
    public View.OnClickListener f159804l;

    /* renamed from: m */
    public View.OnLongClickListener f159805m;

    /* renamed from: n */
    public h1 f159806n;

    /* renamed from: o */
    public View.OnClickListener f159807o;

    /* renamed from: p */
    public View.OnClickListener f159808p;

    /* renamed from: q */
    public View.OnClickListener f159809q;

    /* renamed from: r */
    public View.OnClickListener f159810r;

    /* renamed from: s */
    public View.OnClickListener f159811s;

    /* renamed from: t */
    public View.OnClickListener f159812t;

    /* renamed from: u */
    public View.OnClickListener f159813u;

    /* renamed from: v */
    public View.OnClickListener f159814v;

    /* renamed from: w */
    public View.OnClickListener f159815w;

    /* renamed from: x */
    public h1 f159816x;

    /* renamed from: y */
    public h1 f159817y;

    /* renamed from: z */
    public h1 f159818z;

    public i(int i16, Activity activity, k4 k4Var) {
        this.f159793a = 0;
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.V = new TimelineClickListener$4(this, b0Var);
        this.W = new TimelineClickListener$5(this, b0Var);
        this.X = new x0(this);
        this.f159793a = i16;
        this.f159794b = activity;
        this.f159795c = k4Var;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        int iO = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("SnsPOICommentFeedNewUrlSwitch"), 0);
        this.U = iO;
        m2.j("MicroMsg.TimelineClickListener", "init POIComment_FeedNewUrl_Switch:%d", Integer.valueOf(iO));
        this.f159803k = new c(activity, i16, k4Var);
        this.f159814v = new c1(this);
        this.H = new e1(this);
        this.L = new f1(this);
        this.f159804l = new g1(this);
        this.f159805m = new m(this);
        this.f159806n = new n(this);
        this.C = new o(this);
        this.f159818z = new p(this);
        this.E = new q(this);
        this.f159817y = new r(this);
        this.B = new s(this);
        this.f159807o = new t(this);
        this.f159808p = new x(this);
        this.f159809q = new y(this);
        this.f159815w = new z(this);
        this.f159810r = new a0(this);
        this.f159811s = new b0(this);
        this.f159812t = new c0(this);
        this.f159813u = new View.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.listener.i$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i iVar = this.f159819d;
                iVar.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$init$1", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", iVar, array);
                int iM = r2.m((String) view.getTag());
                iVar.f159801i = null;
                SnsGroupDialog snsGroupDialog = new SnsGroupDialog(iVar.f159794b, iM, 1, 2);
                iVar.f159801i = snsGroupDialog;
                snsGroupDialog.show();
                iVar.f159801i.f341338o = new i$$b();
                ie0.a.h(iVar, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("lambda$init$1", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            }
        };
        this.f159816x = new d0(this);
        this.G = new e0(this);
        this.f159792J = new f0(this);
        this.I = new i0(this);
        this.A = new j0(this);
        this.K = new k0(this);
        this.O = new l0(this);
        this.P = new m0(this);
        this.S = new n0(this);
        this.F = new o0(this);
        this.D = new p0(this);
        this.M = new q0(this);
        this.N = new w0(this);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public static void R(Context context, TimeLineObject timeLineObject) {
        q1 q1Var;
        SnsMethodCalculate.markStartTimeMs("reportGameVideo", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        if (timeLineObject != null && (q1Var = timeLineObject.actionInfo) != null && q1Var.f407899m != null) {
            ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
            String str = timeLineObject.actionInfo.f407899m.f404578d;
            ((cs.c) i0Var).getClass();
            if (com.tencent.mm.pluginsdk.model.app.w.s(str)) {
                q1 q1Var2 = timeLineObject.actionInfo;
                String strDa = ((f7) ((ur.d) ((v1) bv4.n0.c(v1.class))).aa()).da(q1Var2.f407899m.f404578d, false);
                qo4.q1 q1VarAa = ((ur.d) ((v1) bv4.n0.c(v1.class))).aa();
                m1 m1Var = q1Var2.f407899m;
                ((f7) q1VarAa).ma(context, m1Var.f404578d, strDa, timeLineObject.UserName, 38, 19, 10, m1Var.f404579e, 0L, timeLineObject.Id);
            }
        }
        SnsMethodCalculate.markEndTimeMs("reportGameVideo", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.plugin.sns.storage.SnsInfo a(com.tencent.mm.plugin.sns.ui.listener.i r3, android.view.View r4) {
        /*
            java.lang.String r0 = "access$000"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r3.getClass()
            java.lang.String r3 = "getSnsInfoFromTag"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r1)
            java.lang.Object r2 = r4.getTag()
            boolean r2 = r2 instanceof com.tencent.mm.plugin.sns.ui.qh
            if (r2 == 0) goto L24
            java.lang.Object r4 = r4.getTag()
            com.tencent.mm.plugin.sns.ui.qh r4 = (com.tencent.mm.plugin.sns.ui.qh) r4
            java.lang.String r4 = r4.f160373a
            com.tencent.mm.plugin.sns.storage.SnsInfo r4 = com.tencent.mm.plugin.sns.storage.g1.b(r4)
            goto L87
        L24:
            java.lang.Object r2 = r4.getTag()
            boolean r2 = r2 instanceof com.tencent.mm.plugin.sns.ui.MaskImageView
            if (r2 == 0) goto L47
            java.lang.Object r4 = r4.getTag()
            com.tencent.mm.plugin.sns.ui.MaskImageView r4 = (com.tencent.mm.plugin.sns.ui.MaskImageView) r4
            java.lang.Object r2 = r4.getTag()
            boolean r2 = r2 instanceof com.tencent.mm.plugin.sns.ui.qh
            if (r2 == 0) goto L86
            java.lang.Object r4 = r4.getTag()
            com.tencent.mm.plugin.sns.ui.qh r4 = (com.tencent.mm.plugin.sns.ui.qh) r4
            java.lang.String r4 = r4.f160373a
            com.tencent.mm.plugin.sns.storage.SnsInfo r4 = com.tencent.mm.plugin.sns.storage.g1.b(r4)
            goto L87
        L47:
            java.lang.Object r2 = r4.getTag()
            boolean r2 = r2 instanceof com.tencent.mm.plugin.sns.ui.f9
            if (r2 == 0) goto L60
            java.lang.Object r4 = r4.getTag()
            com.tencent.mm.plugin.sns.ui.f9 r4 = (com.tencent.mm.plugin.sns.ui.f9) r4
            com.tencent.mm.plugin.sns.storage.a2 r2 = com.tencent.mm.plugin.sns.model.l4.ic()
            java.lang.String r4 = r4.f158531b
            com.tencent.mm.plugin.sns.storage.SnsInfo r4 = r2.J1(r4)
            goto L87
        L60:
            java.lang.Object r2 = r4.getTag()
            boolean r2 = r2 instanceof com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder
            if (r2 == 0) goto L75
            java.lang.Object r4 = r4.getTag()
            com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder r4 = (com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder) r4
            java.lang.String r4 = r4.f159360d
            com.tencent.mm.plugin.sns.storage.SnsInfo r4 = com.tencent.mm.plugin.sns.storage.g1.a(r4)
            goto L87
        L75:
            java.lang.Object r2 = r4.getTag()
            boolean r2 = r2 instanceof ry3.v
            if (r2 == 0) goto L86
            java.lang.Object r4 = r4.getTag()
            ry3.v r4 = (ry3.v) r4
            com.tencent.mm.plugin.sns.storage.SnsInfo r4 = r4.f350792e
            goto L87
        L86:
            r4 = 0
        L87:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.listener.i.a(com.tencent.mm.plugin.sns.ui.listener.i, android.view.View):com.tencent.mm.plugin.sns.storage.SnsInfo");
    }

    public static void b(i iVar, View view, SnsInfo snsInfo, int i16, String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("cardSelectSightCanvas", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        f9 f9Var = view.getTag() instanceof f9 ? (f9) view.getTag() : null;
        if (view.getTag() instanceof BaseTimeLineItem.BaseViewHolder) {
            f9Var = ((BaseTimeLineItem.BaseViewHolder) view.getTag()).f159365f0;
        }
        if (view.getTag() instanceof ry3.v) {
            f9Var = ((ry3.v) view.getTag()).f350795h;
        }
        if (snsInfo == null || f9Var == null) {
            SnsMethodCalculate.markEndTimeMs("cardSelectSightCanvas", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        } else {
            k4 k4Var = iVar.f159795c;
            if (rw.K(k4Var)) {
                k4Var.a().v(snsInfo);
            }
            boolean zIsAd = snsInfo.isAd();
            TimeLineObject timeLine = snsInfo.getTimeLine();
            LinkedList linkedList = timeLine.ContentObj.f408750h;
            if (linkedList == null || linkedList.size() == 0) {
                m2.e("MicroMsg.TimelineClickListener", "the obj.ContentObj.MediaObjList is null", null);
                SnsMethodCalculate.markEndTimeMs("cardSelectSightCanvas", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            } else {
                q84 q84Var = (q84) timeLine.ContentObj.f408750h.get(0);
                if (zIsAd && !l4.Na().D(q84Var)) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1910, 4);
                }
                if (com.tencent.mm.plugin.sns.ad.widget.living.v.a(snsInfo)) {
                    SnsAdLivingStreamJumpEvent snsAdLivingStreamJumpEvent = new SnsAdLivingStreamJumpEvent();
                    snsAdLivingStreamJumpEvent.f52135g.f212446a = pw3.x0.V(snsInfo);
                    snsAdLivingStreamJumpEvent.e();
                }
                boolean z17 = true;
                if (!(snsInfo.isAd() && snsInfo.getAdXml().isLandingPagesAd() && mx3.z0.u(str)) && zIsAd && l4.Na().F(q84Var)) {
                    l4.Na().r0(q84Var);
                    f9Var.f158538i.setVisibility(8);
                    f9Var.f158539j.setVisibility(8);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1910, 7);
                }
                int[] iArr = new int[2];
                f9Var.f158537h.getLocationInWindow(iArr);
                int width = f9Var.f158537h.getWidth();
                int height = f9Var.f158537h.getHeight();
                au3.x xVarJ = au3.x.j(view);
                iVar.y(view, f9Var.f158537h, xVarJ);
                if (iVar.w(snsInfo, i16)) {
                    iVar.S(view, snsInfo, i16, xVarJ);
                    SnsMethodCalculate.markEndTimeMs("cardSelectSightCanvas", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
                } else {
                    if (pw3.l0.K(iVar.f159794b, snsInfo, iVar.x(snsInfo), iVar.f159793a, iVar.f159800h, i16, 0)) {
                        SnsMethodCalculate.markEndTimeMs("cardSelectSightCanvas", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
                    } else {
                        if (i16 != 1001 ? !snsInfo.isAd() || !mx3.z0.x(snsInfo.getAdXml(), str) : !snsInfo.isAd() || !mx3.z0.w(snsInfo.getAdXml(), str)) {
                            z17 = false;
                        }
                        if (z17) {
                            iVar.T(view, snsInfo, i16, str, z16, 1, iArr, width, height);
                        } else {
                            iVar.S(view, snsInfo, i16, xVarJ);
                        }
                        SnsMethodCalculate.markEndTimeMs("cardSelectSightCanvas", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public static /* synthetic */ au3.n c(i iVar) {
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        au3.n nVar = iVar.f159802j;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        return nVar;
    }

    public static boolean d(i iVar, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("canTagSupportClickActionInfo", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        z = (snsInfo == null || snsInfo.getAdXml().adActionLinkClickInfo == null) ? false : true;
        SnsMethodCalculate.markEndTimeMs("canTagSupportClickActionInfo", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        return z;
    }

    public static void e(i iVar, View view, SnsInfo snsInfo, au3.x xVar) {
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("adActionLinkJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        if (snsInfo == null) {
            m2.e("MicroMsg.TimelineClickListener", "adActionLinkJump, snsInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("adActionLinkJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        } else if (iVar.f159802j == null) {
            m2.e("MicroMsg.TimelineClickListener", "adActionLinkJump, mAdClickActionHandler is null", null);
            SnsMethodCalculate.markEndTimeMs("adActionLinkJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        } else {
            AdClickActionInfo adClickActionInfo = snsInfo.getAdXml().adActionLinkClickInfo;
            if (adClickActionInfo != null) {
                adClickActionInfo.f152819a = 10;
                iVar.f159802j.o(adClickActionInfo, snsInfo);
                iVar.f159802j.x(xVar);
                iVar.V(xVar, snsInfo.getAdXml().forbiddenCustomAnimation);
                iVar.f159802j.k(view);
            }
            SnsMethodCalculate.markEndTimeMs("adActionLinkJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        }
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public static void f(i iVar, Intent intent, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("createContinuePlayIntent", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        if (iVar.f159800h == null || intent == null || snsInfo == null) {
            m2.e("MicroMsg.TimelineClickListener", "snsAdStatistic or intent or info is null", null);
            SnsMethodCalculate.markEndTimeMs("createContinuePlayIntent", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        } else {
            if (pp.p(snsInfo) != 9 && pp.p(snsInfo) != 19) {
                m2.j("MicroMsg.TimelineClickListener", "viewType is not TYPE_SIGHT and is not TYPE_AD_SIGHT", null);
            } else if (snsInfo.getAdXml().adVideoContinuePlay) {
                long jI = iVar.f159800h.i(snsInfo.field_snsId);
                m2.j("MicroMsg.TimelineClickListener", "snsId = " + snsInfo.field_snsId + ", adSightVideoSeekTime = " + jI, null);
                intent.putExtra("sns_landing_page_sight_video_seek_time", jI);
            }
            SnsMethodCalculate.markEndTimeMs("createContinuePlayIntent", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        }
        SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public static boolean g(i iVar, ADInfo aDInfo, SnsInfo snsInfo, boolean z16) {
        String str;
        String str2;
        String str3;
        com.tencent.mm.plugin.sns.storage.b bVar;
        boolean z17;
        SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("jumpWeApp", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        if (aDInfo == null) {
            SnsMethodCalculate.markEndTimeMs("jumpWeApp", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            z17 = false;
        } else {
            if (z16 && snsInfo.getAdXml().adTurnInfo.f156365a != null) {
                str = snsInfo.getAdXml().adTurnInfo.f156365a;
                str2 = snsInfo.getAdXml().adTurnInfo.f156366b;
                str3 = snsInfo.getAdXml().adTurnInfo.f156367c;
            } else if (z16 || aDInfo.adActionType != 4 || (bVar = aDInfo.actionExtWeApp) == null) {
                str = "";
                str2 = "";
                str3 = str2;
            } else {
                String str4 = bVar.f156217a;
                String str5 = bVar.f156218b;
                str3 = bVar.f156219c;
                str = str4;
                str2 = str5;
            }
            z17 = z(str, str2, str3, snsInfo, iVar.f159793a);
            SnsMethodCalculate.markEndTimeMs("jumpWeApp", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        }
        SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        return z17;
    }

    public static /* synthetic */ k4 h(i iVar) {
        SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        k4 k4Var = iVar.f159795c;
        SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        return k4Var;
    }

    public static /* synthetic */ void i(i iVar, View view, View view2, au3.x xVar) {
        SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar.y(view, view2, xVar);
        SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public static void j(i iVar, View view, SnsInfo snsInfo, ADInfo aDInfo, int i16, int i17, au3.x xVar) {
        AdClickActionInfo adClickActionInfo;
        SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("clickActionIndexJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        if (snsInfo == null) {
            m2.e("MicroMsg.TimelineClickListener", "snsInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("clickActionIndexJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        } else if (aDInfo == null) {
            m2.e("MicroMsg.TimelineClickListener", "adInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("clickActionIndexJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        } else if (bv3.b0.b(aDInfo.adClickActionInfoList)) {
            m2.e("MicroMsg.TimelineClickListener", "adClickActionInfoList is null", null);
            SnsMethodCalculate.markEndTimeMs("clickActionIndexJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        } else {
            try {
                adClickActionInfo = aDInfo.adClickActionInfoList.get(i16);
            } catch (Throwable th6) {
                m2.e("MicroMsg.TimelineClickListener", th6.toString(), null);
            }
            if (adClickActionInfo != null && iVar.f159802j != null) {
                m2.j("MicroMsg.TimelineClickListener", "clickActionIndexJump, clickType=" + adClickActionInfo.f152821b + ", scene=" + i17, null);
                i4.f313689a.d(view, snsInfo, adClickActionInfo, i17);
                adClickActionInfo.f152819a = i17;
                iVar.f159802j.n(new au3.c(adClickActionInfo, snsInfo, i16, iVar.f159795c));
                iVar.f159802j.x(xVar);
                iVar.V(xVar, snsInfo.getAdXml().forbiddenCustomAnimation);
                iVar.f159802j.k(view);
                SnsMethodCalculate.markEndTimeMs("clickActionIndexJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            }
            m2.e("MicroMsg.TimelineClickListener", "adClickActionInfo or adClickActionHandler is null", null);
            SnsMethodCalculate.markEndTimeMs("clickActionIndexJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        }
        SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public static void k(i iVar, View view, SnsInfo snsInfo, int i16, String str, boolean z16) {
        TagImageView tagImageViewG;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("cardSelectPicCanvas", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        ViewGroup viewGroupC = null;
        if (view.getTag() instanceof BaseTimeLineItem.BaseViewHolder) {
            BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) view.getTag();
            if (baseViewHolder instanceof com.tencent.mm.plugin.sns.ui.item.m) {
                tagImageViewG = ((com.tencent.mm.plugin.sns.ui.item.m) baseViewHolder).K0;
            } else if (baseViewHolder instanceof uu3.p0) {
                viewGroupC = ((uu3.p0) baseViewHolder).c();
                tagImageViewG = null;
            } else {
                tagImageViewG = baseViewHolder.T.g(0);
            }
        } else {
            tagImageViewG = view.getTag() instanceof MaskImageView ? (MaskImageView) view.getTag() : view.getTag() instanceof ry3.d0 ? ((ry3.d0) view.getTag()).f350701y : (TagImageView) view;
        }
        TagImageView tagImageView = tagImageViewG;
        ViewGroup viewGroup = viewGroupC;
        au3.x xVarJ = au3.x.j(view);
        iVar.y(view, tagImageView, xVarJ);
        if (iVar.w(snsInfo, i16)) {
            iVar.S(view, snsInfo, i16, xVarJ);
            SnsMethodCalculate.markEndTimeMs("cardSelectPicCanvas", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        } else {
            if (pw3.l0.K(iVar.f159794b, snsInfo, iVar.x(snsInfo), iVar.f159793a, iVar.f159800h, i16, 0)) {
                SnsMethodCalculate.markEndTimeMs("cardSelectPicCanvas", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            } else {
                View view2 = tagImageView == null ? viewGroup : tagImageView;
                if (i16 != 1001 ? snsInfo.isAd() && mx3.z0.x(snsInfo.getAdXml(), str) : snsInfo.isAd() && mx3.z0.w(snsInfo.getAdXml(), str)) {
                    int[] iArr = new int[2];
                    if (oj.y()) {
                        view2.getLocationOnScreen(iArr);
                    } else {
                        view2.getLocationInWindow(iArr);
                    }
                    iVar.T(view, snsInfo, i16, str, z16, 2, iArr, view2.getWidth(), view2.getHeight());
                } else {
                    iVar.S(view, snsInfo, i16, xVarJ);
                }
                SnsMethodCalculate.markEndTimeMs("cardSelectPicCanvas", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public static /* synthetic */ zp l(i iVar) {
        SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        zp zpVar = iVar.T;
        SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        return zpVar;
    }

    public static View m(i iVar, boolean z16, View view) {
        SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getAnimView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        View viewN = null;
        viewN = null;
        if (z16) {
            BaseTimeLineItem.BaseViewHolder baseViewHolder = view.getTag() instanceof BaseTimeLineItem.BaseViewHolder ? (BaseTimeLineItem.BaseViewHolder) view.getTag() : null;
            if (baseViewHolder != null) {
                view = baseViewHolder instanceof com.tencent.mm.plugin.sns.ui.item.a0 ? ((com.tencent.mm.plugin.sns.ui.item.a0) baseViewHolder).H0.f386235z : baseViewHolder.f159365f0.f158537h;
            } else if (view.getTag() instanceof f9) {
                view = ((f9) view.getTag()).f158537h;
            }
            viewN = view;
        } else if (view.getTag() instanceof BaseTimeLineItem.BaseViewHolder) {
            viewN = view.getTag() instanceof com.tencent.mm.plugin.sns.ui.item.m ? ((com.tencent.mm.plugin.sns.ui.item.m) view.getTag()).K0 : view.getTag() instanceof com.tencent.mm.plugin.sns.ui.item.a0 ? ((com.tencent.mm.plugin.sns.ui.item.a0) view.getTag()).H0.f386221l : view.getTag() instanceof com.tencent.mm.plugin.sns.ui.item.r0 ? ((com.tencent.mm.plugin.sns.ui.item.r0) view.getTag()).K0 : view.getTag() instanceof uu3.p0 ? ((uu3.p0) view.getTag()).c() : ((BaseTimeLineItem.BaseViewHolder) view.getTag()).T.g(0);
        } else if (view.getTag() instanceof ry3.v) {
            if (view.getTag() instanceof ry3.d0) {
                viewN = ((ry3.d0) view.getTag()).f350701y;
            } else if (view.getTag() instanceof ry3.l0) {
                viewN = ((ry3.l0) view.getTag()).m().f386221l;
            } else if (view.getTag() instanceof ry3.v0) {
                viewN = ((ry3.v0) view.getTag()).f350793f;
            } else if (view.getTag() instanceof ry3.p) {
                viewN = ((ry3.p) view.getTag()).n();
            }
        } else if (view.getTag() instanceof MaskImageView) {
            viewN = (MaskImageView) view.getTag();
        } else if (view.getTag() instanceof TagImageView) {
            viewN = (TagImageView) view;
        }
        SnsMethodCalculate.markEndTimeMs("getAnimView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        return viewN;
    }

    public static void n(i iVar, View view) {
        SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("intAdClickActionStateChangeListener", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        if (view == null) {
            m2.e("MicroMsg.TimelineClickListener", "intAdClickActionStateChangeListener, but clicked view is null", null);
            SnsMethodCalculate.markEndTimeMs("intAdClickActionStateChangeListener", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        } else {
            oa oaVar = view.getTag() instanceof com.tencent.mm.plugin.sns.ui.item.m ? ((com.tencent.mm.plugin.sns.ui.item.m) view.getTag()).f159471m1 : view.getTag() instanceof ry3.d0 ? ((ry3.d0) view.getTag()).H : null;
            if (oaVar == null) {
                SnsMethodCalculate.markEndTimeMs("intAdClickActionStateChangeListener", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            } else {
                au3.k kVar = oaVar.B;
                if (kVar == null) {
                    m2.e("MicroMsg.TimelineClickListener", "intAdClickActionStateChangeListener, but snsAdCardActionBtnCtrl mClickStateChangeListener is null", null);
                    SnsMethodCalculate.markEndTimeMs("intAdClickActionStateChangeListener", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
                } else {
                    au3.n nVar = iVar.f159802j;
                    if (nVar != null) {
                        nVar.w(kVar);
                    }
                    SnsMethodCalculate.markEndTimeMs("intAdClickActionStateChangeListener", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public static /* synthetic */ int o(i iVar) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        int i16 = iVar.f159793a;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        return i16;
    }

    public static /* synthetic */ ly3.y p(i iVar) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        ly3.y yVar = iVar.f159796d;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        return yVar;
    }

    public static /* synthetic */ ky3.j q(i iVar) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        ky3.j jVar = iVar.f159798f;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        return jVar;
    }

    public static /* synthetic */ ly3.w r(i iVar) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        ly3.w wVar = iVar.f159797e;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        return wVar;
    }

    public static /* synthetic */ Activity s(i iVar) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        Activity activity = iVar.f159794b;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        return activity;
    }

    public static /* synthetic */ ky3.i t(i iVar) {
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        ky3.i iVar2 = iVar.f159799g;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        return iVar2;
    }

    public static /* synthetic */ ADInfo u(i iVar, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        ADInfo aDInfoX = iVar.x(snsInfo);
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        return aDInfoX;
    }

    public static boolean z(String str, String str2, String str3, SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("jumpWeApp", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        try {
            if (!x8.K0(str)) {
                ADInfo atAdInfo = i16 == 2 ? snsInfo.getAtAdInfo() : snsInfo.getAdInfo();
                if (atAdInfo == null) {
                    m2.e("MicroMsg.TimelineClickListener", "jumpWeApp adInfo==null", null);
                    SnsMethodCalculate.markEndTimeMs("jumpWeApp", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
                    return false;
                }
                pw3.x0.r0(str, pw3.l0.c(str2, atAdInfo.addClickTimeToWeAppPath), str3, snsInfo.getAid(), snsInfo.getTraceid(), pw3.x0.t0(snsInfo.field_snsId) + ":" + atAdInfo.uxInfo + ":" + l4.lb() + ":" + System.currentTimeMillis(), atAdInfo.uxInfo, i16 == 0 ? 1045 : 1046);
                SnsMethodCalculate.markEndTimeMs("jumpWeApp", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
                return true;
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.TimelineClickListener", "jumpWeApp exp:" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("jumpWeApp", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        return false;
    }

    public abstract void A(View view);

    public abstract void B(View view);

    public abstract void C();

    public abstract void D(View view);

    public abstract void E(View view);

    public abstract void F(Object obj);

    public abstract void G(View view);

    public abstract void H(View view);

    public abstract void I(View view);

    public abstract void J(View view);

    public void K(ry3.v vVar) {
        SnsMethodCalculate.markStartTimeMs("prepareDetailClickAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        L(vVar, null, null);
        SnsMethodCalculate.markEndTimeMs("prepareDetailClickAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public void L(ry3.v vVar, Bundle bundle, au3.x xVar) {
        SnsMethodCalculate.markStartTimeMs("prepareDetailClickAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        if (this.f159798f != null) {
            m2.s("MicroMsg.TimelineClickListener", "has already prepare detail click animation", null);
            SnsMethodCalculate.markEndTimeMs("prepareDetailClickAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            return;
        }
        if (V(xVar, false)) {
            SnsMethodCalculate.markEndTimeMs("prepareDetailClickAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            return;
        }
        if (vVar instanceof ry3.d0) {
            this.f159798f = new ky3.r((MMActivity) this.f159794b, vVar);
            this.f159799g = new ky3.n((MMActivity) this.f159794b, vVar);
        } else if (vVar instanceof ry3.l0) {
            N(((ry3.l0) vVar).m(), bundle);
        } else if (vVar instanceof ry3.v0) {
            this.f159798f = new ky3.h0((MMActivity) this.f159794b, vVar);
            this.f159799g = new ky3.c0((MMActivity) this.f159794b, vVar);
        } else if (vVar instanceof ry3.o0) {
            this.f159798f = new ky3.x((MMActivity) this.f159794b, vVar);
            this.f159799g = new ky3.u((MMActivity) this.f159794b, vVar);
        } else if (vVar instanceof ry3.p) {
            this.f159798f = new ky3.h((MMActivity) this.f159794b, vVar);
            this.f159799g = new ky3.d((MMActivity) this.f159794b, vVar);
        }
        SnsMethodCalculate.markEndTimeMs("prepareDetailClickAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public void M(ry3.v vVar, au3.x xVar) {
        SnsMethodCalculate.markStartTimeMs("prepareDetailClickAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        L(vVar, null, xVar);
        SnsMethodCalculate.markEndTimeMs("prepareDetailClickAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public void N(vu3.d dVar, Bundle bundle) {
        boolean z16;
        boolean z17;
        boolean z18;
        SnsMethodCalculate.markStartTimeMs("prepareFullCardAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        if (this.f159796d != null) {
            m2.s("MicroMsg.TimelineClickListener", "preapre FullCardAnim, timelineClickAnimation!=null", null);
            SnsMethodCalculate.markEndTimeMs("prepareFullCardAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            return;
        }
        boolean z19 = false;
        if (bundle != null) {
            z17 = bundle.getBoolean("ad_no_click_anim", false);
            z18 = bundle.getBoolean("ad_no_back_anim", false);
            boolean z26 = bundle.getBoolean("isSimpleTwistAnim", false);
            z16 = bundle.getBoolean("isTwistClockwise", false);
            z19 = z26;
        } else {
            z16 = false;
            z17 = false;
            z18 = false;
        }
        if (z19) {
            this.f159796d = new ly3.v0((MMActivity) this.f159794b, dVar, z16);
        } else if (!z17) {
            this.f159796d = new ly3.s0((MMActivity) this.f159794b, dVar);
        }
        if (!z18) {
            this.f159797e = new ly3.n0((MMActivity) this.f159794b, dVar);
        }
        dVar.T.f386202b = true;
        SnsMethodCalculate.markEndTimeMs("prepareFullCardAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public void O(BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("prepareTimelineAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        P(baseViewHolder, null, null);
        SnsMethodCalculate.markEndTimeMs("prepareTimelineAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public void P(BaseTimeLineItem.BaseViewHolder baseViewHolder, Bundle bundle, au3.x xVar) {
        SnsMethodCalculate.markStartTimeMs("prepareTimelineAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        if (this.f159796d != null) {
            m2.s("MicroMsg.TimelineClickListener", "has already prepare click animation", null);
            SnsMethodCalculate.markEndTimeMs("prepareTimelineAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            return;
        }
        if (V(xVar, false)) {
            SnsMethodCalculate.markEndTimeMs("prepareTimelineAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            return;
        }
        if (baseViewHolder instanceof com.tencent.mm.plugin.sns.ui.item.m) {
            this.f159796d = new ly3.i0((MMActivity) this.f159794b, baseViewHolder);
            this.f159797e = new ly3.d0((MMActivity) this.f159794b, baseViewHolder);
            ((com.tencent.mm.plugin.sns.ui.item.m) baseViewHolder).f159459a1 = true;
        } else if (baseViewHolder instanceof com.tencent.mm.plugin.sns.ui.item.a0) {
            N(((com.tencent.mm.plugin.sns.ui.item.a0) baseViewHolder).H0, bundle);
        } else if (baseViewHolder instanceof com.tencent.mm.plugin.sns.ui.item.r0) {
            this.f159796d = new n1((MMActivity) this.f159794b, baseViewHolder);
            this.f159797e = new i1((MMActivity) this.f159794b, baseViewHolder);
        } else if (baseViewHolder instanceof su3.d) {
            this.f159796d = new ly3.d1((MMActivity) this.f159794b, baseViewHolder);
            this.f159797e = new ly3.z0((MMActivity) this.f159794b, baseViewHolder);
        } else if (baseViewHolder instanceof uu3.p0) {
            this.f159796d = new ly3.v((MMActivity) this.f159794b, baseViewHolder);
            this.f159797e = new ly3.q((MMActivity) this.f159794b, baseViewHolder);
        }
        SnsMethodCalculate.markEndTimeMs("prepareTimelineAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public void Q(BaseTimeLineItem.BaseViewHolder baseViewHolder, au3.x xVar) {
        SnsMethodCalculate.markStartTimeMs("prepareTimelineAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        P(baseViewHolder, null, xVar);
        SnsMethodCalculate.markEndTimeMs("prepareTimelineAnimation", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public final void S(View view, SnsInfo snsInfo, int i16, au3.x xVar) {
        au3.n nVar;
        SnsMethodCalculate.markStartTimeMs("selectCardActionJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        AdClickActionInfo adClickActionInfo = null;
        if (snsInfo == null) {
            m2.e("MicroMsg.TimelineClickListener", "snsInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("selectCardActionJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            return;
        }
        com.tencent.mm.plugin.sns.storage.o adSelectInfo = snsInfo.getAdXml().getAdSelectInfo();
        if (adSelectInfo == null || (nVar = this.f159802j) == null) {
            m2.e("MicroMsg.TimelineClickListener", "adSelectInfo or adClickActionHandler is null", null);
            SnsMethodCalculate.markEndTimeMs("selectCardActionJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            return;
        }
        if (i16 == 1001) {
            adClickActionInfo = adSelectInfo.adSelectCardClickInfoLeft;
        } else if (i16 == 1002) {
            adClickActionInfo = adSelectInfo.adSelectCardClickInfoRight;
        }
        if (adClickActionInfo != null) {
            nVar.o(adClickActionInfo, snsInfo);
            this.f159802j.x(xVar);
            V(xVar, snsInfo.getAdXml().forbiddenCustomAnimation);
            this.f159802j.k(view);
        }
        SnsMethodCalculate.markEndTimeMs("selectCardActionJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public final void T(View view, SnsInfo snsInfo, int i16, String str, boolean z16, int i17, int[] iArr, int i18, int i19) {
        k4 k4Var = this.f159795c;
        Activity activity = this.f159794b;
        SnsMethodCalculate.markStartTimeMs("selectCardBtnJumpCanvas", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        try {
            au3.x xVarJ = au3.x.j(view);
            if (view.getTag() instanceof BaseTimeLineItem.BaseViewHolder) {
                Q((BaseTimeLineItem.BaseViewHolder) view.getTag(), xVarJ);
            } else if (view.getTag() instanceof ry3.v) {
                M((ry3.v) view.getTag(), xVarJ);
            }
            String strA = mx3.z0.a(snsInfo);
            if (!x8.K0(strA)) {
                snsInfo.getAdSnsInfo().field_adxml = strA;
            }
            int i26 = this.f159793a;
            SnsAdClick snsAdClick = new SnsAdClick(i26, i26 == 0 ? 1 : 2, snsInfo.field_snsId, i16, z16 ? 22 : 21);
            pw3.l0.e(snsAdClick, this.f159800h, snsInfo, i16);
            pw3.x0.x0(snsAdClick);
            Intent intent = new Intent();
            intent.putExtra("img_gallery_left", iArr[0]);
            intent.putExtra("img_gallery_top", iArr[1]);
            intent.putExtra("img_gallery_width", i18);
            intent.putExtra("img_gallery_height", i19);
            intent.putExtra("sns_landing_pages_share_sns_id", snsInfo.getSnsId());
            intent.putExtra("sns_landing_pages_rawSnsId", snsInfo.getTimeLine().Id);
            intent.putExtra("sns_landing_pages_ux_info", snsInfo.getUxinfo());
            if (i17 == 2) {
                intent.putExtra("sns_landing_pages_aid", snsInfo.getAid());
                intent.putExtra("sns_landing_pages_traceid", snsInfo.getTraceid());
            } else if (i17 == 1) {
                intent.putExtra("sns_landing_is_native_sight_ad", true);
            }
            TimeLineObject timeLine = snsInfo.getTimeLine();
            if (timeLine != null) {
                LinkedList linkedList = timeLine.ContentObj.f408750h;
                if (linkedList.size() > 0) {
                    intent.putExtra("sns_landing_pages_share_thumb_url", ((q84) linkedList.get(0)).f408104i);
                }
            }
            fs3.g.b(activity, intent, str);
            int i27 = this.f159793a;
            intent.putExtra("sns_landig_pages_from_source", i27 == 2 ? 16 : i27 == 1 ? 2 : 1);
            intent.putExtra("sns_landing_pages_xml", str);
            intent.putExtra("sns_landing_pages_rec_src", snsInfo.getAdRecSrc());
            intent.putExtra("sns_landing_pages_xml_prefix", gl.m.COL_ADXML);
            intent.putExtra("sns_landing_pages_need_enter_and_exit_animation", true);
            intent.putExtra("sns_landing_page_start_time", System.currentTimeMillis());
            au3.x.f(intent, xVarJ, false);
            Activity activity2 = this.f159794b;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener", "selectCardBtnJumpCanvas", "(Landroid/view/View;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;ILjava/lang/String;ZI[III)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity2, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener", "selectCardBtnJumpCanvas", "(Landroid/view/View;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;ILjava/lang/String;ZI[III)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            if (xVarJ == null || xVarJ.l() == 0 || au3.x.g(xVarJ)) {
                activity.overridePendingTransition(0, 0);
            }
            if (i17 == 2 && rw.K(k4Var)) {
                k4Var.a().v(snsInfo);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.TimelineClickListener", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("selectCardBtnJumpCanvas", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public void U(mt3.a1 a1Var) {
        SnsMethodCalculate.markStartTimeMs("setSnsAdStatic", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        this.f159800h = a1Var;
        c cVar = this.f159803k;
        if (cVar != null) {
            cVar.getClass();
            SnsMethodCalculate.markStartTimeMs("setSnsAdStatic", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            cVar.f159756o = a1Var;
            SnsMethodCalculate.markEndTimeMs("setSnsAdStatic", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        }
        SnsMethodCalculate.markStartTimeMs("initActionHandler", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        this.f159802j = new au3.n(this.f159794b, this.f159793a, this.f159800h, null, null);
        SnsMethodCalculate.markEndTimeMs("initActionHandler", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        SnsMethodCalculate.markEndTimeMs("setSnsAdStatic", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public boolean V(au3.x xVar, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("trySetJumpAnim", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        if (xVar != null) {
            if (xVar.l() == 1 || xVar.l() == 2 || z16) {
                SnsMethodCalculate.markEndTimeMs("trySetJumpAnim", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
                return true;
            }
            if (xVar.l() == 3) {
                if (this.f159793a == 0) {
                    this.f159796d = new ly3.l((MMActivity) this.f159794b, xVar);
                    this.f159797e = new ly3.f((MMActivity) this.f159794b, xVar);
                } else {
                    ly3.l lVar = new ly3.l((MMActivity) this.f159794b, xVar);
                    SnsMethodCalculate.markStartTimeMs("toDetailClickAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation");
                    ly3.k kVar = new ly3.k(lVar);
                    SnsMethodCalculate.markEndTimeMs("toDetailClickAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation");
                    this.f159798f = kVar;
                    ly3.f fVar = new ly3.f((MMActivity) this.f159794b, xVar);
                    SnsMethodCalculate.markStartTimeMs("toDetailBackAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation");
                    ly3.e eVar = new ly3.e(fVar);
                    SnsMethodCalculate.markEndTimeMs("toDetailBackAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation");
                    this.f159799g = eVar;
                }
                SnsMethodCalculate.markEndTimeMs("trySetJumpAnim", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("trySetJumpAnim", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        return false;
    }

    public void v(Intent intent) {
        SnsMethodCalculate.markStartTimeMs("appendAdGetA8KeySceneExtra", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        if (this.f159793a == 0) {
            pw3.x0.a(intent, 81);
        } else {
            pw3.x0.a(intent, 82);
        }
        SnsMethodCalculate.markEndTimeMs("appendAdGetA8KeySceneExtra", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }

    public final boolean w(SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("checkSelectCardActionJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        AdClickActionInfo adClickActionInfo = null;
        if (snsInfo == null) {
            m2.e("MicroMsg.TimelineClickListener", "snsInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("checkSelectCardActionJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            return false;
        }
        com.tencent.mm.plugin.sns.storage.o adSelectInfo = snsInfo.getAdXml().getAdSelectInfo();
        if (adSelectInfo == null || this.f159802j == null) {
            m2.e("MicroMsg.TimelineClickListener", "adSelectInfo or adClickActionHandler is null", null);
            SnsMethodCalculate.markEndTimeMs("checkSelectCardActionJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            return false;
        }
        if (i16 == 1001) {
            adClickActionInfo = adSelectInfo.adSelectCardClickInfoLeft;
        } else if (i16 == 1002) {
            adClickActionInfo = adSelectInfo.adSelectCardClickInfoRight;
        }
        boolean z16 = adClickActionInfo != null;
        SnsMethodCalculate.markEndTimeMs("checkSelectCardActionJump", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        return z16;
    }

    public final ADInfo x(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        if (snsInfo == null) {
            m2.e("MicroMsg.TimelineClickListener", "getAdInfo, snsInfo==null", null);
            SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            return null;
        }
        if (this.f159793a == 2) {
            ADInfo atAdInfo = snsInfo.getAtAdInfo();
            SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            return atAdInfo;
        }
        ADInfo adInfo = snsInfo.getAdInfo();
        SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        return adInfo;
    }

    public final void y(View view, View view2, au3.x xVar) {
        SnsMethodCalculate.markStartTimeMs("initCardAnimPrepareListener", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        if (view == null) {
            m2.e("MicroMsg.TimelineClickListener", "initCardAnimPrepareListener, but clicked view is null", null);
            SnsMethodCalculate.markEndTimeMs("initCardAnimPrepareListener", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            return;
        }
        g0 g0Var = new g0(this, view.getTag(), xVar, view2);
        au3.n nVar = this.f159802j;
        if (nVar != null) {
            SnsMethodCalculate.markStartTimeMs("setCardAnimPrepareListener", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            nVar.f9344l = g0Var;
            SnsMethodCalculate.markEndTimeMs("setCardAnimPrepareListener", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        }
        SnsMethodCalculate.markEndTimeMs("initCardAnimPrepareListener", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
    }
}

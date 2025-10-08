package qb2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.ResultReceiver;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedLiveLifeEvent;
import com.tencent.mm.plugin.finder.live.viewmodel.data.business.LiveAnchorSlice;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.coroutines.Continuation;
import wq4.a02;
import wq4.al2;
import wq4.bf1;
import wq4.bo2;
import wq4.ej1;
import wq4.gb1;
import wq4.hz1;
import wq4.jo1;
import wq4.jp1;
import wq4.k91;
import wq4.k92;
import wq4.ky2;
import wq4.l35;
import wq4.ly2;
import wq4.ms0;
import wq4.my2;
import wq4.na4;
import wq4.ox2;
import wq4.sb1;
import wq4.th1;
import wq4.uh1;
import wq4.v61;
import wq4.wj3;
import wq4.xa1;
import wq4.z50;
import wq4.zk1;
import y62.dg;
import y62.sg;

/* loaded from: classes3.dex */
public final class e4 implements dd {

    /* renamed from: g */
    public static final n0 f334289g = new n0(null);

    /* renamed from: a */
    public final WeakReference f334290a;

    /* renamed from: b */
    public final tb2.e f334291b;

    /* renamed from: c */
    public final al2 f334292c;

    /* renamed from: d */
    public final String f334293d;

    /* renamed from: e */
    public final ArrayList f334294e;

    /* renamed from: f */
    public final oh5.g f334295f;

    public e4(WeakReference weakReference, tb2.e buContext, al2 al2Var) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        this.f334290a = weakReference;
        this.f334291b = buContext;
        this.f334292c = al2Var;
        this.f334293d = "FinderLiveAssistant_" + hashCode() + '_' + buContext.hashCode();
        this.f334294e = new ArrayList();
        this.f334295f = oh5.h.a(y2.f335150d);
    }

    public static final Object j(e4 e4Var, int i16, Continuation continuation) {
        e4Var.getClass();
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        bv4.m mVarC = bv4.n0.c(s00.x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        s00.x0.g9((s00.x0) mVarC, ((zd2.x0) e4Var.l(zd2.x0.class)).f444317q.getLong(0), true, null, new v2(e4Var, nVar), i16, null, null, null, com.tencent.mm.plugin.appbrand.jsapi.la.CTRL_INDEX, null);
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public void A(int i16, di5.r rVar) {
        ma5.g gVarJ = new rb2.j2(g32.i4.f235504a.a(3603), ((zd2.x0) l(zd2.x0.class)).f444317q.getLong(0), np2.c.f(this.f334292c), ((zd2.x0) l(zd2.x0.class)).f444313m, 2, null, 0, null, null, 0, ((zd2.x0) l(zd2.x0.class)).B, 768, null).j();
        if (J() != null && (J() instanceof MMActivity)) {
            Context contextJ = J();
            kotlin.jvm.internal.o.e(contextJ, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) contextJ);
        }
        gVarJ.K(new c1(rVar, this));
    }

    public void B(byte[] bArr, byte[] bArr2, rb2.f0 f0Var) {
        new rb2.g0(g32.i4.f235504a.a(6845), np2.c.f(this.f334292c), bArr, bArr2, ((zd2.x0) l(zd2.x0.class)).f444314n, f0Var).j();
    }

    public void C(Context context, long j16, int i16, di5.u uVar) {
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        long jC = nt0.kc.c();
        p0Var.f434217q.put(Long.valueOf(j16), Long.valueOf(jC));
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "LiveKeyReport1# putEnterSessionId liveId:" + ah0.v.t(j16) + ", enterSessionId:" + jC, null);
        ah0.v.N(this.f334293d, new h1(this, j16, context, i16, uVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object D(int r33, int r34, kotlin.coroutines.Continuation r35) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.e4.D(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object E(int r31, int r32, int r33, kotlin.coroutines.Continuation r34) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.e4.E(int, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void F(android.content.Context r36, long r37, long r39, java.lang.String r41, int r42, int r43, qb2.g r44, java.lang.String r45, int r46, com.tencent.mm.protobuf.g r47, java.util.List r48, java.lang.String r49, java.lang.String r50, java.lang.String r51, byte[] r52, com.tencent.mm.plugin.finder.live.plugin.tn r53) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.e4.F(android.content.Context, long, long, java.lang.String, int, int, qb2.g, java.lang.String, int, com.tencent.mm.protobuf.g, java.util.List, java.lang.String, java.lang.String, java.lang.String, byte[], com.tencent.mm.plugin.finder.live.plugin.tn):void");
    }

    public void G(Context context, long j16, String username, Long l16, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        ((zd2.v0) l(zd2.v0.class)).E1 = false;
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) ((pp2.k9) zVar.a((AppCompatActivity) context).c(pp2.k9.class))).J3();
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        FinderObject finderObject = ((zd2.v0) l(zd2.v0.class)).f444180m;
        if (finderObject != null) {
            finderObject.setSessionBuffer(((zd2.x0) l(zd2.x0.class)).f444322v);
        } else {
            finderObject = null;
        }
        ((dz0.d2) paVar).Hb(context, al2VarJ3, j16, username, l16, i16, finderObject);
    }

    public a02 H(long j16) {
        return md2.k4.f304092a.U(J(), j16, this.f334293d);
    }

    public final al2 I() {
        al2 al2Var = new al2();
        Context contextJ = J();
        if (contextJ == null) {
            return al2Var;
        }
        d05.z zVar = d05.z.f207384a;
        if (contextJ instanceof AppCompatActivity) {
            return ((jz) ((pp2.k9) zVar.a((AppCompatActivity) contextJ).c(pp2.k9.class))).J3();
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final Context J() {
        WeakReference weakReference = this.f334290a;
        if (weakReference != null) {
            return (Context) weakReference.get();
        }
        return null;
    }

    public void K(String lotteryId, com.tencent.mm.protobuf.g gVar, rb2.r0 r0Var) {
        int i16;
        String strF;
        kotlin.jvm.internal.o.g(lotteryId, "lotteryId");
        if (md2.k4.f304092a.A1()) {
            strF = np2.c.f(this.f334292c);
            i16 = 1;
        } else {
            i16 = 2;
            strF = "";
        }
        jp1 jp1Var = ((zd2.x0) l(zd2.x0.class)).f444317q;
        if (jp1Var != null) {
            ma5.g gVarJ = new rb2.s0(i16, strF, jp1Var.getLong(0), ((zd2.x0) l(zd2.x0.class)).f444313m, ((zd2.x0) l(zd2.x0.class)).f444314n, ((zd2.x0) l(zd2.x0.class)).f444321u, lotteryId, gVar, null).j();
            if (J() != null && (J() instanceof MMActivity)) {
                Context contextJ = J();
                kotlin.jvm.internal.o.e(contextJ, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                gVarJ.m((MMActivity) contextJ);
            }
            gVarJ.K(new x1(r0Var, this));
        }
    }

    public void L(long j16, byte[] bArr, String str, long j17, int i16, List songInfoList, rb2.d0 callback) {
        kotlin.jvm.internal.o.g(songInfoList, "songInfoList");
        kotlin.jvm.internal.o.g(callback, "callback");
        ma5.g gVarJ = new rb2.e0(j16, bArr, str, j17, i16, songInfoList, null).j();
        gVarJ.K(new z1(callback));
        if (J() == null || !(J() instanceof MMActivity)) {
            return;
        }
        Context contextJ = J();
        kotlin.jvm.internal.o.e(contextJ, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarJ.m((MMActivity) contextJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object M(android.content.Context r17, tb2.e r18, java.lang.String r19, wq4.gw1 r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.e4.M(android.content.Context, tb2.e, java.lang.String, wq4.gw1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void N(MMActivity activity, long j16, long j17, String anchorUsername, byte[] bArr, String str, int i16, String str2, di5.l lVar) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(anchorUsername, "anchorUsername");
        ma5.g gVarJ = new rb2.y0(j16, j17, anchorUsername, bArr, md2.k4.f304092a.A1() ? !((zd2.c6) l(zd2.c6.class)).f443646g ? 2 : 1 : 0, np2.c.e(activity), ((zd2.v0) l(zd2.v0.class)).E3, str, null, i16, ((jz) ((pp2.k9) d05.z.f207384a.a(activity).c(pp2.k9.class))).J3(), str2, 256, null).j();
        gVarJ.K(new c2(lVar, str, this));
        gVarJ.m(activity);
    }

    public void O(String str, long j16, rb2.u callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        ma5.g gVarJ = new rb2.v(str, j16, callback).j();
        if (J() == null || !(J() instanceof MMActivity)) {
            return;
        }
        Context contextJ = J();
        kotlin.jvm.internal.o.e(contextJ, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarJ.m((MMActivity) contextJ);
    }

    public void P(long j16, di5.p pVar) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f334293d, "[WeCoin] getWeCoinBalance: requestId:" + j16, null);
        ma5.g gVarJ = new zk1().d().j();
        gVarJ.K(new d2(this, pVar, j16));
        if (J() == null || !(J() instanceof MMActivity)) {
            return;
        }
        Context contextJ = J();
        kotlin.jvm.internal.o.e(contextJ, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarJ.m((MMActivity) contextJ);
    }

    public long Q() {
        xd2.j jVar = ((zd2.q5) l(zd2.q5.class)).f444025m;
        StringBuilder sb6 = new StringBuilder("[WeCoin] getWeCoinBalanceFromCache, balance = ");
        sb6.append(jVar != null ? Long.valueOf(jVar.f422670a) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f334293d, sb6.toString(), null);
        if (jVar != null) {
            return jVar.f422670a;
        }
        return 0L;
    }

    public void R(Activity context) {
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = new Intent();
        String strFa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).fa();
        if (strFa == null) {
            strFa = "";
        }
        intent.putExtra("key_live_anchor_type", com.tencent.mm.sdk.platformtools.x8.D0(((zd2.x0) l(zd2.x0.class)).f444316p.f411178n, ((zd2.v0) l(zd2.v0.class)).k5()) ? 1 : 2);
        intent.putExtra("key_live_id", ah0.v.t(((zd2.x0) l(zd2.x0.class)).f444317q.getLong(0)));
        intent.putExtra("key_live_attach", ((zd2.v0) l(zd2.v0.class)).U3.f422783b);
        intent.putExtra("key_from", 3);
        intent.putExtra("key_session_id", strFa);
        String str = (String) ph5.n0.X(((zd2.v0) l(zd2.v0.class)).U3.f422782a);
        if (str != null) {
            intent.putExtra("key_finder_live_username", str);
        }
        ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).ya();
        oq4.l.j(context, "luckymoney", ".ui.LuckyMoneyNewPrepareUI", intent, null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f334293d, "goPrepareLuckyMoney liveId:" + ((zd2.x0) l(zd2.x0.class)).f444317q.getLong(0) + ", luckyMoneyData:" + ((zd2.v0) l(zd2.v0.class)).U3 + ", sessionId:" + strFa, null);
    }

    public void S(Activity context, hz1 luckyMoneySendInfo, ResultReceiver resultReceiver, di5.l lVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(luckyMoneySendInfo, "luckyMoneySendInfo");
        String str = "goReceiveLuckyMoney hashCode: " + ((zd2.v0) l(zd2.v0.class)).hashCode() + " visitorRole:" + ((zd2.v0) l(zd2.v0.class)).x4().getInteger(2);
        String str2 = this.f334293d;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        Bundle bundle = new Bundle();
        if (((zd2.v0) l(zd2.v0.class)).x4().getInteger(2) == 3 && !md2.k4.f304092a.A1()) {
            if (lVar != null) {
                lVar.invoke(1);
            }
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            y00.w0.Yd((y00.w0) mVarC, yc2.l4.f434092o, yc2.k4.f434067e, true, 0, 8, null);
            return;
        }
        if (((zd2.v0) l(zd2.v0.class)).x4().getInteger(2) == 2 && !md2.k4.f304092a.A1()) {
            if (lVar != null) {
                lVar.invoke(2);
            }
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            y00.w0.Yd((y00.w0) mVarC2, yc2.l4.f434092o, yc2.k4.f434067e, true, 0, 8, null);
            return;
        }
        String string = (((zd2.v0) l(zd2.v0.class)).x4().getInteger(2) == 1 || md2.k4.f304092a.A1()) ? null : context.getResources().getString(R.string.e2f);
        String strFa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).fa();
        if (strFa == null) {
            strFa = "";
        }
        rn0.q qVarU = rn0.q.u(luckyMoneySendInfo.getString(5));
        bundle.putInt("key_live_anchor_type", com.tencent.mm.sdk.platformtools.x8.K0(luckyMoneySendInfo.getString(4)) ? 1 : 2);
        bundle.putString("key_live_error_msg", string);
        bundle.putString("key_live_id", ah0.v.t(((zd2.x0) l(zd2.x0.class)).f444317q.getLong(0)));
        bundle.putString("key_live_attach", ((zd2.v0) l(zd2.v0.class)).U3.f422783b);
        bundle.putInt("key_from", 3);
        bundle.putString("key_session_id", strFa);
        bundle.putString("key_username", ((zd2.v0) l(zd2.v0.class)).f444185n);
        bundle.putParcelable("key_open_result_receiver", resultReceiver == null ? new ResultReceiver(com.tencent.mm.sdk.platformtools.q3.createFreeHandler(Looper.getMainLooper())) : resultReceiver);
        zd2.x0 x0Var = (zd2.x0) nc.f334681a.i(zd2.x0.class);
        bundle.putString("key_live_session_buff", x0Var != null ? x0Var.f444322v : null);
        bundle.putLong("key_live_start_time", ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434204d);
        bundle.putString("key_live_feed_id", ah0.v.t(((zd2.x0) l(zd2.x0.class)).f444313m));
        bundle.putLong("key_live_enter_session_id", ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434214p);
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        p0Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = p0Var.f434204d;
        bundle.putLong("key_live_now_live_time", jCurrentTimeMillis > j16 ? jCurrentTimeMillis - j16 : 0L);
        ((com.tencent.mm.feature.wxpay.j) ((gc0.n) bv4.n0.c(gc0.n.class))).getClass();
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).getClass();
        Intent intent = new Intent();
        intent.putExtras(bundle);
        intent.putExtra("key_way", 0);
        intent.putExtra("key_native_url", qVarU.f347465p1);
        intent.putExtra("scene_id", Integer.parseInt(qVarU.f347461o1));
        intent.putExtra("key_invalidtime", qVarU.L0);
        rn0.c cVar = (rn0.c) qVarU.x(rn0.c.class);
        rn0.j jVar = (rn0.j) qVarU.x(rn0.j.class);
        intent.putExtra("key_exclusive_username", cVar.f347228n);
        intent.putExtra("key_cropname", cVar.f347218d);
        intent.putExtra("key_receive_envelope_url", cVar.f347223i);
        intent.putExtra("key_receive_envelope_md5", cVar.f347224j);
        intent.putExtra("key_receive_envelope_widget_url", cVar.f347229o);
        intent.putExtra("key_receive_envelope_widget_md5", cVar.f347230p);
        intent.putExtra("key_receive_envelope_dynamic_url", cVar.f347240z);
        intent.putExtra("key_receive_envelope_dynamic_md5", cVar.A);
        intent.putExtra("key_receive_envelope_dynamic_type", cVar.B);
        intent.putExtra("key_detail_envelope_dynamic_url", cVar.C);
        intent.putExtra("key_detail_envelope_dynamic_md5", cVar.D);
        intent.putExtra("key_receive_envelope_atmosphere_dynamic_url", cVar.F);
        intent.putExtra("key_detail_envelope_atmosphere_dynamic_url", cVar.G);
        intent.putExtra("key_detail_envelope_url", cVar.f347225k);
        intent.putExtra("key_detail_envelope_md5", cVar.f347226l);
        intent.putExtra("key_about_url", jVar.f347319j);
        intent.putExtra("key_packet_id", jVar.f347320k);
        intent.putExtra("key_receive_envelope_widget_status_flag", cVar.f347235u);
        intent.putExtra("key_receive_envelope_fission_info", cVar.f347236v);
        intent.putExtra("key_packet_source", jVar.f347321l);
        intent.putExtra("key_has_story", jVar.f347324o);
        intent.putExtra("key_material_flag", jVar.f347325p);
        if (((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).sa()) {
            oq4.l.j(context, "luckymoney", ".ui.LuckyMoneyNewReceiveUI", intent, null);
        } else {
            oq4.l.j(context, "luckymoney", ".ui.LuckyMoneyNotHookReceiveUI", intent, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j(str2, "goReceiveLuckyMoney liveId:" + ((zd2.x0) l(zd2.x0.class)).f444317q.getLong(0) + ", clientBuff:" + ((zd2.v0) l(zd2.v0.class)).U3.f422783b + ", sessionId:" + strFa + ", anchorUsername:" + ((zd2.v0) l(zd2.v0.class)).f444185n + ", appMsgContent:" + qVarU, null);
        if (lVar != null) {
            lVar.invoke(0);
        }
    }

    public void T(Context context, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        Activity activity = context instanceof Activity ? (Activity) context : null;
        Intent intent = new Intent();
        ((i70.e) oVar).getClass();
        com.tencent.mm.pluginsdk.ui.tools.g7.c(activity, i16, 1, 30, 1, false, intent);
    }

    public void U(Context context, Intent intent, Integer num) {
        kotlin.jvm.internal.o.g(context, "context");
        ((zd2.v0) l(zd2.v0.class)).E1 = false;
        if (intent == null) {
            return;
        }
        if (num != null) {
            oq4.l.n(context, "webview", ".ui.tools.WebViewUI", intent, num.intValue());
        } else {
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        }
    }

    public void V(MMActivity activity, String stockId, int i16, int i17, long j16, di5.s sVar) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(stockId, "stockId");
        new rb2.a1(((zd2.x0) l(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) l(zd2.x0.class)).f444313m, ((zd2.v0) l(zd2.v0.class)).f444185n, stockId, i16, i17, j16, new i2(sVar)).j().m(activity);
    }

    public void W(MMActivity activity, long j16, long j17, String audienceUsername, ms0 finderCmdItem, di5.q qVar) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(audienceUsername, "audienceUsername");
        kotlin.jvm.internal.o.g(finderCmdItem, "finderCmdItem");
        new rb2.i1(j16, j17, audienceUsername, finderCmdItem, new k2(qVar, finderCmdItem, this)).j().m(activity);
    }

    public void X(Bundle bundle, Object obj, String keyUsername) {
        kotlin.jvm.internal.o.g(keyUsername, "keyUsername");
        Bundle bundle2 = obj instanceof Bundle ? (Bundle) obj : null;
        if (bundle2 != null) {
            String string = bundle2.getString(keyUsername);
            if (!(string == null || string.length() == 0)) {
                d4.k(d4.f334257a, J(), this.f334291b, false, string, this.f334292c, false, null, 96, null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j(this.f334293d, "onPostGoToVisitorProfileResult finderUsername:" + string, null);
        }
    }

    public void Y(int i16, int i17, rb2.j1 j1Var) {
        vh0.p pVar;
        boolean z16 = false;
        ma5.g gVarJ = new rb2.k1(((zd2.x0) l(zd2.x0.class)).f444317q.getLong(0), np2.c.f(this.f334292c), ((zd2.x0) l(zd2.x0.class)).f444313m, 0, i16, i17, j1Var).j();
        if (i17 == 1 || J() == null || !(J() instanceof MMActivity)) {
            return;
        }
        nc ncVar = nc.f334681a;
        ei0.v0 v0Var = nc.f334685c;
        if (v0Var != null && (pVar = v0Var.D) != null && !pVar.f()) {
            z16 = true;
        }
        if (z16) {
            Context contextJ = J();
            kotlin.jvm.internal.o.e(contextJ, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) contextJ);
        }
    }

    public final void Z() {
        tb2.e eVar = this.f334291b;
        ArrayList arrayList = ((zd2.v0) eVar.a(zd2.v0.class)).Z3;
        if (arrayList.isEmpty()) {
            return;
        }
        ma5.g gVarJ = new rb2.f1(((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) eVar.a(zd2.x0.class)).f444313m, 1, rb2.f1.f343955u.a(arrayList)).j();
        gVarJ.K(new l2(this));
        if (J() != null && (J() instanceof MMActivity)) {
            Context contextJ = J();
            kotlin.jvm.internal.o.e(contextJ, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) contextJ);
        }
        ((zd2.v0) eVar.a(zd2.v0.class)).Z3.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a0(tb2.e r17, java.lang.String r18, wq4.xa1 r19, wq4.th1 r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.e4.a0(tb2.e, java.lang.String, wq4.xa1, wq4.th1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b0(int i16) {
        com.tencent.mm.plugin.finder.assist.p0 p0Var = com.tencent.mm.plugin.finder.assist.p0.f96971a;
        tb2.e eVar = this.f334291b;
        p0Var.e("joinlive", i16, eVar);
        ((zd2.v0) eVar.a(zd2.v0.class)).K3("joinlive", i16);
        ((zd2.v0) eVar.a(zd2.v0.class)).G3("joinlive", i16);
        ((zd2.v0) eVar.a(zd2.v0.class)).J3("joinlive", i16);
        ((zd2.v0) l(zd2.v0.class)).G1 = i16;
        ((qe2.z2) l(qe2.z2.class)).T3();
    }

    /* JADX WARN: Removed duplicated region for block: B:421:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x06ec  */
    /* JADX WARN: Removed duplicated region for block: B:629:0x07ff  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x0838  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x086a  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x0897  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x08c2  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x08ee  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x0982  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x099b  */
    /* JADX WARN: Removed duplicated region for block: B:675:0x09c2  */
    /* JADX WARN: Removed duplicated region for block: B:678:0x09de  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x09e5  */
    /* JADX WARN: Removed duplicated region for block: B:687:0x0a48  */
    /* JADX WARN: Removed duplicated region for block: B:690:0x0a63  */
    /* JADX WARN: Removed duplicated region for block: B:691:0x0a6c  */
    /* JADX WARN: Removed duplicated region for block: B:694:0x0aae  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x0b62  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x0b7f  */
    /* JADX WARN: Removed duplicated region for block: B:716:0x0b86  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x0c43  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x0c89  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x0cd7  */
    /* JADX WARN: Removed duplicated region for block: B:752:0x0d2e  */
    /* JADX WARN: Removed duplicated region for block: B:753:0x0d36  */
    /* JADX WARN: Removed duplicated region for block: B:756:0x0d40  */
    /* JADX WARN: Removed duplicated region for block: B:757:0x0d5a  */
    /* JADX WARN: Removed duplicated region for block: B:760:0x0da3  */
    /* JADX WARN: Removed duplicated region for block: B:761:0x0da9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c0(wq4.v61 r60, int r61, di5.u r62) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 4014
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.e4.c0(wq4.v61, int, di5.u):void");
    }

    public final void d0(v61 v61Var) {
        bf1 bf1Var = (bf1) v61Var.getCustom(45);
        if (bf1Var != null) {
            tb2.e buContext = this.f334291b;
            kotlin.jvm.internal.o.g(buContext, "buContext");
            bf1Var.getString(0);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.OlympicsLiveRoomUtil", "processAudienceEventInfo joinLive, token:" + bf1Var.getString(0), null);
        }
    }

    public void e0(String str, boolean z16, pp2.xa xaVar) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f334293d, "putInBlackList username:" + str + " isBlack: " + z16, null);
        if (str != null) {
            if (!((zd2.v0) l(zd2.v0.class)).Q) {
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                k32.w.f286066e.u(str, z16, xaVar);
                return;
            }
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            k32.w wVar = k32.w.f286066e;
            String anchorUsername = ((zd2.v0) l(zd2.v0.class)).f444185n;
            wVar.getClass();
            kotlin.jvm.internal.o.g(anchorUsername, "anchorUsername");
            com.tencent.mm.sdk.platformtools.m2.j(k32.w.f286067f, "modifyLiveBlackList anchorUsername:" + anchorUsername + ", username:" + str, null);
            k92 k92Var = new k92();
            k92Var.set(3, str);
            if (z16) {
                k92Var.set(0, 1);
            } else {
                k92Var.set(0, 2);
            }
            k32.u0.b(wVar, anchorUsername, k92Var, xaVar, false, false, 24, null);
        }
    }

    public void f0(byte[] bArr, long j16, long j17, String objectNonceId, String finderUserName, int i16, int i17, i62.c0 c0Var) {
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        com.tencent.mm.sdk.platformtools.m2.j(this.f334293d, "randomLinkMic: liveId:" + j16 + ", objectId:" + j17 + ", objectNonceId:" + objectNonceId + ", finderUserName:" + finderUserName + ", opCode:" + i16, null);
        ma5.g gVarJ = new i62.d0(bArr, j16, j17, objectNonceId, finderUserName, i16, i17, c0Var).j();
        if (J() == null || !(J() instanceof MMActivity)) {
            return;
        }
        Context contextJ = J();
        kotlin.jvm.internal.o.e(contextJ, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarJ.m((MMActivity) contextJ);
    }

    public void g0(MMActivity activity, qd2.m0 product, di5.p pVar) {
        String string;
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(product, "product");
        LinkedList linkedList = new LinkedList();
        LinkedList list = product.f335606v.getList(19);
        if (list != null) {
            for (z50 z50Var : ph5.n0.T(list)) {
                if (z50Var.getInteger(2) > 0 && (string = z50Var.getString(1)) != null) {
                    linkedList.add(string);
                }
            }
        }
        if (!linkedList.isEmpty()) {
            h0(activity, linkedList, false, new r2(this, pVar));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f334293d, "empty stockIds", null);
        if (pVar != null) {
            pVar.invoke(Boolean.TRUE, null);
        }
    }

    public void h0(MMActivity activity, LinkedList stockIds, boolean z16, di5.p pVar) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(stockIds, "stockIds");
        boolean z17 = k12.b.f285577e.u1().getInteger(4) == 3;
        md2.k4.f304092a.g3(activity, true);
        new g32.v1(((zd2.x0) l(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) l(zd2.x0.class)).f444313m, ((zd2.v0) l(zd2.v0.class)).f444185n, z17 ? np2.c.e(activity) : null, com.tencent.mm.protobuf.g.b(((zd2.x0) l(zd2.x0.class)).f444314n), stockIds, new t2(activity, pVar, z16), "").j().m(activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object i0(tb2.e r12, wq4.zz1 r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.e4.i0(tb2.e, wq4.zz1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void j0(long j16, long j17, int i16, int i17, boolean z16, i62.f fVar) {
        na4 na4Var;
        ox2 ox2Var;
        ox2 ox2Var2;
        sg sgVar;
        String str;
        jo1 jo1Var;
        String string;
        com.tencent.mm.sdk.platformtools.m2.j(this.f334293d, "setAnchorStatus liveId:" + j16 + " objectId:" + j17 + " flag:" + i16 + " micSetting[" + ((zd2.d4) l(zd2.d4.class)).T.f405535d + ':' + ((zd2.d4) l(zd2.d4.class)).T.f405536e + ']', null);
        if (z16) {
            na4Var = null;
        } else {
            na4 na4Var2 = new na4();
            if (ah0.v.y(i16, TPMediaCodecProfileLevel.HEVCMainTierLevel62)) {
                ((zd2.d4) l(zd2.d4.class)).T.f405535d = 0L;
            }
            na4Var2.f405535d = ((zd2.d4) l(zd2.d4.class)).T.f405535d;
            na4Var2.f405538g = ((zd2.d4) l(zd2.d4.class)).T.f405538g;
            na4Var2.f405540i = ((zd2.d4) l(zd2.d4.class)).T.f405540i;
            na4Var = na4Var2;
        }
        bo2 bo2Var = new bo2();
        bo2Var.set(1, String.valueOf(((LiveAnchorSlice) l(LiveAnchorSlice.class)).f110595i));
        bo2Var.set(2, Integer.valueOf(((LiveAnchorSlice) l(LiveAnchorSlice.class)).f110594h));
        ae aeVar = ae.f334170a;
        bo2Var.set(3, aeVar.d());
        bo2Var.set(4, aeVar.c());
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var == null || (sgVar = (sg) k0Var.getController(sg.class)) == null || (str = ((zd2.v0) l(zd2.v0.class)).Q4) == null) {
            ox2Var = null;
        } else {
            HashMap map = sgVar.f431705w;
            dg dgVar = (dg) map.get(str);
            Integer num = dgVar != null ? dgVar.f430460a : null;
            if (num != null) {
                int iIntValue = num.intValue();
                zd2.v0 v0Var = (zd2.v0) l(zd2.v0.class);
                ox2Var = new ox2();
                ox2Var.f406867d = v0Var.f444247x2;
                ox2Var.f406868e = v0Var.f4();
                ox2Var.f406867d = iIntValue;
            } else {
                ox2Var = null;
            }
            dg dgVar2 = (dg) map.get(str);
            ly2 ly2Var = dgVar2 != null ? dgVar2.f430461b : null;
            if (ly2Var != null && ox2Var != null) {
                ky2 ky2Var = new ky2();
                LinkedList<wj3> list = ly2Var.getList(0);
                kotlin.jvm.internal.o.f(list, "getGift_teamup_info(...)");
                ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
                for (wj3 wj3Var : list) {
                    my2 my2Var = new my2();
                    jo1 jo1Var2 = (jo1) wj3Var.getCustom(0);
                    if (jo1Var2 == null || (string = jo1Var2.getString(0)) == null) {
                        string = "";
                    }
                    my2Var.f405249d = string;
                    my2Var.f405250e = wj3Var.getInteger(1);
                    arrayList.add(my2Var);
                }
                ky2Var.f403596d = new LinkedList(arrayList);
                ky2Var.f403597e = ly2Var.getBoolean(1);
                my2 my2Var2 = new my2();
                wj3 wj3Var2 = (wj3) ly2Var.getCustom(2);
                my2Var2.f405249d = (wj3Var2 == null || (jo1Var = (jo1) wj3Var2.getCustom(0)) == null) ? null : jo1Var.getString(0);
                wj3 wj3Var3 = (wj3) ly2Var.getCustom(2);
                my2Var2.f405250e = wj3Var3 != null ? wj3Var3.getInteger(1) : 0;
                ky2Var.f403598f = my2Var2;
                ox2Var.f406869f = ky2Var;
            }
        }
        String strF = np2.c.f(this.f334292c);
        if (i17 != 1) {
            ox2Var2 = null;
        } else if (((zd2.v0) l(zd2.v0.class)).p4() == null) {
            zd2.v0 v0Var2 = (zd2.v0) l(zd2.v0.class);
            ox2 ox2Var3 = new ox2();
            ox2Var3.f406867d = v0Var2.f444247x2;
            ox2Var3.f406868e = v0Var2.f4();
            ox2Var2 = ox2Var3;
        } else {
            ox2Var2 = ox2Var;
        }
        new i62.g(j16, j17, i16, strF, i17, na4Var, ox2Var2, ((qe2.z2) l(qe2.z2.class)).f336344r, i17 == 1 ? ((zd2.v0) l(zd2.v0.class)).M5 : null, 0L, fVar, bo2Var, 512, null).j();
    }

    public void k(long j16, long j17, String str, byte[] bArr, int i16, th1 th1Var, a requestParams, rb2.f fVar) {
        th1 th1Var2 = th1Var;
        kotlin.jvm.internal.o.g(requestParams, "requestParams");
        String str2 = this.f334293d;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "applyLinkMic liveId:" + j16 + ", objectId:" + j17 + ", nonceId:" + str + ", scene:" + i16 + ", requestParams:" + requestParams, null);
        xa1 xa1Var = new xa1();
        xa1Var.set(0, th1Var2);
        LinkedList linkedList = new LinkedList();
        if (th1Var2 == null) {
            th1Var2 = new th1();
        }
        linkedList.add(th1Var2);
        xa1Var.set(6, linkedList);
        com.tencent.mm.sdk.platformtools.m2.j(str2, "genApplyLinkMicMsg requestParams: " + requestParams, null);
        gb1 gb1Var = new gb1();
        gb1Var.set(0, Integer.valueOf(requestParams.f334140a));
        gb1Var.set(1, Integer.valueOf(requestParams.f334141b));
        gb1Var.set(2, Boolean.valueOf(requestParams.f334142c));
        byte[] bArr2 = requestParams.f334143d;
        gb1Var.set(3, bArr2 != null ? new com.tencent.mm.protobuf.g(bArr2, 0, bArr2.length) : null);
        gb1Var.set(8, requestParams.f334144e);
        xa1Var.set(4, com.tencent.mm.protobuf.g.b(gb1Var.toByteArray()));
        xa1Var.set(1, 20003);
        xa1Var.set(2, md2.j4.f304079a.m());
        ma5.g gVarJ = new rb2.g(j16, j17, str, bArr, i16, xa1Var, fVar).j();
        if (J() == null || !(J() instanceof MMActivity)) {
            return;
        }
        Context contextJ = J();
        kotlin.jvm.internal.o.e(contextJ, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarJ.m((MMActivity) contextJ);
    }

    public void k0(long j16, long j17, int i16, long j18, int i17, i62.f fVar) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f334293d, "setAnchorStatus opFlag:" + ah0.v.t(j18) + ", liveId:" + j16 + " objectId:" + j17 + " flag:" + i16 + " micSetting[" + ((zd2.d4) l(zd2.d4.class)).T.f405535d + ':' + ((zd2.d4) l(zd2.d4.class)).T.f405536e + ']', null);
        new i62.g(j16, j17, i16, np2.c.f(this.f334292c), i17, null, null, null, null, j18, fVar, null, 2528, null).j();
    }

    public androidx.lifecycle.c1 l(Class bu5) {
        kotlin.jvm.internal.o.g(bu5, "bu");
        return this.f334291b.a(bu5);
    }

    public void l0(long j16, long j17, long j18, String str, l35 l35Var, boolean z16, long j19, i62.f fVar) {
        String str2 = str;
        com.tencent.mm.sdk.platformtools.m2.j(this.f334293d, "setMicSetting liveId:" + j16 + " focusMicUserId: " + str2 + " objectId:" + j17 + " micSettingFlag:" + j18 + " BUPROVIDER.get(LiveLinkMicSlice::class.java).micSetting[" + ((zd2.d4) l(zd2.d4.class)).T.f405535d + ':' + ((zd2.d4) l(zd2.d4.class)).T.f405536e + ']', null);
        na4 na4Var = new na4();
        na4Var.f405535d = j18;
        if (str2 == null) {
            str2 = "";
        }
        na4Var.f405537f = str2;
        na4Var.f405538g = l35Var;
        na4Var.f405539h = z16;
        na4Var.f405540i = j19;
        int i16 = ((zd2.v0) l(zd2.v0.class)).f444195p;
        String strF = np2.c.f(this.f334292c);
        int i17 = i62.g.f267317x;
        ma5.g gVarJ = new i62.g(j16, j17, i16, strF, 0, na4Var, null, null, null, 0L, fVar, null, 2512, null).j();
        if (J() == null || !(J() instanceof MMActivity)) {
            return;
        }
        Context contextJ = J();
        kotlin.jvm.internal.o.e(contextJ, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarJ.m((MMActivity) contextJ);
    }

    public void m(View view, int i16) {
        kotlin.jvm.internal.o.g(view, "view");
        ah0.v.V(new o0(this, view, i16));
    }

    public final void m0(String str) {
        ah0.v.V(new f3(this, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object n(android.content.Context r18, z52.h r19, wq4.s56 r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.e4.n(android.content.Context, z52.h, wq4.s56, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public af4.k n0(FragmentActivity context, int i16, int i17, di5.l callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        String strFa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).fa();
        if (strFa == null) {
            strFa = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f334293d, "showRechargeFoodsDialog diffWecoinCount:" + i17 + ", sessionId:" + strFa, null);
        af4.n nVar = new af4.n();
        nVar.f2916a = i16;
        nVar.f2918c = strFa;
        nVar.f2928m = true;
        nVar.f2926k = i17;
        nVar.f2919d = new h3(this, context, callback);
        nVar.f2922g = af4.m.COMMON_CHARGE;
        return ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).d(context, nVar);
    }

    public final void o(v61 v61Var) {
        boolean zS3 = ((zd2.x0) l(zd2.x0.class)).S3();
        String str = this.f334293d;
        if (!zS3) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "not VoiceRoomLive, ignore", null);
            return;
        }
        ej1 ej1Var = (ej1) v61Var.getCustom(68);
        com.tencent.mm.sdk.platformtools.m2.j(str, "micExtFlag: " + (ej1Var != null ? ej1Var.getLong(0) : 0L), null);
        ej1 ej1Var2 = (ej1) v61Var.getCustom(68);
        boolean z16 = ah0.v.z(ej1Var2 != null ? ej1Var2.getLong(0) : 0L, 131072L);
        zd2.v0 v0Var = (zd2.v0) l(zd2.v0.class);
        Boolean boolValueOf = Boolean.valueOf(z16);
        if (kotlin.jvm.internal.o.b(v0Var.f444133d2, boolValueOf)) {
            return;
        }
        Boolean bool = v0Var.f444133d2;
        String str2 = v0Var.f444143f;
        if (bool != null) {
            com.tencent.mm.sdk.platformtools.m2.o(str2, "usePublishMediaStream is " + v0Var.f444133d2 + ", ignore", new Object[0]);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.o(str2, "usePublishMediaStream change to " + boolValueOf, new Object[0]);
        v0Var.f444133d2 = boolValueOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object o0(android.content.Context r18, z52.h r19, wq4.s56 r20, java.lang.String r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.e4.o0(android.content.Context, z52.h, wq4.s56, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean p(android.content.Intent r13) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.e4.p(android.content.Intent):boolean");
    }

    public void q(Activity activity, boolean z16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        dz0.na naVar = (dz0.na) bv4.n0.c(dz0.na.class);
        Intent intent = new Intent();
        LinkedList linkedList = ((zd2.v0) l(zd2.v0.class)).K3;
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(((k91) it.next()).toByteArray());
        }
        intent.putExtra("KEY_VISITOR_ROLE_LIST", arrayList);
        intent.putExtra("KEY_VISITOR_ROLE", ((zd2.v0) l(zd2.v0.class)).Q3());
        intent.putExtra("KEY_MODIFY_TIME", ((zd2.v0) l(zd2.v0.class)).L3);
        intent.putExtra("KEY_SOURCE", 1);
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).getClass();
        intent.putExtra("KEY_IS_FROM_SETTING", z16);
        intent.setClass(activity, (Class) ((oh5.n) zp2.v0.f446736q).getValue());
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(1009);
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.k(activity, arrayList2.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveVisitorRoleUI", "(Landroid/app/Activity;Landroid/content/Intent;IZ)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        activity.overridePendingTransition(R.anim.e0, R.anim.p);
    }

    public void r(int i16, int i17, th1 th1Var, String str, String str2, rb2.j jVar) {
        String str3;
        boolean zA1 = md2.k4.f304092a.A1();
        StringBuilder sb6 = new StringBuilder("closeLinkMic isAnchor:");
        sb6.append(zA1);
        sb6.append(", linkMicState:");
        sb6.append(((zd2.d4) l(zd2.d4.class)).C);
        sb6.append(", liveId:");
        sb6.append(((zd2.x0) l(zd2.x0.class)).f444317q.getLong(0));
        sb6.append(", objectId:");
        sb6.append(((zd2.x0) l(zd2.x0.class)).f444313m);
        sb6.append(", nonceId:");
        sb6.append(((zd2.x0) l(zd2.x0.class)).f444321u);
        sb6.append(", scene:");
        sb6.append(i16);
        sb6.append(", userId:");
        xd2.p pVarV3 = ((zd2.d4) l(zd2.d4.class)).V3();
        sb6.append(pVarV3 != null ? pVarV3.f422719a : null);
        sb6.append(", selfSdkId:");
        sb6.append(((zd2.v0) l(zd2.v0.class)).k5());
        sb6.append(", sessionId:");
        xd2.p pVarV32 = ((zd2.d4) l(zd2.d4.class)).V3();
        if (pVarV32 == null || (str3 = pVarV32.f422724f) == null) {
            str3 = "";
        }
        sb6.append(str3);
        sb6.append(", applySessionId:");
        sb6.append(((zd2.d4) l(zd2.d4.class)).f443697n);
        com.tencent.mm.sdk.platformtools.m2.j(this.f334293d, sb6.toString(), null);
        long j16 = ((zd2.x0) l(zd2.x0.class)).f444317q.getLong(0);
        long j17 = ((zd2.x0) l(zd2.x0.class)).f444313m;
        String str4 = ((zd2.x0) l(zd2.x0.class)).f444321u;
        byte[] bArr = ((zd2.x0) l(zd2.x0.class)).f444314n;
        String str5 = str == null ? "" : str;
        String str6 = str2 != null ? str2 : "";
        xa1 xa1Var = new xa1();
        xa1Var.set(7, str6);
        sb1 sb1Var = new sb1();
        sb1Var.set(0, str5);
        sb1Var.set(1, Integer.valueOf(i17));
        xa1Var.set(4, com.tencent.mm.protobuf.g.b(sb1Var.toByteArray()));
        xa1Var.set(1, 20005);
        xa1Var.set(2, md2.j4.f304079a.m());
        new rb2.k(j16, j17, str4, bArr, i16, xa1Var, jVar).j();
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean s(boolean r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.e4.s(boolean, boolean):boolean");
    }

    public void t(int i16, di5.s sVar) {
        long j16 = ((zd2.x0) l(zd2.x0.class)).f444317q.getLong(0);
        long j17 = ((zd2.x0) l(zd2.x0.class)).f444313m;
        String str = "doCloseLive liveId:" + j16 + " objectId:" + j17 + " nonceId:" + ((zd2.x0) l(zd2.x0.class)).f444321u;
        String str2 = this.f334293d;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        if (j16 == 0 || j17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "doCloseLive return by invalid params", null);
        } else {
            new rb2.i(j16, np2.c.f(this.f334292c), j17, ((zd2.x0) l(zd2.x0.class)).f444321u, i16, new s0(this, sVar)).j();
            new FeedLiveLifeEvent().e();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void u(di5.u r43) {
        /*
            Method dump skipped, instructions count: 1066
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.e4.u(di5.u):void");
    }

    public void v(String str, boolean z16, int i16, di5.p pVar) {
        if (str != null) {
            ma5.g gVarJ = new i62.j(((zd2.x0) l(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) l(zd2.x0.class)).f444313m, str, i16, z16, new v0(this, str, i16, pVar)).j();
            if (J() == null || !(J() instanceof MMActivity)) {
                return;
            }
            Context contextJ = J();
            kotlin.jvm.internal.o.e(contextJ, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) contextJ);
        }
    }

    public void w(String str) {
        bv4.m mVarC = bv4.n0.c(pp2.f5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.f5.V4((pp2.f5) mVarC, str == null ? "" : str, 0L, null, 0, null, 0, 0L, true, null, null, 872, null);
    }

    public void x(kotlinx.coroutines.x0 scope, boolean z16, di5.s sVar) {
        kotlin.jvm.internal.o.g(scope, "scope");
        com.tencent.mm.sdk.platformtools.m2.j(this.f334293d, "doFinishLive manualFinish:" + z16, null);
        ((rd5.t0) rd5.t0.f344539d).h(new x0(scope, z16, this, sVar), "doFinishLive");
    }

    public void y(String str, int i16, com.tencent.mm.protobuf.g gVar, boolean z16, long j16, uh1 uh1Var, di5.p pVar) {
        Context contextJ;
        if (str != null) {
            i62.q qVar = new i62.q(((zd2.x0) l(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) l(zd2.x0.class)).f444313m, str, i16, gVar, uh1Var, null);
            if (z16 && (contextJ = J()) != null) {
                qp2.j.r(qVar, contextJ, null, j16, 2, null);
            }
            ma5.g gVarJ = qVar.j();
            if (J() != null && (J() instanceof MMActivity)) {
                Context contextJ2 = J();
                kotlin.jvm.internal.o.e(contextJ2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                gVarJ.m((MMActivity) contextJ2);
            }
            gVarJ.K(new z0(this, str, pVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(long r20, long r22, java.lang.String r24, int r25, di5.p r26) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.e4.z(long, long, java.lang.String, int, di5.p):void");
    }
}

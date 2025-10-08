package td2;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.mm.live.core.trtc.TRTCVideoRatioLayout;
import com.tencent.mm.plugin.finder.assist.d9;
import com.tencent.mm.plugin.finder.assist.y8;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.h90;
import com.tencent.mm.plugin.finder.live.plugin.oh0;
import com.tencent.mm.plugin.finder.live.plugin.oz;
import com.tencent.mm.plugin.finder.live.plugin.pd;
import com.tencent.mm.plugin.finder.live.plugin.xb0;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import d05.z;
import d72.y;
import dz0.sa;
import fe2.h;
import fe2.i4;
import fe2.l5;
import fe2.p5;
import fe2.y1;
import fe2.z1;
import java.lang.ref.SoftReference;
import java.util.Map;
import js4.d;
import kotlin.jvm.internal.o;
import md2.j4;
import md2.k4;
import ni0.s;
import oh5.n;
import p62.z3;
import pp2.k9;
import qb2.ad;
import qb2.dd;
import qb2.e4;
import qb2.nc;
import qb2.w6;
import sf2.j5;
import sh0.u;
import vh0.p;
import wk5.i0;
import xd2.m;
import yc2.p0;
import zd2.c6;
import zd2.v0;
import zd2.w;
import zd2.x0;

/* loaded from: classes3.dex */
public abstract class c extends k0 {
    private s liveCore;
    private fe2.b liveEndUIC;
    private p5 livePrepareUIC;
    private l5 livingUIC;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, Fragment fragment, AttributeSet attributeSet) {
        super(context, fragment, attributeSet);
        o.g(context, "context");
        MMActivity mMActivity = (MMActivity) context;
        this.livePrepareUIC = new p5(mMActivity);
        this.livingUIC = new l5(mMActivity);
        this.liveEndUIC = new fe2.b(mMActivity);
    }

    public final s getLiveCore() {
        return ni0.b.T1.c(getData().f422690d.f64540e);
    }

    public final fe2.b getLiveEndUIC() {
        return this.liveEndUIC;
    }

    public final p5 getLivePrepareUIC() {
        return this.livePrepareUIC;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout, aj0.c
    public abstract /* synthetic */ int getLiveRole();

    public final l5 getLivingUIC() {
        return this.livingUIC;
    }

    public final p5 getPrepareUIC() {
        return this.livePrepareUIC;
    }

    public final l5 getStartUIC() {
        return this.livingUIC;
    }

    public void prepareToStart(boolean z16) {
        vd2.a aVar;
        u uVar;
        m data;
        LiveRoomControllerStore liveRoomControllerStore;
        s sVarC;
        p pVar;
        TRTCVideoRatioLayout renderRatioLayout;
        dd ddVarH;
        l5 l5Var = this.livingUIC;
        if (l5Var != null) {
            aq2.b bVar = aq2.b.f8722a;
            String str = l5Var.f228160f;
            bVar.d(str, "startLive " + z16);
            boolean z17 = false;
            AppCompatActivity activity = l5Var.f389182b;
            if (z16) {
                if (j4.f304079a.g() && (ddVarH = l5Var.h()) != null) {
                    ((e4) ddVarH).p(null);
                }
                c cVar = l5Var.f389183c;
                if (cVar != null) {
                    k0.hideLoadingLayer$default(cVar, false, 1, null);
                }
                oz ozVar = l5Var.f228202t;
                if (ozVar != null) {
                    ozVar.w1("");
                }
                pd pdVar = l5Var.f228205u;
                if (pdVar != null) {
                    pdVar.s1();
                }
                l5.z(l5Var, true, false, false, 6, null);
                if (((v0) l5Var.c(v0.class)).W4()) {
                    l5.o(l5Var, null, false, 3, null);
                }
                c6 c6Var = (c6) l5Var.c(c6.class);
                j5 j5Var = ((c6) l5Var.f389186a.a(c6.class)).f443668w;
                sa saVar = j5Var instanceof sa ? (sa) j5Var : null;
                c6Var.f443670x = saVar != null ? saVar.c() : 0L;
                c cVar2 = l5Var.f389183c;
                if (cVar2 != null) {
                    k4.f304092a.E2(l5Var.f389186a, cVar2);
                }
                oh0 oh0Var = l5Var.f228166h;
                if (oh0Var != null && (renderRatioLayout = oh0Var.f107731q.getRenderRatioLayout()) != null) {
                    renderRatioLayout.post(new y1(l5Var));
                }
                com.tencent.mm.plugin.finder.live.plugin.sa saVar2 = l5Var.M0;
                if (saVar2 != null) {
                    saVar2.B1();
                }
                xb0 xb0Var = l5Var.X;
                if (xb0Var != null) {
                    xb0Var.w1(((v0) l5Var.c(v0.class)).M6(), false);
                }
                c cVar3 = l5Var.f389183c;
                if (cVar3 != null) {
                    aj0.c.e(cVar3, aj0.b.C, null, 2, null);
                }
                h.f228097a.b(l5Var);
                v.T(200L, new z1(l5Var));
                ((r62.p) l5Var.c(r62.p.class)).A3();
                v.V(new i4(l5Var, false));
                s sVarC2 = l5Var.C();
                if ((sVarC2 != null && sVarC2.V()) && (sVarC = l5Var.C()) != null) {
                    k4 k4Var = k4.f304092a;
                    s sVarC3 = l5Var.C();
                    sVarC.M0(sVarC3 != null && (pVar = sVarC3.D) != null && pVar.f381735i ? 5 : 2);
                }
                Intent intent = activity.getIntent();
                if (intent != null && intent.getBooleanExtra("intent_key_ignore_back", false)) {
                    z17 = true;
                }
                if (z17) {
                    m2.j(str, "remove INTENT_KEY_IGNORE_BACK", null);
                    intent.removeExtra("intent_key_ignore_back");
                }
                m2.j(str, "joinLiveByMiniWin audienceMode:" + ((v0) l5Var.c(v0.class)).C3(), null);
                l5Var.U(true);
                c cVar4 = l5Var.f389183c;
                if (cVar4 == null || (data = cVar4.getData()) == null || (liveRoomControllerStore = data.f422692f) == null) {
                    return;
                }
                y.f208552a.i(liveRoomControllerStore, new d72.v(liveRoomControllerStore));
                return;
            }
            int iD = nk.d(activity);
            m2.j(str, "setNavigationBarVisibilityReportFlag navigationBarHeight:" + iD + " navigationBarHeight=" + iD, null);
            o.g(activity, "activity");
            z zVar = z.f207384a;
            ((jz) ((k9) zVar.a(activity).c(k9.class))).C3("system_navigat_height", String.valueOf(iD));
            String str2 = "joinLive " + ((x0) l5Var.c(x0.class)).L3() + ",liveMode:" + ((v0) l5Var.c(v0.class)).V1;
            m2.j(str, str2, null);
            bVar.d(str, str2);
            r4 r4VarH = r4.H("FINDER_LIVE_MMKV");
            Long lValueOf = r4VarH != null ? Long.valueOf(r4VarH.getLong("VISITOR_GIFT_EFFECT_OFF_LIVE_ID", 0L)) : null;
            long j16 = ((x0) l5Var.c(x0.class)).f444317q.getLong(0);
            ((v0) l5Var.c(v0.class)).f444170j5 = (j16 == 0 || lValueOf == null || j16 != lValueOf.longValue()) ? false : true;
            m2.j(str, "initGiftEffectEnable giftEffectOffLiveId:" + lValueOf + " curLiveId:" + j16, null);
            s sVarC4 = l5Var.C();
            if ((sVarC4 == null || (uVar = sVarC4.G1) == null) ? false : uVar.f()) {
                boolean z18 = ((w) l5Var.c(w.class)).B3() || (d.b() && d.g());
                h90 h90Var = l5Var.f228163g;
                if (h90Var != null) {
                    h90Var.B1(z18);
                }
            }
            d9.e(d9.f96622a, "RV_VISITOR_" + ((x0) l5Var.c(x0.class)).f444317q.getLong(0), y8.f97214f.f97187b, null, false, false, ((v0) l5Var.c(v0.class)).Q3, 28, null);
            w6.f335063a.i();
            ad adVar = ad.f334168a;
            String anchorUserName = ((v0) l5Var.c(v0.class)).f444185n;
            o.g(anchorUserName, "anchorUserName");
            if (x8.K0(anchorUserName)) {
                m2.e("FinderLive.FinderLiveWatchTimeMgr", "joinLive anchorUserName nil", null);
            } else {
                ((Map) ((n) ad.f334169b).getValue()).put(anchorUserName, Long.valueOf(x8.i1()));
            }
            z3.f325255n.a(((x0) l5Var.c(x0.class)).f444317q.getLong(0));
            p0 p0Var = (p0) n0.c(p0.class);
            String strR = ((jz) ((k9) zVar.a(activity).c(k9.class))).f126840s;
            if (strR == null) {
                strR = "";
            }
            String str3 = ((jz) ((k9) zVar.a(activity).c(k9.class))).f126838r;
            if (str3 == null) {
                str3 = "";
            }
            p0Var.getClass();
            if (wk5.n0.y(strR, ",", false)) {
                strR = i0.r(strR, ",", ";", false);
            }
            p0Var.L = strR;
            p0Var.f434223t = str3;
            long longExtra = activity.getIntent().getLongExtra("KEY_ENTER_LIVE_PARAM_FROM_OBJECT_ID", 0L);
            activity.getIntent().removeExtra("KEY_ENTER_LIVE_PARAM_FROM_OBJECT_ID");
            if (((x0) l5Var.c(x0.class)).f444312i == null) {
                ((x0) l5Var.c(x0.class)).f444312i = Integer.valueOf(activity.getIntent().getIntExtra("key_ad_flag", 0));
                activity.getIntent().removeExtra("key_ad_flag");
            }
            if (longExtra != 0) {
                ((x0) l5Var.c(x0.class)).f444311h = longExtra;
                m2.j(str, "get fromObjectId:".concat(v.t(longExtra)), null);
            }
            String stringExtra = activity.getIntent().getStringExtra("KEY_ENTER_LIVE_QRCODE_URL");
            if (stringExtra == null) {
                stringExtra = "";
            }
            ((v0) l5Var.c(v0.class)).K5(stringExtra);
            activity.getIntent().putExtra("KEY_ENTER_LIVE_QRCODE_URL", "");
            dd ddVarJ = nc.f334681a.j(l5Var.f389183c);
            if (ddVarJ != null) {
                ((e4) ddVarJ).C(l5Var.f389182b, ((x0) l5Var.c(x0.class)).f444317q.getLong(0), 2, new fe2.n(new SoftReference(l5Var), str));
            }
            c cVar5 = l5Var.f389183c;
            if (cVar5 == null || (aVar = (vd2.a) cVar5.business(vd2.a.class)) == null) {
                return;
            }
            m2.j("Finder.LiveReportSlice", "markJoinStatusWaitResp", null);
            aVar.f380969f = 1;
        }
    }

    public final void setLiveCore(s sVar) {
        this.liveCore = sVar;
    }

    public final void setLiveEndUIC(fe2.b bVar) {
        this.liveEndUIC = bVar;
    }

    public final void setLivePrepareUIC(p5 p5Var) {
        this.livePrepareUIC = p5Var;
    }

    public final void setLivingUIC(l5 l5Var) {
        this.livingUIC = l5Var;
    }

    public void startToEnd() {
    }
}

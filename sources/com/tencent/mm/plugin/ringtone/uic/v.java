package com.tencent.mm.plugin.ringtone.uic;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderRingtoneSearchUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.m9;

/* loaded from: classes9.dex */
public final class v extends UIComponent implements q80.r0 {

    /* renamed from: d */
    public int f149165d;

    /* renamed from: e */
    public int f149166e;

    /* renamed from: f */
    public String f149167f;

    /* renamed from: g */
    public final int f149168g;

    /* renamed from: h */
    public final androidx.lifecycle.j0 f149169h;

    /* renamed from: i */
    public WxRecyclerAdapter f149170i;

    /* renamed from: m */
    public long f149171m;

    /* renamed from: n */
    public int f149172n;

    /* renamed from: o */
    public vl3.g f149173o;

    /* renamed from: p */
    public int f149174p;

    /* renamed from: q */
    public vl3.g f149175q;

    /* renamed from: r */
    public boolean f149176r;

    /* renamed from: s */
    public int f149177s;

    /* renamed from: t */
    public ho4.j0 f149178t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f149165d = 1;
        this.f149166e = 1;
        this.f149167f = "";
        this.f149168g = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ringtone_video_timeline, 0);
        this.f149169h = new androidx.lifecycle.j0();
        this.f149171m = -1L;
        this.f149172n = -1;
        this.f149174p = -1;
        this.f149177s = -1;
    }

    public final void B3() {
        vl3.f fVar;
        List data;
        if (this.f149174p >= 0) {
            WxRecyclerAdapter wxRecyclerAdapter = this.f149170i;
            if (wxRecyclerAdapter == null || (data = wxRecyclerAdapter.getData()) == null) {
                fVar = null;
            } else {
                WxRecyclerAdapter wxRecyclerAdapter2 = this.f149170i;
                fVar = (vl3.f) ph5.n0.Y(data, (wxRecyclerAdapter2 != null ? wxRecyclerAdapter2.X() : 0) + this.f149174p);
            }
            if (fVar != null) {
                ((vl3.g) fVar).f384326e = false;
            }
            WxRecyclerAdapter wxRecyclerAdapter3 = this.f149170i;
            if (wxRecyclerAdapter3 != null) {
                wxRecyclerAdapter3.notifyItemChanged((wxRecyclerAdapter3 != null ? wxRecyclerAdapter3.X() : 0) + this.f149174p, Boolean.FALSE);
            }
            this.f149176r = true;
            this.f149177s = this.f149174p;
        }
    }

    public final void C3() {
        vl3.f fVar;
        List data;
        if (D3() && this.f149176r) {
            WxRecyclerAdapter wxRecyclerAdapter = this.f149170i;
            if (wxRecyclerAdapter == null || (data = wxRecyclerAdapter.getData()) == null) {
                fVar = null;
            } else {
                WxRecyclerAdapter wxRecyclerAdapter2 = this.f149170i;
                fVar = (vl3.f) ph5.n0.Y(data, (wxRecyclerAdapter2 != null ? wxRecyclerAdapter2.X() : 0) + this.f149177s);
            }
            if (fVar != null) {
                ((vl3.g) fVar).f384326e = true;
            }
            WxRecyclerAdapter wxRecyclerAdapter3 = this.f149170i;
            if (wxRecyclerAdapter3 != null) {
                wxRecyclerAdapter3.notifyItemChanged((wxRecyclerAdapter3 != null ? wxRecyclerAdapter3.X() : 0) + this.f149177s, Boolean.TRUE);
            }
        }
        this.f149176r = false;
    }

    public final boolean D3() {
        if (this.f149168g > 1) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            if (((b3) d05.z.f207384a.a(activity).a(b3.class)).f149037f != 3) {
                return true;
            }
        }
        return false;
    }

    public final void E3(cm3.i ringtoneInfo, int i16, int i17, long j16, String itemContext, int i18) throws JSONException {
        kotlin.jvm.internal.o.g(ringtoneInfo, "ringtoneInfo");
        kotlin.jvm.internal.o.g(itemContext, "itemContext");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        int i19 = ((b3) zVar.a(activity).a(b3.class)).f149037f;
        JSONObject jSONObject = new JSONObject();
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        jSONObject.put("session_id", ((b3) zVar.a(activity2).a(b3.class)).f149036e);
        jSONObject.put("feed_id", ringtoneInfo.d());
        jSONObject.put("position", i18);
        jSONObject.put("entrance", this.f149166e);
        AppCompatActivity activity3 = getActivity();
        kotlin.jvm.internal.o.g(activity3, "activity");
        jSONObject.put("search_request_id", ((d2) zVar.a(activity3).a(d2.class)).E3());
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i19);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        Intent intent = new Intent();
        intent.putExtra("from_user", nt0.w1.s());
        intent.putExtra("feed_object_id", ringtoneInfo.f25290o);
        intent.putExtra("feed_object_nonceId", ringtoneInfo.f25291p);
        intent.putExtra("key_session_id", kc.a());
        intent.putExtra("key_feed_report_enter", i16);
        intent.putExtra("key_feed_report_enter_type", i17);
        intent.putExtra("key_reuqest_scene", 28);
        intent.putExtra("key_comment_scene", 25);
        intent.putExtra("KEY_RINGTONE_RECALL_ID", j16);
        intent.putExtra("key_session_id", itemContext);
        intent.putExtra("KEY_RINGTONE_REPORT_JSON", strR);
        int i26 = this.f149166e;
        intent.putExtra("KEY_RINGTONE_TO_USERNAME", (i26 == 6 || i26 == 9 || i26 == 10) ? "" : this.f149167f);
        intent.putExtra("KEY_RINGTONE_CHANNEL", this.f149166e);
        intent.putExtra("KEY_RINGTONE_CHOOSE_SCENE", i19);
        AppCompatActivity activity4 = getActivity();
        kotlin.jvm.internal.o.g(activity4, "activity");
        intent.putExtra("KEY_RINGTONE_REC_REQUEST_ID", ((g2) zVar.a(activity4).a(g2.class)).D3());
        intent.putExtra("KEY_IS_VIDEO_STREAM", this.f149168g > 1);
        AppCompatActivity activity5 = getActivity();
        kotlin.jvm.internal.o.g(activity5, "activity");
        y64.v vVar = ((z1) zVar.a(activity5).a(z1.class)).f149227d.f424737m;
        intent.putExtra("KEY_VIDEO_START_PLAY_TIME_MS", vVar != null ? vVar.o() : 0L);
        ((w6) ((f5) bv4.n0.c(f5.class))).Rb(i16, i17, 25, intent);
        intent.putExtra("key_extra_info", "");
        intent.putExtra("key_enable_ringtone_bubble", true);
        ((f5) bv4.n0.c(f5.class)).getClass();
        m9.c(b32.a1.f11528a, getContext(), intent, false, 4, null);
    }

    public final void G3() {
        Intent intent = new Intent();
        intent.putExtra("ringtone_caller", this.f149165d);
        intent.putExtra("ringtone_channel", this.f149166e);
        intent.putExtra("exclusvie_name", this.f149167f);
        ((f5) bv4.n0.c(f5.class)).getClass();
        AppCompatActivity context = getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        intent.setClass(context, FinderRingtoneSearchUI.class);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(5);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/api/FinderRouterApi", "enterFinderRingtoneSearchUI", "(Landroid/content/Context;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final void I3(int i16, vl3.g ringtoneConvertData) {
        yq4.f fVar;
        cm3.i iVarA;
        kotlin.jvm.internal.o.g(ringtoneConvertData, "ringtoneConvertData");
        yq4.g gVar = ringtoneConvertData.f384325d.f438786f;
        if (gVar == null || (fVar = gVar.f438729d) == null || (iVarA = xl3.d.a(fVar.f438718d)) == null) {
            return;
        }
        yq4.h0 h0Var = gVar.f438745w;
        String str = iVarA.f25300y ? h0Var != null ? h0Var.f438755f : null : gVar.f438736n;
        String str2 = h0Var != null ? h0Var.f438756g : null;
        if (!(str == null || str.length() == 0)) {
            Intent intent = new Intent();
            intent.putExtra("finder_username", str);
            ((f5) bv4.n0.c(f5.class)).getClass();
            b32.a1.f11528a.t(getActivity(), intent);
            return;
        }
        if (str2 == null || str2.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RingtoneDataUIC", "singerFinderUsername and singerBaikeUrl is null!", null);
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("rawUrl", str2);
        oq4.l.j(getContext(), "webview", ".ui.tools.WebViewUI", intent2, null);
    }

    public final void J3(int i16, boolean z16, vl3.g gVar) {
        K3();
        if (z16) {
            this.f149174p = i16 != -1 ? i16 : this.f149174p;
            if (i16 == -1 || gVar == null) {
                gVar = this.f149175q;
            }
            this.f149175q = gVar;
            boolean z17 = x8.f182599a;
            this.f149171m = System.currentTimeMillis();
            this.f149172n = this.f149174p;
            this.f149173o = this.f149175q;
        } else if (this.f149174p == i16) {
            this.f149174p = -1;
            this.f149175q = null;
            this.f149171m = 0L;
            this.f149172n = -1;
            this.f149173o = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneDataUIC", "onPlayStateChange, position:" + i16 + ", play:" + z16 + ", curPlayPosition:" + this.f149174p, null);
    }

    public final void K3() {
        int i16 = this.f149172n;
        vl3.g gVar = this.f149173o;
        long j16 = this.f149171m;
        if (i16 < 0 || gVar == null) {
            return;
        }
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((b3) d05.z.f207384a.a(activity).a(b3.class)).B3(2L, i16, gVar, jCurrentTimeMillis);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f149165d = getIntent().getIntExtra("ringtone_caller", 1);
        String stringExtra = getIntent().getStringExtra("exclusvie_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f149167f = stringExtra;
        this.f149166e = getIntent().getIntExtra("ringtone_channel", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneDataUIC", "userName:" + this.f149167f, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        if (((b3) d05.z.f207384a.a(activity).a(b3.class)).f149037f != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneDataUIC", "hookPlayState", null);
            kotlinx.coroutines.l.d(getMainScope(), null, null, new i(this, null), 3, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        if (im3.a.f271064b) {
            iv0.m.g();
            ((da3.j1) ((jv0.i) bv4.n0.c(jv0.i.class))).getClass();
            iv0.r rVarB = iv0.m.b();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicFloatBallService", "resumeMusicFloatBall %s", rVarB);
            if ((rVarB == null || rVarB.N) ? false : true) {
                rVarB.N = true;
                iv0.m.k(rVarB);
            }
            da3.q0.d(rVarB);
        }
        im3.a.f271064b = false;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        Object objA = d05.z.f207384a.a(activity).a(b3.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        q80.z0.M0((q80.z0) objA, 10L, this.f149174p, this.f149175q, 0L, 8, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        B3();
        K3();
        this.f149174p = -1;
        this.f149175q = null;
        this.f149172n = -1;
        this.f149173o = null;
        this.f149171m = 0L;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        ho4.j0 j0Var = this.f149178t;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
        this.f149178t = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(ho4.t.f263811c, new u(this));
        C3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        ho4.j0 j0Var = this.f149178t;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
    }
}

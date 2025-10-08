package com.tencent.mm.plugin.topstory.ui.home;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OnPageChanegeEvent;
import com.tencent.mm.autogen.events.TopStoryEvent;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.finder.extension.reddot.k9;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.topstory.ui.webview.l$$c;
import com.tencent.mm.plugin.topstory.ui.widget.TopStoryViewPager;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.plugin.websearch.webview.WebSearchWebView;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.widget.ThreeDotsLoadingView;
import dl.bz;
import dl.ym;
import dz0.w6;
import dz0.x7;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import mh4.e3;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.w8;
import tq4.lf;
import wq4.fa6;
import wq4.kq2;
import wq4.nk2;
import wq4.x96;
import wq4.yw3;
import y45.u2;

/* loaded from: classes9.dex */
public class j implements a, u2 {
    public View A;
    public View B;
    public boolean C;
    public boolean D;
    public boolean E;
    public long F;
    public TabLayout G;
    public Context M;
    public JSONObject Q;
    public final o94.x R;
    public final ea.d S;
    public final androidx.viewpager.widget.a T;
    public final ViewPager.OnPageChangeListener U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public final IListener Z;

    /* renamed from: d */
    public final BaseMvvmActivity f165004d;

    /* renamed from: e */
    public final boolean f165005e;

    /* renamed from: f */
    public x96 f165006f;

    /* renamed from: g */
    public FrameLayout f165007g;

    /* renamed from: h */
    public com.tencent.mm.plugin.topstory.ui.webview.j f165008h;

    /* renamed from: i */
    public WebSearchWebView f165009i;

    /* renamed from: l1 */
    public final androidx.lifecycle.k0 f165010l1;

    /* renamed from: m */
    public com.tencent.mm.plugin.topstory.ui.webview.l f165011m;

    /* renamed from: n */
    public View f165012n;

    /* renamed from: o */
    public ThreeDotsLoadingView f165013o;

    /* renamed from: p */
    public View f165014p;

    /* renamed from: p0 */
    public final androidx.lifecycle.k0 f165015p0;

    /* renamed from: p1 */
    public final androidx.lifecycle.k0 f165016p1;

    /* renamed from: q1 */
    public final androidx.lifecycle.k0 f165018q1;

    /* renamed from: r */
    public boolean f165019r;

    /* renamed from: r1 */
    public final androidx.lifecycle.k0 f165020r1;

    /* renamed from: s */
    public View f165021s;

    /* renamed from: s1 */
    public final xa0.c0 f165022s1;

    /* renamed from: t1 */
    public final com.tencent.mm.network.s0 f165024t1;

    /* renamed from: x0 */
    public final androidx.lifecycle.k0 f165029x0;

    /* renamed from: y */
    public LinearLayout f165030y;

    /* renamed from: y0 */
    public final androidx.lifecycle.k0 f165031y0;

    /* renamed from: z */
    public TopStoryViewPager f165032z;

    /* renamed from: q */
    public List f165017q = new ArrayList();

    /* renamed from: t */
    public int f165023t = 0;

    /* renamed from: u */
    public long f165025u = 0;

    /* renamed from: v */
    public boolean f165026v = false;

    /* renamed from: w */
    public boolean f165027w = false;

    /* renamed from: x */
    public boolean f165028x = false;
    public final List H = new ArrayList();
    public int I = -1;

    /* renamed from: J */
    public int f165003J = -1;
    public int K = 0;
    public boolean L = false;
    public int N = 0;
    public int P = 0;

    public j(BaseMvvmActivity baseMvvmActivity, boolean z16) {
        qy1.d.g().i("clicfg_k1k_message_liteapp_android", 0, false, true);
        this.R = new o94.x();
        this.S = new w0(this);
        this.T = new x0(this);
        this.U = new z0(this);
        this.V = true;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.Z = new IListener<TopStoryEvent>(b0Var) { // from class: com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeUIComponentImpl$18
            {
                this.__eventId = -1497615958;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                TopStoryEvent topStoryEvent = (TopStoryEvent) iEvent;
                int i16 = topStoryEvent.f52237g.f212353a;
                bz bzVar = topStoryEvent.f52238h;
                if (i16 != 1) {
                    j jVar = this.f164908d;
                    if (i16 == 2) {
                        jVar.f165004d.finish();
                    } else if (i16 == 3) {
                        bzVar.f212451b = jVar.f165006f;
                    } else if (i16 == 4) {
                        jVar.f165004d.finishAndRemoveTask();
                    }
                } else {
                    bzVar.f212450a = true;
                }
                return true;
            }
        };
        this.f165015p0 = ((x7) ((w8) bv4.n0.c(w8.class))).sa(new t(this));
        this.f165029x0 = ((x7) ((w8) bv4.n0.c(w8.class))).sa(new v(this));
        this.f165031y0 = ((x7) ((w8) bv4.n0.c(w8.class))).sa(new x(this));
        this.f165010l1 = ((x7) ((w8) bv4.n0.c(w8.class))).sa(new y(this));
        this.f165016p1 = ((x7) ((w8) bv4.n0.c(w8.class))).sa(new z(this));
        this.f165018q1 = ((x7) ((w8) bv4.n0.c(w8.class))).sa(new a0(this));
        this.f165020r1 = ((x7) ((w8) bv4.n0.c(w8.class))).sa(new b0(this));
        this.f165022s1 = new l0(this);
        this.f165024t1 = new m0(this);
        this.f165004d = baseMvvmActivity;
        this.f165005e = z16;
    }

    public static JSONObject a(j jVar, String str) throws JSONException {
        jVar.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            if (!x8.K0(str)) {
                JSONObject jSONObject2 = new JSONObject(str);
                jSONObject.put("reddotid", jSONObject2.optString("reddotid", ""));
                jSONObject.put("docid", jSONObject2.optString("docid", ""));
            }
            jSONObject.put("tabInfo", o94.u.f(jVar.h()));
            jSONObject.put("time", kc.c());
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "getEnterContentByRedDotInfo error", e16);
        }
        return jSONObject;
    }

    public static void b(j jVar, com.tencent.mm.plugin.finder.extension.reddot.a aVar, String str) {
        jVar.getClass();
        if (aVar.f99561e.equals(str)) {
            Iterator it = ((ArrayList) jVar.f165017q).iterator();
            while (it.hasNext()) {
                o94.y yVar = (o94.y) it.next();
                if (str.equals(yVar.f317479t)) {
                    jVar.f165004d.runOnUiThread(new w(jVar, aVar, yVar));
                }
            }
        }
    }

    public final void A() {
        if (this.f165006f.K == 1) {
            g94.p pVarAa = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa();
            pVarAa.i();
            pVarAa.h();
            pVarAa.j();
            BaseMvvmActivity activity = this.f165004d;
            kotlin.jvm.internal.o.g(activity, "activity");
            y1 y1Var = (y1) d05.z.f207384a.a(activity).a(y1.class);
            y1Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStoryTabBubbleUIC", "onTopStoryExit", null);
            o94.y yVar = y1Var.f165132d;
            if (yVar != null) {
                yVar.a(0, "", null, null);
            }
        }
        ((wa0.h0) ((xa0.g0) bv4.n0.c(xa0.g0.class))).f390059e = false;
    }

    public void C(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "setMaxCacheItemCountLimit = " + i16, null);
        if (i16 == 50) {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182650b, new IPCString(""), b1.class, new q0(this));
        } else {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182650b, new IPCString(""), a1.class, new r0(this));
        }
    }

    public final void D() {
        yw3 lite_app_info;
        ra raVarI0;
        com.tencent.mm.protobuf.g byteString;
        BaseMvvmActivity activity = this.f165004d;
        kotlin.jvm.internal.o.g(activity, "activity");
        d dVar = (d) d05.z.f207384a.a(activity).a(d.class);
        dVar.getClass();
        nk2 nk2Var = dVar.f164970g;
        if (nk2Var != null) {
            boolean z16 = this.f165006f.K == 1;
            o94.y yVarH = h();
            Object[] objArr = new Object[3];
            objArr[0] = Boolean.valueOf(z16);
            objArr[1] = yVarH == null ? "null" : Integer.valueOf(yVarH.f317478s);
            objArr[2] = Integer.valueOf(nk2Var.getInteger(9));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "tryStartPageByRedDotCtrInfo() called isLastTabStrategy:%s curItem.redDotTabType:%s redDotExtInfo.tab_type:%s", objArr);
            if (!z16 || yVarH == null || yVarH.f317478s == nk2Var.getInteger(9)) {
                String strOptString = null;
                if (activity.getIntent().getIntExtra("key_forceEnterTabCategory", -1) == 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "newlife force post jump, canel jump new page", null);
                    return;
                }
                FinderJumpInfo finderJumpInfo = (FinderJumpInfo) nk2Var.getCustom(20);
                String str = "";
                String str2 = ((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).f390370d;
                try {
                    f5 f5Var = (f5) bv4.n0.c(f5.class);
                    if (f5Var != null && (raVarI0 = ((w6) f5Var).ke().I0("NewLife.Entrance")) != null) {
                        kq2 kq2VarK0 = raVarI0.K0();
                        String strI = (kq2VarK0 == null || (byteString = kq2VarK0.getByteString(4)) == null) ? null : byteString.i();
                        if (strI == null) {
                            strI = "";
                        }
                        com.tencent.mm.sdk.platformtools.m2.j(str2, "getRedDotTabTipsByPassInfoJson: jsonString:".concat(strI), null);
                        str = strI;
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e(str2, "getRedDotParamsJson " + e16, null);
                }
                if (finderJumpInfo != null && finderJumpInfo.getHtml5_info() != null && !x8.K0(finderJumpInfo.getHtml5_info().getUrl())) {
                    String url = finderJumpInfo.getHtml5_info().getUrl();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "tryStartPageByRedDotCtrInfo:url:%s", url);
                    Intent intent = new Intent();
                    intent.putExtra("useJs", true);
                    intent.putExtra("vertical_scroll", true);
                    intent.putExtra("rawUrl", url);
                    intent.putExtra("key_enable_fts_quick", true);
                    intent.putExtra("key_enter_content_by_red_dot", true);
                    new Handler().postDelayed(new l(this, str, intent), 200L);
                    return;
                }
                if (x8.K0(nk2Var.getString(8))) {
                    if (finderJumpInfo != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "tryStartPageByRedDotCtrInfo: jumpinfo_type: %d, business_type: %d", Integer.valueOf(finderJumpInfo.getJumpinfo_type()), Integer.valueOf(finderJumpInfo.getBusiness_type()));
                        if (finderJumpInfo.getJumpinfo_type() == 6 && (lite_app_info = finderJumpInfo.getLite_app_info()) != null) {
                            new Handler().postDelayed(new o(this, str, activity, lite_app_info), 200L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "tryStartPageByRedDotCtrInfo: objectId:%s,object_nonce_id:%s", Long.valueOf(nk2Var.getLong(3)), nk2Var.getString(8));
                if (!x8.K0(str)) {
                    try {
                        strOptString = new JSONObject(str).optString("open_finder_feed_ext_info");
                    } catch (Throwable th6) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", th6, "openFinderFeedExtInfo parse err", new Object[0]);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "tryStartPageByRedDotCtrInfo: openFinderFeedExtInfo:%s", strOptString);
                    if (!x8.K0(strOptString)) {
                        new Handler().postDelayed(new m(this, str), 200L);
                        return;
                    }
                }
                Intent intent2 = new Intent();
                intent2.putExtra("feed_object_id", nk2Var.getLong(3));
                intent2.putExtra("key_enter_content_by_red_dot", true);
                new Handler().postDelayed(new n(this, str, intent2), 200L);
            }
        }
    }

    @Override // ti4.o
    public Context I() {
        return this.f165004d;
    }

    @Override // ti4.o
    public ti4.l c() {
        return this.f165011m;
    }

    @Override // ti4.o
    public ti4.a d() {
        return this.f165008h;
    }

    public synchronized void e(int i16, boolean z16) {
        boolean z17;
        TextView textView;
        StringBuilder sb6 = new StringBuilder("changeView, from ");
        sb6.append(z16 ? "viewpager" : "tab");
        sb6.append(", mLastPos =");
        sb6.append(this.f165003J);
        sb6.append(", pos = ");
        sb6.append(i16);
        sb6.append(", curpos = ");
        sb6.append(this.I);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", sb6.toString(), null);
        if (i16 == this.I) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "changeView return", null);
            return;
        }
        n(i16);
        BaseMvvmActivity context = this.f165004d;
        kotlin.jvm.internal.o.g(context, "context");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(context).a(r94.d.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        r94.d dVar = (r94.d) c1VarA;
        dVar.f343653d = dVar.B3(false);
        if (this.f165003J == -1) {
            if (i16 == 0) {
                this.f165003J = 1;
            } else if (i16 == 1) {
                this.f165003J = 0;
            } else if (i16 == 2) {
                this.f165003J = 1;
            } else if (i16 == 3) {
                this.f165003J = 2;
            } else if (i16 >= 3) {
                this.f165003J = i16 - 1;
            } else {
                this.f165003J = 0;
            }
        }
        List list = this.H;
        if (list == null || ((ArrayList) list).size() <= 1) {
            this.f165003J = 0;
        }
        int i17 = this.f165003J;
        this.I = i16;
        this.f165003J = i16;
        c1 c1Var = (c1) ((ArrayList) this.H).get(i17);
        o94.y yVar = (o94.y) ((ArrayList) this.f165017q).get(i17);
        if (this.A.getParent() == ((c1) ((ArrayList) this.H).get(i17)).f164961b) {
            if (c1Var.f164963d <= 0) {
                z17 = true;
            } else {
                c1Var.f164962c.setVisibility(0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "changeView cacheworked", null);
                z17 = false;
            }
            c1Var.f164963d = 2;
        } else {
            if (h94.b0.k(yVar.f317461b) || (h94.b0.n(yVar.f317461b) && this.E)) {
                c1Var.f164962c.setVisibility(8);
            } else {
                c1Var.f164962c.setVisibility(0);
            }
            z17 = false;
        }
        o94.y yVarH = h();
        if (!h94.b0.k(yVar.f317461b) && (!h94.b0.n(yVar.f317461b) || !this.E)) {
            this.V = false;
        }
        String str = "";
        if (h94.b0.m(yVarH.f317461b) && yVarH.f317465f > 0) {
            str = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().f236888a.f398926d;
        }
        if (h94.b0.n(yVarH.f317461b) && yVarH.f317465f > 0) {
            str = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().f236890c.f398926d;
        }
        String str2 = str;
        if (z17) {
            ((rd5.t0) rd5.t0.f344539d).h(new o0(this, c1Var, yVarH, i17, str2, z16), "CaptureWebViewTask");
        } else {
            j(yVarH, i17, str2, z16, false);
        }
        e3.k(yVarH.f317461b, this.f165023t, x8.K0(yVarH.f317471l) ? yVarH.f317467h : yVarH.f317471l, this.f165006f.f414129d, z16);
        Iterator it = ((ArrayList) this.f165017q).iterator();
        int i18 = 0;
        while (it.hasNext()) {
            o94.y yVar2 = (o94.y) it.next();
            if (yVar2 != null && (textView = yVar2.f317474o) != null) {
                textView.setTypeface(null, i16 == i18 ? 1 : 0);
            }
            i18++;
        }
        ((v94.y) ((h94.y) bv4.n0.c(h94.y.class))).da(yVar.f317461b, yVarH.f317461b, false, false);
        h94.c0 c0Var = new h94.c0(this.I);
        ft4.f stateCenter = this.f165004d.getStateCenter();
        if (stateCenter != null) {
            stateCenter.v(c0Var);
        }
        if (this.f165027w && !this.f165028x) {
            o(1, i17, yVar.f317481v, yVar.f317482w, yVar.hashCode(), null, true, yVar.f317483x);
            o(0, i16, yVarH.f317481v, yVarH.f317482w, yVarH.hashCode(), null, true, yVarH.f317483x);
        }
    }

    public final void f() {
        f60.y yVarGa;
        if (!((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).aa() || (yVarGa = ((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).ga()) == null) {
            return;
        }
        g60.d dVar = new g60.d();
        ft4.f fVarDa = ((wb3.l0) yVarGa).da();
        if (fVarDa != null) {
            fVarDa.v(dVar);
        }
    }

    public final void g(String str, long j16) {
        View view = this.f165021s;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl", "exposeUserProfileRedDot", "(Ljava/lang/String;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl", "exposeUserProfileRedDot", "(Ljava/lang/String;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        fa6 fa6Var = new fa6();
        fa6Var.f398926d = str;
        fa6Var.f398934o = j16;
        e3.i(fa6Var, 107, 5, 0, 0L, "");
    }

    @Override // vh4.c
    public BaseWebSearchWebView getWebView() {
        return this.f165009i;
    }

    public o94.y h() {
        if (this.I < 0) {
            return null;
        }
        int size = this.f165017q.size();
        int i16 = this.I;
        if (size > i16) {
            return (o94.y) this.f165017q.get(i16);
        }
        return null;
    }

    @Override // ti4.o
    public void hideVKB() {
    }

    public void i(int i16, int i17) {
        BaseMvvmActivity baseMvvmActivity = this.f165004d;
        e3.c("", 0, 0, i16);
        String strF = mh4.l2.f(i16);
        HashMap map = new HashMap();
        try {
            map.put("topStoryScene", String.valueOf(this.f165006f.f414134i));
            map.put("deviceName", URLEncoder.encode(lf.f366623d, "utf8"));
            map.put("deviceBrand", URLEncoder.encode(Build.BRAND, "utf8"));
            map.put("deviceModel", URLEncoder.encode(vn.w0.m(), "utf8"));
            map.put("from", URLEncoder.encode(baseMvvmActivity.getString(R.string.jzs), "utf8"));
            map.put("uin", rg0.j1.b().j());
            map.put("timeZone", URLEncoder.encode("" + x8.j0(), "utf8"));
            map.put("ostype", vn.q.f384896e);
            map.put("subScene", "" + i17);
            map.put("extInfo", ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().y());
            map.put("needCameraIcon", "0");
        } catch (Exception unused) {
        }
        mh4.w0 w0Var = (mh4.w0) bv4.n0.c(mh4.w0.class);
        BaseMvvmActivity baseMvvmActivity2 = this.f165004d;
        ((com.tencent.mm.plugin.websearch.d1) w0Var).ma(baseMvvmActivity2, i16, "", strF, true, map, baseMvvmActivity2.getResources().getString(R.string.k09), baseMvvmActivity.getResources().getColor(R.color.BW_93), true);
    }

    public final void j(o94.y yVar, int i16, String str, boolean z16, boolean z17) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "handleAddItemView curPos:%s lastPos:%s fromViewPager:%s fromCapture:%s", Integer.valueOf(this.I), Integer.valueOf(i16), Boolean.valueOf(z16), Boolean.valueOf(z17));
        boolean zK = h94.b0.k(yVar.f317461b);
        List list = this.H;
        if (zK) {
            BaseMvvmActivity activity = this.f165004d;
            kotlin.jvm.internal.o.g(activity, "activity");
            ((d1) d05.z.f207384a.a(activity).a(d1.class)).I3(((c1) ((ArrayList) list).get(this.I)).f164961b);
            return;
        }
        if (h94.b0.n(yVar.f317461b) && this.E) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ld(this.B);
            k(((c1) ((ArrayList) list).get(this.I)).f164961b);
            q(this.F, yVar.f317464e, yVar.f317465f, yVar.f317466g, str, false);
            return;
        }
        FrameLayout frameLayout = ((c1) ((ArrayList) list).get(this.I)).f164961b;
        ViewParent parent = this.A.getParent();
        if (parent == frameLayout) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "webview parent same, nto need remove and add", null);
            u();
        } else {
            if (parent != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "remove view from:" + i16 + ", hash:" + parent.hashCode(), null);
                ((ViewGroup) parent).removeView(this.A);
            }
            frameLayout.addView(this.A, new FrameLayout.LayoutParams(-1, -1));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "add view to:" + this.I + ",hash:" + frameLayout.hashCode(), null);
        }
        this.f165011m.v(yVar.f317464e, yVar.f317465f, yVar.f317466g, str, z16);
    }

    public final void k(FrameLayout frameLayout) {
        frameLayout.setBackgroundColor(frameLayout.getContext().getResources().getColor(R.color.BW_93, null));
        View view = this.B;
        if (view == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "[TopStoryLiteApp]video lite app view is null", null);
            return;
        }
        ViewParent parent = view.getParent();
        if (parent == frameLayout) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "[TopStoryLiteApp]handleAddVideoLiteAppView parent is ok, do nothing", null);
        } else {
            if (parent != null) {
                ((ViewGroup) this.B.getParent()).removeView(this.B);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "[TopStoryLiteApp]remove videoLiteApp from oldParent", null);
            }
            frameLayout.addView(this.B, new FrameLayout.LayoutParams(-1, -1));
            if (!this.C) {
                View view2 = this.B;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl", "handleAddVideoLiteAppView", "(Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl", "handleAddVideoLiteAppView", "(Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "[TopStoryLiteApp]add videoLiteApp view", null);
    }

    public final void l() {
        com.tencent.mm.plugin.topstory.ui.webview.l lVar = this.f165011m;
        if (lVar != null) {
            x3.h(new com.tencent.mm.plugin.topstory.ui.webview.p(lVar));
            this.f165004d.runOnUiThread(new s(this));
        }
    }

    public final boolean m(o94.y yVar) {
        if (yVar == null) {
            return false;
        }
        return ((h94.b0.n(yVar.f317461b) && this.E) || h94.b0.k(yVar.f317461b)) ? false : true;
    }

    public final void n(int i16) throws JSONException {
        o94.y yVar = (i16 < 0 || ((ArrayList) this.f165017q).size() <= i16) ? null : (o94.y) ((ArrayList) this.f165017q).get(i16);
        if (h() == null || yVar == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("toCategory", yVar.f317461b);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "notifyDidScrollExitPage json exception: " + e16.getMessage(), null);
        }
        if (h94.b0.n(h().f317461b) && this.E) {
            i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
            View view = this.B;
            ((com.tencent.mm.feature.lite.i) g0Var).getClass();
            if (view instanceof WxaLiteAppBaseView) {
                WxaLiteAppBaseView wxaLiteAppBaseView = (WxaLiteAppBaseView) view;
                if (!wxaLiteAppBaseView.H) {
                    wxaLiteAppBaseView.onPause();
                    wxaLiteAppBaseView.H = true;
                }
            }
            ((wa0.h0) ((xa0.g0) bv4.n0.c(xa0.g0.class))).sa(this.F, "didScrollExitPage", jSONObject);
            return;
        }
        if (h94.b0.n(yVar.f317461b) && this.E) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ld(this.B);
        }
        if (!m(h()) || m(yVar)) {
            return;
        }
        com.tencent.mm.plugin.topstory.ui.webview.l lVar = this.f165011m;
        String string = jSONObject.toString();
        lVar.getClass();
        l$$c l__c = new l$$c(lVar, "didScrollExitPage", string);
        if (x3.e()) {
            l__c.run();
        } else {
            x3.h(l__c);
        }
    }

    public final void o(int i16, int i17, int i18, int i19, int i26, HashMap map, boolean z16, boolean z17) {
        OnPageChanegeEvent onPageChanegeEvent = new OnPageChanegeEvent();
        ym ymVar = onPageChanegeEvent.f51925g;
        ymVar.f214659a = i16;
        ymVar.f214660b = "TopStoryTab_" + i17;
        ymVar.f214661c = i26;
        ymVar.f214662d = i18;
        ymVar.f214663e = i19;
        ymVar.f214664f = map;
        ymVar.f214665g = z16;
        ymVar.f214666h = z17;
        onPageChanegeEvent.e();
    }

    @Override // y45.u2
    public void onCancel() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "onCancel() called", null);
        h();
    }

    @Override // y45.u2
    public void onDrag() {
        h();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "onDrag() called", null);
    }

    @Override // y45.u2
    public void onSwipeBack() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "onSwipeBack() called", null);
    }

    public final void p(String str) {
        if (h() == null) {
            return;
        }
        if (h94.b0.n(h().f317461b) && this.E) {
            ((wa0.h0) ((xa0.g0) bv4.n0.c(xa0.g0.class))).sa(this.F, str, null);
        } else if (m(h())) {
            com.tencent.mm.plugin.topstory.ui.webview.l lVar = this.f165011m;
            lVar.getClass();
            l$$c l__c = new l$$c(lVar, str, "");
            if (x3.e()) {
                l__c.run();
            } else {
                x3.h(l__c);
            }
        }
    }

    public final void q(long j16, String str, int i16, int i17, String str2, boolean z16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "onTabSelected: %s, %s, %s, %s", str, Integer.valueOf(i16), Integer.valueOf(i17), str2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tabInfo", str);
            jSONObject.put("contentReddot", i16);
            jSONObject.put("numberReddot", i17);
            jSONObject.put("msgId", str2);
            jSONObject.put("isByScroll", z16);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "onTabSelected json exception: " + e16.getMessage(), null);
        }
        ((wa0.h0) ((xa0.g0) bv4.n0.c(xa0.g0.class))).sa(j16, "onTabSelected", jSONObject);
    }

    @Override // vh4.c
    public int q2() {
        return 0;
    }

    public boolean r() {
        if (this.f165026v) {
            l();
            return true;
        }
        if (this.X) {
            h94.d0.f(this.f165006f, "uiBackBtnClick", kc.c());
        } else if (!this.W) {
            h94.d0.f(this.f165006f, "uiBackBtnClickWithoutGetSearchData", kc.c());
        } else if (this.Y) {
            h94.d0.f(this.f165006f, "uiBackBtnClickWithoutH5Ready", kc.c());
        } else {
            h94.d0.f(this.f165006f, "uiBackBtnClickWithoutDataReady", kc.c());
        }
        e3.e(19);
        ((wb3.b0) ((f60.w) bv4.n0.c(f60.w.class))).da("OnBackBtnClick");
        boolean zQ = o94.u.q();
        BaseMvvmActivity baseMvvmActivity = this.f165004d;
        if (zQ && (baseMvvmActivity instanceof TopStoryHomeAffinityUI)) {
            baseMvvmActivity.moveTaskToBack(true);
            A();
            baseMvvmActivity.overridePendingTransition(R.anim.e4, R.anim.ed);
        } else if (this.f165005e) {
            baseMvvmActivity.finish();
        } else {
            baseMvvmActivity.moveTaskToBack(true);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "onBackBtnClick:isJumpTabFindWhenBack:%s ", Boolean.valueOf(this.f165006f.G));
        x96 x96Var = this.f165006f;
        if (x96Var.G) {
            boolean z16 = x96Var.I;
            Intent intent = new Intent();
            intent.setClassName(baseMvvmActivity, "com.tencent.mm.ui.LauncherUI");
            intent.putExtra("LauncherUI.switch.tab", "tab_find_friend");
            if (z16) {
                intent.putExtra("LauncherUI.FindMore.HighLightPreference", "find_friends_by_look");
            }
            intent.setFlags(67108864);
            BaseMvvmActivity baseMvvmActivity2 = this.f165004d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(baseMvvmActivity2, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl", "jumpToTabFind", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            baseMvvmActivity2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(baseMvvmActivity2, "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl", "jumpToTabFind", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:392:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x02bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(android.os.Bundle r41) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.topstory.ui.home.j.s(android.os.Bundle):void");
    }

    @Override // ti4.o
    public void showVKB() {
    }

    public void t() {
        View view;
        BaseMvvmActivity baseMvvmActivity = this.f165004d;
        WebSearchWebView webSearchWebView = this.f165009i;
        if (webSearchWebView != null) {
            webSearchWebView.A = null;
        }
        try {
            o94.y yVarH = h();
            if (yVarH != null) {
                ((v94.y) ((h94.y) bv4.n0.c(h94.y.class))).fa(baseMvvmActivity, "onDestroy", yVarH.f317461b, false);
            } else {
                ((v94.y) ((h94.y) bv4.n0.c(h94.y.class))).fa(baseMvvmActivity, "onDestroy", -1, false);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "onDestroy, homeContext.channelId = %s.", Integer.valueOf(this.f165006f.f414141s));
            if (this.f165011m != null) {
                p("onWebCommendLeaveFromFindPage");
                xa0.b0 b0Var = this.f165011m.f165246i;
                if (b0Var != null) {
                    ((tv4.a) b0Var).f367298a.f247425c = null;
                }
            }
            if (this.f165009i.getParent() != null && this.f165009i.getParent().equals(this.f165007g)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "webViewContainer remove topstoryWebview", null);
                this.f165007g.removeView(this.f165009i);
            }
            if (this.E && (view = this.B) != null && view.getParent() != null && (this.B.getParent() instanceof ViewGroup)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "container remove videoLiteAppView", null);
                ((ViewGroup) this.B.getParent()).removeView(this.B);
            }
        } catch (Exception unused) {
        }
        WebSearchWebView webSearchWebView2 = this.f165009i;
        if (webSearchWebView2 != null) {
            webSearchWebView2.removeJavascriptInterface("topStoryJSApi");
            this.f165009i.setWebChromeClient(null);
            this.f165009i.setWebViewClient(null);
            this.f165009i.destroy();
        }
        x96 x96Var = this.f165006f;
        long activityBrowseTimeMs = baseMvvmActivity.getActivityBrowseTimeMs();
        if (activityBrowseTimeMs > 0) {
            String str = String.format("%s,%s,%s,%s", Integer.valueOf(x96Var.f414134i), Long.valueOf(activityBrowseTimeMs), Integer.valueOf(x96Var.f414141s), Integer.valueOf(x96Var.f414143u));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryReportApiLogic", "reportTopStoryHomePageBrowseTime 15018 %s", str);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(15018, str);
        }
        h94.d0.f(this.f165006f, "uiOnDestroy", kc.c());
        ((wb3.b0) ((f60.w) bv4.n0.c(f60.w.class))).da("HomeUIOnDestroy");
        e3.e(18);
        com.tencent.mm.plugin.topstory.ui.webview.j jVar = this.f165008h;
        if (jVar != null) {
            jVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryWebData", "onUIDestroy", null);
            jVar.f364784d = null;
            jVar.f165229f.clear();
            jVar.f165228e.clear();
            jVar.f165230g.clear();
            rg0.j1.d().s(1943, jVar);
            rg0.j1.d().s(2582, jVar.f165234n);
            rg0.j1.d().s(2802, jVar.f165233m);
            rg0.j1.d().s(2906, jVar.f165232i);
        }
        this.Z.dead();
        rg0.j1.n().d(this.f165024t1);
        ((o94.p) ((o94.o) bv4.n0.c(o94.o.class))).f317443g = null;
        g94.p pVarAa = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa();
        if (pVarAa.f236892e == this.f165022s1) {
            pVarAa.f236892e = null;
        }
        w8 w8Var = (w8) bv4.n0.c(w8.class);
        androidx.lifecycle.k0 observer = this.f165015p0;
        ((x7) w8Var).getClass();
        kotlin.jvm.internal.o.g(observer, "observer");
        k9.f99851c0.removeObserver(observer);
        androidx.lifecycle.k0 observer2 = this.f165016p1;
        kotlin.jvm.internal.o.g(observer2, "observer");
        androidx.lifecycle.j0 j0Var = k9.Z;
        j0Var.removeObserver(observer2);
        androidx.lifecycle.k0 observer3 = this.f165029x0;
        kotlin.jvm.internal.o.g(observer3, "observer");
        androidx.lifecycle.j0 j0Var2 = k9.f99879q0;
        j0Var2.removeObserver(observer3);
        androidx.lifecycle.k0 observer4 = this.f165031y0;
        kotlin.jvm.internal.o.g(observer4, "observer");
        androidx.lifecycle.j0 j0Var3 = k9.f99883s0;
        j0Var3.removeObserver(observer4);
        androidx.lifecycle.k0 observer5 = this.f165010l1;
        kotlin.jvm.internal.o.g(observer5, "observer");
        androidx.lifecycle.j0 j0Var4 = k9.f99887u0;
        j0Var4.removeObserver(observer5);
        androidx.lifecycle.k0 observer6 = this.f165020r1;
        kotlin.jvm.internal.o.g(observer6, "observer");
        if (((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).sa()) {
            j0Var2.removeObserver(observer6);
            k9.f99881r0.removeObserver(observer6);
            j0Var3.removeObserver(observer6);
            k9.f99885t0.removeObserver(observer6);
            j0Var4.removeObserver(observer6);
            k9.f99889v0.removeObserver(observer6);
            k9.f99877p0.removeObserver(observer6);
            j0Var.removeObserver(observer6);
        }
        C(-1);
        A();
    }

    public void u() {
        StringBuilder sb6 = new StringBuilder("onH5RenderFinished canHideFakeIv:");
        sb6.append(this.V);
        sb6.append(" viewList.size():");
        List list = this.H;
        sb6.append(((ArrayList) list).size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", sb6.toString(), null);
        if (!this.V || ((ArrayList) list).size() <= 0) {
            this.V = true;
        } else {
            this.f165032z.postDelayed(new k(this, this.I), 100L);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:186|(12:188|(1:190)|193|295|194|(5:196|(1:198)(1:199)|200|(1:205)(1:204)|206)|207|208|293|209|210|216)(1:191)|192|193|295|194|(0)|207|208|293|209|210|216) */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0202, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0204, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0205, code lost:
    
        r8 = "MicroMsg.TopStory.TopStoryHomeUIComponentImpl";
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0206, code lost:
    
        r2 = null;
        com.tencent.mm.sdk.platformtools.m2.j(r8, "lite app extra data failed" + r0, null);
     */
    /* JADX WARN: Removed duplicated region for block: B:196:0x014b A[Catch: JSONException -> 0x0204, TryCatch #1 {JSONException -> 0x0204, blocks: (B:194:0x0129, B:196:0x014b, B:200:0x0159, B:202:0x0164, B:204:0x016e, B:206:0x017c, B:207:0x0196), top: B:295:0x0129 }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v(ea.i r23, boolean r24) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1165
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.topstory.ui.home.j.v(ea.i, boolean):void");
    }

    public void w(Intent intent) throws JSONException {
        BaseMvvmActivity activity = this.f165004d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "onNewIntent: ", null);
        ((wa0.h0) ((xa0.g0) bv4.n0.c(xa0.g0.class))).f390059e = true;
        x96 x96Var = new x96();
        try {
            x96Var.parseFrom(intent.getByteArrayExtra("key_context"));
        } catch (Exception unused) {
            activity.finish();
        }
        x96 x96Var2 = this.f165006f;
        x96Var2.f414130e = x96Var.f414130e;
        x96Var2.f414131f = x96Var.f414131f;
        x96Var2.f414134i = x96Var.f414134i;
        x96Var2.f414136n = x96Var.f414136n;
        x96Var2.f414145w = com.tencent.mm.plugin.websearch.o1.b();
        x96 x96Var3 = this.f165006f;
        x96Var3.H = x96Var.H;
        x96Var3.K = x96Var.K;
        x96Var3.f414128J = x96Var.f414128J;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((d) d05.z.f207384a.a(activity).a(d.class)).B3(this.f165006f);
        h94.d0.f(this.f165006f, "uiOnNewIntent", kc.c());
        e3.e(20);
        this.f165011m.t("onNewIntent");
        o94.y yVarH = h();
        if (yVarH != null) {
            ((v94.y) ((h94.y) bv4.n0.c(h94.y.class))).fa(activity, "onNewIntent", yVarH.f317461b, false);
        }
        x7 x7Var = (x7) ((w8) bv4.n0.c(w8.class));
        x7Var.ya(this.f165029x0);
        x7Var.Ba(this.f165031y0);
        x7Var.Ca(this.f165010l1);
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "initSelectTab: intent is null", null);
        } else {
            int intExtra = intent.getIntExtra("key_chosetab", 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "initSelectTab: choseTabCategory:%s", Integer.valueOf(intExtra));
            TabLayout tabLayout = (TabLayout) activity.findViewById(R.id.nup);
            Iterator it = ((ArrayList) this.f165017q).iterator();
            while (it.hasNext()) {
                o94.y yVar = (o94.y) it.next();
                int i16 = yVar.f317461b;
                if (i16 == intExtra) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "initSelectTab category %s", Integer.valueOf(i16));
                    ea.i iVar = yVar.f317472m;
                    if (iVar != null) {
                        iVar.b();
                        ((c1) ((ArrayList) this.H).get(yVar.f317472m.f219939e)).f164962c.setVisibility(8);
                    }
                }
            }
            if (tabLayout.getSelectedTabPosition() < 0) {
                tabLayout.k(0).b();
            }
            if (((ArrayList) this.f165017q).size() == 1) {
                tabLayout.setSelectedTabIndicator(0);
                tabLayout.setSelectedTabIndicatorColor(0);
            }
        }
        p("onWebCommendEnterFromFindPage");
        D();
        f();
        ((y1) d05.z.f207384a.a(activity).a(y1.class)).B3(intent);
    }

    public void x() throws JSONException {
        h94.d0.f(this.f165006f, "uiOnPause", kc.c());
        com.tencent.mm.plugin.topstory.ui.webview.l lVar = this.f165011m;
        if (lVar != null) {
            lVar.t("onPause");
        }
        WebSearchWebView webSearchWebView = this.f165009i;
        if (webSearchWebView != null) {
            webSearchWebView.onPause();
        }
        this.f165027w = false;
        this.f165028x = true;
        if (((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).aa() != null) {
            int iJ = this.f165023t;
            if (iJ == 0) {
                iJ = o94.u.j();
            }
            if (h94.b0.m(iJ)) {
                ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).aa().d(104, false, false);
            } else if (h94.b0.l(iJ)) {
                ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).aa().d(103, false, false);
            }
        }
        o94.y yVarH = h();
        if (yVarH != null) {
            h94.y yVar = (h94.y) bv4.n0.c(h94.y.class);
            ((v94.y) yVar).fa(this.f165004d, "onPause", yVarH.f317461b, false);
        }
        if (yVarH != null) {
            o(1, this.I, yVarH.f317481v, yVarH.f317482w, yVarH.hashCode(), null, true, yVarH.f317483x);
        }
    }

    public void y() throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "onResume() called ", null);
        h94.d0.f(this.f165006f, "uiOnResume", kc.c());
        com.tencent.mm.plugin.topstory.ui.webview.l lVar = this.f165011m;
        if (lVar != null) {
            lVar.t("onResume");
        }
        WebSearchWebView webSearchWebView = this.f165009i;
        if (webSearchWebView != null) {
            webSearchWebView.onResume();
        }
        ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).da();
        for (o94.y yVar : this.f165017q) {
            if (yVar.f317466g > 0) {
                if (h94.b0.l(yVar.f317461b)) {
                    e3.i(((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().r(), 107, 2, yVar.f317466g, 0L, "");
                }
            } else if (yVar.f317465f > 0) {
                if (h94.b0.l(yVar.f317461b)) {
                    e3.i(((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().f236889b, 107, 1, 0, 0L, "");
                } else if (h94.b0.m(yVar.f317461b)) {
                    fa6 fa6Var = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().f236888a;
                    fa6Var.f398926d = yVar.f317467h;
                    e3.i(fa6Var, 107, 3, 0, 0L, "");
                }
            }
        }
        this.f165027w = true;
        this.f165028x = false;
        this.L = false;
        final o94.y yVarH = h();
        if (yVarH != null) {
            h94.y yVar2 = (h94.y) bv4.n0.c(h94.y.class);
            ((v94.y) yVar2).fa(this.f165004d, "onResume", yVarH.f317461b, false);
        }
        if (yVarH != null) {
            new Handler().postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.topstory.ui.home.j$$b
                @Override // java.lang.Runnable
                public final void run() {
                    j jVar = this.f165034d;
                    int i16 = jVar.I;
                    o94.y yVar3 = yVarH;
                    jVar.o(0, i16, yVar3.f317481v, yVar3.f317482w, yVar3.hashCode(), null, true, yVar3.f317483x);
                }
            }, 500L);
        }
    }

    public void z(Bundle bundle) {
        try {
            bundle.putAll(this.f165004d.getIntent().getExtras());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "onSaveInstanceState %s", this.f165006f.f414138p);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", e16, "onSaveInstanceState", new Object[0]);
        }
    }
}

package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.vt2;

/* loaded from: classes2.dex */
public final class mr extends y42.o {

    /* renamed from: h, reason: collision with root package name */
    public vt2 f102653h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f102654i;

    @Override // y42.k, y42.u2
    public void c(c75.s0 holder, View jumpView, y42.l0 infoEx) {
        String necessary_params;
        JSONObject jSONObject;
        FinderItem feedObject;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.c(holder, jumpView, infoEx);
        NativeInfo native_info = infoEx.f429607a.getNative_info();
        if (native_info == null || (necessary_params = native_info.getNecessary_params()) == null) {
            necessary_params = "";
        }
        try {
            jSONObject = new JSONObject(necessary_params);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.JumperUtils", e16.getMessage(), null);
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        vt2 vt2Var = new vt2();
        vt2Var.f412819d = jSONObject.optString(gl.d4.COL_ID);
        vt2Var.f412820e = jSONObject.optInt("type");
        vt2Var.f412821f = jSONObject.optInt("sdk_version");
        vt2Var.f412828p = ah0.v.Y(y42.t2.f429717a.q(necessary_params));
        this.f102653h = vt2Var;
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        long j16 = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? 0L : feedObject.field_id;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        HashMap map = new HashMap();
        if (vt2Var.f412820e == 3) {
            String str = vt2Var.f412819d;
            if (str == null) {
                str = "";
            }
            map.put("shooting_templateid", str);
        } else {
            String str2 = vt2Var.f412819d;
            if (str2 == null) {
                str2 = "";
            }
            map.put("templateid", str2);
        }
        map.put("template_type", Integer.valueOf(vt2Var.f412820e));
        String str3 = vt2Var.f412825m;
        map.put("music_id", str3 != null ? str3 : "");
        map.put("feed_id", ((fk2.f3) bv4.n0.c(fk2.f3.class)).sa(j16));
        kq1.a aVar = (kq1.a) vVar;
        aVar.Xd(jumpView, map);
        aVar.pe(jumpView, "shoot_same_video");
        aVar.ae(jumpView, 40, 25496);
    }

    @Override // y42.k, y42.u2
    public void e(boolean z16, c75.s0 holder, View jumpView, y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.e(z16, holder, jumpView, infoEx);
        this.f102654i = false;
    }

    @Override // y42.k
    public void l() {
        vt2 vt2Var = this.f102653h;
        oh5.f0 f0Var = null;
        String str = vt2Var != null ? vt2Var.f412819d : null;
        if (this.f102654i || str == null) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(jb0.v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        synchronized (vj2.u.f383465c) {
            try {
                Result.Companion companion = Result.INSTANCE;
                com.tencent.mm.sdk.platformtools.m2.j("ShootComposingTemplateManager", "cancel preload templateId:".concat(str), null);
                kotlinx.coroutines.q2 q2Var = (kotlinx.coroutines.q2) vj2.u.f383466d.remove(str);
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                    f0Var = oh5.f0.f319900a;
                }
                Result.m311constructorimpl(f0Var);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
        }
    }

    @Override // y42.k
    public void m() {
        bv4.m mVarC = bv4.n0.c(zj0.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((js0.m0) ((zj0.h0) mVarC)).Pa();
        vt2 vt2Var = this.f102653h;
        if (vt2Var != null && vt2Var.f412820e == 3) {
            bv4.m mVarC2 = bv4.n0.c(iw1.e0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            if (((oy1.e) ((iw1.e0) mVarC2)).sa(iw1.c0.clicfg_finder_maas_record_template_preload_in_feed, 0) == 1) {
                String str = vt2Var.f412819d;
                if (str == null || wk5.n0.K(str)) {
                    return;
                }
                bv4.m mVarC3 = bv4.n0.c(iw1.e0.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                boolean z16 = ((oy1.e) ((iw1.e0) mVarC3)).sa(iw1.c0.clicfg_finder_maas_record_template_auto_retry, 1) == 1;
                bv4.m mVarC4 = bv4.n0.c(jb0.v.class);
                kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                jb0.v vVar = (jb0.v) mVarC4;
                String str2 = vt2Var.f412819d;
                if (str2 == null) {
                    str2 = "";
                }
                ((f12.o2) vVar).Ka(53, str2, z16);
            }
        }
    }

    @Override // y42.o, y42.k
    public void s(c75.s0 holder, View jumpView, y42.l0 infoEx) {
        String str;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.s(holder, jumpView, infoEx);
        this.f102654i = true;
        vt2 vt2Var = this.f102653h;
        if (vt2Var == null || (str = vt2Var.f412819d) == null) {
            return;
        }
        ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).getClass();
        vj2.u.f383463a.c(str);
    }

    @Override // y42.k
    public boolean u() {
        return true;
    }
}

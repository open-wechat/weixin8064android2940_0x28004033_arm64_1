package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.Html5Info;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class qo {
    public qo(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Context context, FinderJumpInfo jumpInfo) {
        String url;
        jp1 jp1Var;
        String necessary_params;
        JSONObject jSONObject;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveH5HalfBubble", "bannerJumpImpl business_type:%d", Integer.valueOf(jumpInfo.getBusiness_type()));
        int jumpinfo_type = jumpInfo.getJumpinfo_type();
        if (jumpinfo_type != 1) {
            Object objValueOf = "";
            if (jumpinfo_type == 2) {
                Html5Info html5_info = jumpInfo.getHtml5_info();
                if (html5_info == null || (url = html5_info.getUrl()) == null) {
                    url = "";
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveH5HalfBubble", "jump half h5 url:%s", url);
                if (jumpInfo.getHtml5_info() == null || TextUtils.isEmpty(url)) {
                    com.tencent.mm.sdk.platformtools.m2.e("FinderLiveH5HalfBubble", "jumpToHalfScreenH5 html5_info is null or url is empty", null);
                    return;
                }
                Html5Info html5_info2 = jumpInfo.getHtml5_info();
                if (html5_info2 != null && html5_info2.getStyle() == 1) {
                    Html5Info html5_info3 = jumpInfo.getHtml5_info();
                    int height_percent = html5_info3 != null ? html5_info3.getHeight_percent() : 0;
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveH5HalfBubble", "show HalfScreenWebView heightPercent:" + height_percent, null);
                    if (height_percent < y62.er.X || height_percent > y62.er.Y) {
                        height_percent = 75;
                    }
                    float f16 = height_percent / 100;
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveH5HalfBubble", "realScreenHeightPercent:" + f16, null);
                    boolean z16 = jumpInfo.getSupport_share() != 2;
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveH5HalfBubble", "canShowMenu:" + z16, null);
                    bv4.m mVarC = bv4.n0.c(yb0.q2.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    yb0.q2 q2Var = (yb0.q2) mVarC;
                    tb2.e eVar = qb2.nc.E;
                    String strE = eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).f444185n : null;
                    if (md2.k4.f304092a.A1()) {
                        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                        kotlin.jvm.internal.o.f(context2, "getContext(...)");
                        strE = np2.c.e(context2);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    if (strE == null) {
                        strE = "";
                    }
                    jSONObject2.putOpt("finderId", strE);
                    tb2.e eVar2 = qb2.nc.E;
                    if (eVar2 != null && (jp1Var = ((zd2.x0) eVar2.a(zd2.x0.class)).f444317q) != null) {
                        objValueOf = Long.valueOf(jp1Var.getLong(0));
                    }
                    jSONObject2.putOpt("liveId", objValueOf);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveH5HalfBubble", "getBannerHalfParam:%s", jSONObject2.toString());
                    String string = jSONObject2.toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    Object objSc = yb0.q2.Sc(q2Var, context, url, null, new com.tencent.mm.plugin.webview.ui.tools.widget.n1(f16, 0.0f, string, false, z16, 0, false, false, 0, false, false, 0, false, false, false, null, false, 0, false, 0, false, 2097130, null), 4, null);
                    com.tencent.mm.plugin.webview.ui.tools.widget.m1 m1Var = (com.tencent.mm.plugin.webview.ui.tools.widget.m1) objSc;
                    m1Var.show();
                    m1Var.H(new oo());
                    ((r05.d) objSc).f341338o = po.f107876d;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveH5HalfBubble", "show FullScreenWebView", null);
                    Intent intent = new Intent();
                    intent.putExtra("rawUrl", url);
                    intent.putExtra("convertActivityFromTranslucent", true);
                    oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
                }
            } else if (jumpinfo_type == 3) {
                NativeInfo native_info = jumpInfo.getNative_info();
                Integer numValueOf = native_info != null ? Integer.valueOf(native_info.getNative_type()) : null;
                NativeInfo native_info2 = jumpInfo.getNative_info();
                if (native_info2 == null || (necessary_params = native_info2.getNecessary_params()) == null) {
                    necessary_params = "";
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveH5HalfBubble", "jump native necessary_params:%s", necessary_params);
                try {
                    jSONObject = new JSONObject(necessary_params);
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("FinderLiveH5HalfBubble", e16, "", new Object[0]);
                    jSONObject = null;
                }
                JSONObject jSONObject3 = jSONObject == null ? new JSONObject() : jSONObject;
                ld2.r rVar = ld2.r.f297773a;
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    rVar.a(context, jSONObject3);
                } else if (numValueOf != null && numValueOf.intValue() == 2) {
                    rVar.b(context, jSONObject3);
                } else if (numValueOf != null && numValueOf.intValue() == 3) {
                    ((com.tencent.mm.plugin.finder.assist.j0) ((dz0.na) bv4.n0.c(dz0.na.class))).getClass();
                    y42.t2.f429717a.P(context, 0L, jSONObject3, 0);
                } else if (numValueOf != null && numValueOf.intValue() == 4) {
                    rVar.c(context, jSONObject3);
                } else {
                    if (numValueOf != null && numValueOf.intValue() == 5) {
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject3.put("action", "openFinderMultiMoreLive");
                            jSONObject4.put("extInfo", jSONObject3);
                            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                            pp2.m9.d(b32.a1.f11528a, context, jSONObject4.toString(), null, null, 12, null);
                            return;
                        } catch (Exception e17) {
                            com.tencent.mm.sdk.platformtools.m2.n("FinderLiveH5HalfBubble", e17, "openFinderView", new Object[0]);
                            return;
                        }
                    }
                    if (numValueOf != null && numValueOf.intValue() == 9) {
                        d05.z zVar = d05.z.f207384a;
                        if (!(context instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(bd2.v.class);
                        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                        bd2.v vVar = (bd2.v) c1VarA;
                        bd2.q qVar = vVar.f14522f;
                        if (qVar != null) {
                            qVar.h(false, null);
                        }
                        vVar.f14525i.c();
                    }
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveH5HalfBubble", "jump mini app not implement", null);
        }
        ac2.l.f2427a.b(ac2.a.f2363m);
    }
}

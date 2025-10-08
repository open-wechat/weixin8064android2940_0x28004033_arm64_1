package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.stub.WebViewStubTempUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;

/* loaded from: classes.dex */
public class j5 implements ru0.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f175090d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175091e;

    public j5(y0 y0Var, String str) {
        this.f175091e = y0Var;
        this.f175090d = str;
    }

    @Override // ru0.d
    public boolean m6(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18, Bundle bundle) {
        y0 y0Var = this.f175091e;
        if (!z16) {
            if (y0Var.P == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "is not ok, already callback", null);
                return false;
            }
            if (!y0Var.R && !com.tencent.mm.sdk.platformtools.l2.a()) {
                y0Var.R = true;
                if (((HashMap) y0Var.f175433e.f247333a).containsKey("forbidAlert") ? ((String) ((HashMap) y0Var.f175433e.f247333a).get("forbidAlert")).equals("true") : false) {
                    y0Var.S = true;
                    y0Var.j5(y0Var.f175433e, "geo_location:fail_gps_closed", null);
                    return true;
                }
                Context context = y0Var.f175432d;
                if (context != null) {
                    WebViewStubTempUI.L6(context, y0Var.f175455x, false, js4.m.a(context).getString(R.string.fs_), js4.m.a(y0Var.f175432d).getString(R.string.f46545yv), js4.m.a(y0Var.f175432d).getString(R.string.g6z), js4.m.a(y0Var.f175432d).getString(R.string.f46319sg), new h5(this), new i5(this));
                }
            }
            if (y0Var.R && y0Var.S) {
                y0Var.Q.removeCallbacksAndMessages(null);
                y0Var.P = null;
                y0Var.j5(y0Var.f175433e, "geo_location:fail_gps_closed", null);
            }
            return true;
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var = y0Var.Q;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        ru0.e eVar = y0Var.N;
        if (eVar != null) {
            ((ru0.p) eVar).k(y0Var.P);
        }
        if (y0Var.P == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "already callback", null);
            return false;
        }
        y0Var.P = null;
        HashMap map = new HashMap();
        map.put("longitude", Float.valueOf(f16));
        map.put("latitude", Float.valueOf(f17));
        map.put(TPReportKeys.Common.COMMON_NETWORK_SPEED, Double.valueOf(d16));
        map.put("accuracy", Double.valueOf(d17));
        map.put("type", this.f175090d);
        if (bundle != null) {
            map.put("indoor_building_id", bundle.getString("indoor_building_id"));
            map.put("indoor_building_floor", bundle.getString("indoor_building_floor"));
            map.put("indoor_building_type", Integer.valueOf(bundle.getInt("indoor_building_type")));
        }
        com.tencent.mm.plugin.webview.core.u3 u3Var = com.tencent.mm.plugin.webview.core.u3.f171966a;
        if (((Boolean) ((oh5.n) com.tencent.mm.plugin.webview.core.u3.f171970e).getValue()).booleanValue()) {
            y0Var.T = map;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "startGeoLocation cache retValues", null);
        }
        y0Var.j5(y0Var.f175433e, "geo_location:ok", map);
        return false;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        return false;
    }
}

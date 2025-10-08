package com.tencent.mm.wallet_core.model;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.jx;
import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.kt3;
import wq4.mc5;

/* loaded from: classes10.dex */
public abstract class f0 {
    public static kt3 a(JSONObject jSONObject) {
        if (jSONObject == null) {
            m2.s("MicroMsg.JumpItemUtil", "createFromJSONObject() jsonObject == null", null);
            return null;
        }
        kt3 kt3Var = new kt3();
        kt3Var.f403433d = jSONObject.optString("wording");
        kt3Var.f403434e = jSONObject.optInt("action");
        kt3Var.f403435f = jSONObject.optString("url");
        kt3Var.f403436g = jSONObject.optString(d4.COL_USERNAME);
        kt3Var.f403437h = jSONObject.optString("pagepath");
        return kt3Var;
    }

    public static JSONObject b(kt3 kt3Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("wording", kt3Var.f403433d);
            jSONObject.put("action", kt3Var.f403434e);
            jSONObject.put("url", kt3Var.f403435f);
            jSONObject.put(d4.COL_USERNAME, kt3Var.f403436g);
            jSONObject.put("pagepath", kt3Var.f403437h);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JumpItemUtil", "getJSONObject() Exception: %s", e16.getMessage());
        }
        return jSONObject;
    }

    public static void c(Context context, kt3 kt3Var, Object obj, e0 e0Var) {
        Object[] objArr = new Object[2];
        objArr[0] = kt3Var == null ? e(kt3Var) : "null";
        objArr[1] = e0Var != null ? "no null" : "null";
        m2.j("MicroMsg.JumpItemUtil", "handleAction() jumpItem:%s iJumpItemCallback:%s", objArr);
        if (kt3Var == null) {
            return;
        }
        int i16 = kt3Var.f403434e;
        if (i16 != 0) {
            if (i16 != 1) {
                if (i16 != 2) {
                    if (i16 == 3) {
                        Intent intent = new Intent();
                        intent.putExtra("rawUrl", kt3Var.f403435f);
                        com.tencent.mm.wallet_core.ui.r1.W(context, intent);
                    } else if (i16 == 4) {
                        try {
                            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
                            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
                            jxVar.f213336a = kt3Var.f403436g;
                            jxVar.f213337b = kt3Var.f403437h;
                            if (e0Var != null) {
                                jxVar.f213339d = e0Var.b();
                            } else {
                                jxVar.f213339d = 1000;
                            }
                            jxVar.f213338c = 0;
                            jxVar.f213341f = context;
                            startAppBrandUIFromOuterEvent.e();
                        } catch (Exception e16) {
                            m2.e("MicroMsg.JumpItemUtil", "handleAction() Exception: %s", e16.getMessage());
                        }
                    } else if (i16 == 5 && e0Var != null) {
                        e0Var.e(obj);
                    }
                } else if (e0Var != null) {
                    e0Var.c(obj);
                }
            } else if (e0Var != null) {
                e0Var.f(obj);
            }
        } else if (e0Var != null) {
            e0Var.d(obj);
        }
        if (e0Var != null) {
            e0Var.a(obj);
        }
    }

    public static void d(Context context, mc5 mc5Var, Object obj, e0 e0Var) {
        if (mc5Var == null) {
            m2.j("MicroMsg.JumpItemUtil", "showRemindWin() remindWin == null", null);
        } else {
            tw4.e1.B(context, mc5Var.f404843d, "", mc5Var.f404844e.f403433d, context.getString(R.string.f46319sg), false, new v(context, mc5Var, obj, e0Var), new w()).show();
        }
    }

    public static String e(kt3 kt3Var) {
        if (kt3Var == null) {
            return "JumpItem{null}";
        }
        return "JumpItem{wording='" + kt3Var.f403433d + "', action=" + kt3Var.f403434e + ", url='" + kt3Var.f403435f + "', username='" + kt3Var.f403436g + "', pagepath='" + kt3Var.f403437h + "'}";
    }
}

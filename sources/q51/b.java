package q51;

import android.graphics.Color;
import android.view.View;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;
import r51.c3;
import r51.f3;
import r51.m2;
import r51.n2;
import r51.o2;
import r51.y2;

/* loaded from: classes11.dex */
public abstract class b extends com.tencent.mm.plugin.appbrand.jsapi.f {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:40:0x001a  */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l r3, org.json.JSONObject r4, int r5) {
        /*
            r2 = this;
            java.lang.String r3 = r2.k()
            java.util.Map r4 = r51.b3.f342088a
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r4 == 0) goto Le
            goto L6c
        Le:
            r3.getClass()
            int r4 = r3.hashCode()
            r5 = -1
            r0 = 0
            switch(r4) {
                case -1949215789: goto L32;
                case -384482333: goto L27;
                case 1282356792: goto L1c;
                default: goto L1a;
            }
        L1a:
            r4 = r5
            goto L3c
        L1c:
            java.lang.String r4 = "removeMap"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L25
            goto L1a
        L25:
            r4 = 2
            goto L3c
        L27:
            java.lang.String r4 = "insertMap"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L30
            goto L1a
        L30:
            r4 = 1
            goto L3c
        L32:
            java.lang.String r4 = "updateMap"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L3b
            goto L1a
        L3b:
            r4 = r0
        L3c:
            switch(r4) {
                case 0: goto L5d;
                case 1: goto L5e;
                case 2: goto L5b;
                default: goto L3f;
            }
        L3f:
            java.util.Map r4 = r51.b3.f342088a
            java.util.HashMap r4 = (java.util.HashMap) r4
            boolean r1 = r4.containsKey(r3)
            if (r1 == 0) goto L59
            java.lang.Object r3 = r4.get(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r3 = r3 * 5
            int r3 = r3 + 20
            int r0 = r0 + r3
            goto L5e
        L59:
            r0 = r5
            goto L5e
        L5b:
            r0 = 6
            goto L5e
        L5d:
            r0 = 3
        L5e:
            if (r0 != r5) goto L69
            java.lang.String r3 = "Luggage.MapReporter"
            java.lang.String r4 = "key is -1, may be err"
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r3, r4, r5)
            goto L6c
        L69:
            r51.b3.a(r0)
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q51.b.A(com.tencent.mm.plugin.appbrand.jsapi.l, org.json.JSONObject, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C(com.tencent.mm.plugin.appbrand.jsapi.l r6, int r7, java.lang.String r8, boolean r9, boolean r10) {
        /*
            r5 = this;
            r6.a(r7, r8)
            java.lang.String r6 = r5.k()
            java.util.Map r7 = r51.b3.f342088a
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r7 == 0) goto L11
            goto L9b
        L11:
            r6.getClass()
            int r7 = r6.hashCode()
            r8 = -1949215789(0xffffffff8bd153d3, float:-8.0629996E-32)
            r0 = 1
            r1 = 2
            r2 = -1
            if (r7 == r8) goto L41
            r8 = -384482333(0xffffffffe91543e3, float:-1.1278158E25)
            if (r7 == r8) goto L36
            r8 = 1282356792(0x4c6f3638, float:6.2707936E7)
            if (r7 == r8) goto L2b
            goto L49
        L2b:
            java.lang.String r7 = "removeMap"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L34
            goto L49
        L34:
            r7 = r1
            goto L4c
        L36:
            java.lang.String r7 = "insertMap"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L3f
            goto L49
        L3f:
            r7 = r0
            goto L4c
        L41:
            java.lang.String r7 = "updateMap"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L4b
        L49:
            r7 = r2
            goto L4c
        L4b:
            r7 = 0
        L4c:
            r8 = 4
            r3 = 5
            if (r7 == 0) goto L88
            if (r7 == r0) goto L82
            if (r7 == r1) goto L7b
            java.util.Map r7 = r51.b3.f342088a
            java.util.HashMap r7 = (java.util.HashMap) r7
            boolean r4 = r7.containsKey(r6)
            if (r4 == 0) goto L79
            java.lang.Object r6 = r7.get(r6)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r6 = r6 * r3
            int r6 = r6 + 20
            if (r10 == 0) goto L73
            if (r9 == 0) goto L71
            r0 = 3
            goto L77
        L71:
            r0 = r8
            goto L77
        L73:
            if (r9 == 0) goto L76
            goto L77
        L76:
            r0 = r1
        L77:
            int r6 = r6 + r0
            goto L8d
        L79:
            r6 = r2
            goto L8d
        L7b:
            if (r9 == 0) goto L7f
            r6 = 7
            goto L8d
        L7f:
            r6 = 8
            goto L8d
        L82:
            if (r9 == 0) goto L85
            goto L86
        L85:
            r0 = r1
        L86:
            r6 = r0
            goto L8d
        L88:
            if (r9 == 0) goto L8b
            goto L8c
        L8b:
            r8 = r3
        L8c:
            r6 = r8
        L8d:
            if (r6 != r2) goto L98
            java.lang.String r6 = "Luggage.MapReporter"
            java.lang.String r7 = "key is -1, may be err"
            r8 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r6, r7, r8)
            goto L9b
        L98:
            r51.b3.a(r6)
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q51.b.C(com.tencent.mm.plugin.appbrand.jsapi.l, int, java.lang.String, boolean, boolean):void");
    }

    public o2 D(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        int color;
        int color2;
        JSONObject jSONObject5;
        int color3;
        int color4;
        int color5;
        JSONObject jSONObject6;
        o2 o2Var = new o2();
        if (jSONObject2.has("joinCluster")) {
            o2Var.f342261a = jSONObject2.optBoolean("joinCluster", false);
        }
        if (jSONObject2.has("clusterId")) {
            o2Var.f342262b = jSONObject2.optInt("clusterId", -1);
        }
        if (jSONObject2.has("latitude") && jSONObject2.has("longitude")) {
            double dF = x8.F(jSONObject2.optString("latitude"), 0.0d);
            double dF2 = x8.F(jSONObject2.optString("longitude"), 0.0d);
            o2Var.f342263c = dF;
            o2Var.f342264d = dF2;
        }
        String strOptString = jSONObject2.optString("iconPath");
        float fH = zc1.z.h(jSONObject2, "width", 0.0f);
        float fH2 = zc1.z.h(jSONObject2, "height", 0.0f);
        if (!x8.K0(strOptString) && lVar.B(l21.e.class) != null) {
            o2Var.f342265e = ((l21.e) lVar.B(l21.e.class)).Z(lVar, strOptString);
            o2Var.f342269i = fH;
            o2Var.f342270j = fH2;
        }
        o2Var.f342266f = (float) jSONObject2.optDouble(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, 0.0d);
        o2Var.f342267g = (float) jSONObject2.optDouble("alpha", 1.0d);
        o2Var.f342268h = jSONObject2.optString("data");
        o2Var.f342276p = jSONObject2.optString("ariaLabel");
        o2Var.f342277q = jSONObject2.optString("collision", "");
        o2Var.f342278r = jSONObject2.optString("collisionRelation", "alone");
        if (jSONObject2.has("anchor")) {
            try {
                jSONObject3 = new JSONObject(jSONObject2.optString("anchor"));
            } catch (JSONException unused) {
                jSONObject3 = null;
            }
            if (jSONObject3 != null) {
                float fOptDouble = (float) jSONObject3.optDouble("x", 0.5d);
                float fOptDouble2 = (float) jSONObject3.optDouble("y", 1.0d);
                o2Var.f342271k = fOptDouble;
                o2Var.f342272l = fOptDouble2;
            } else {
                o2Var.f342271k = 0.5f;
                o2Var.f342272l = 1.0f;
            }
        }
        o2Var.f342273m = jSONObject2.optInt("zIndex", 0);
        String strOptString2 = jSONObject2.optString("label");
        if (!x8.K0(strOptString2)) {
            try {
                jSONObject4 = new JSONObject(strOptString2);
            } catch (JSONException unused2) {
                jSONObject4 = null;
            }
            if (jSONObject4 != null) {
                String strOptString3 = jSONObject4.optString("content");
                try {
                    color = zc1.z.l(jSONObject4.optString("color", "#000000"));
                } catch (Exception unused3) {
                    color = Color.parseColor("#000000");
                }
                int iOptInt = jSONObject4.optInt("fontSize", 12);
                int iJ = zc1.z.j(jSONObject4, "anchorX", zc1.z.j(jSONObject4, "x", 0));
                int iJ2 = zc1.z.j(jSONObject4, "anchorY", zc1.z.j(jSONObject4, "y", 0));
                int iJ3 = zc1.z.j(jSONObject4, "borderRadius", 0);
                int iJ4 = zc1.z.j(jSONObject4, "borderWidth", 0);
                int iA = zc1.z.a(jSONObject4.optString("borderColor"));
                try {
                    color2 = zc1.z.l(jSONObject4.optString("bgColor", ""));
                } catch (Exception unused4) {
                    color2 = Color.parseColor("#000000");
                }
                int iJ5 = zc1.z.j(jSONObject4, "padding", 0);
                String strOptString4 = jSONObject4.optString("textAlign", "");
                int iJ6 = zc1.z.j(jSONObject4, "width", -1);
                int iJ7 = zc1.z.j(jSONObject4, "height", -1);
                String strOptString5 = jSONObject4.optString("collision", "");
                n2 n2Var = new n2(strOptString3, color, iOptInt, iJ, iJ2, color2, iJ3, iJ4, iA, strOptString4, iJ5);
                o2Var.f342280t = n2Var;
                n2Var.f342255m = iJ6;
                n2Var.f342254l = iJ7;
                n2Var.f342256n = strOptString5;
            }
        }
        String strOptString6 = jSONObject2.optString("callout");
        if (!x8.K0(strOptString6)) {
            try {
                jSONObject5 = new JSONObject(strOptString6);
            } catch (JSONException unused5) {
                jSONObject5 = null;
            }
            if (jSONObject5 != null) {
                String strOptString7 = jSONObject5.optString("content");
                try {
                    color3 = zc1.z.l(jSONObject5.optString("color", "#000000"));
                } catch (Exception unused6) {
                    color3 = Color.parseColor("#000000");
                }
                int iOptInt2 = jSONObject5.optInt("fontSize", 12);
                int iJ8 = zc1.z.j(jSONObject5, "borderRadius", 0);
                int iJ9 = zc1.z.j(jSONObject5, "borderWidth", 0);
                int iA2 = zc1.z.a(jSONObject5.optString("borderColor"));
                try {
                    color4 = zc1.z.l(jSONObject5.optString("bgColor", "#000000"));
                } catch (Exception unused7) {
                    color4 = Color.parseColor("#000000");
                }
                int iJ10 = zc1.z.j(jSONObject5, "padding", 0);
                try {
                    color5 = zc1.z.l(jSONObject5.optString("shadowColor", "#000000"));
                } catch (Exception unused8) {
                    color5 = Color.parseColor("#000000");
                }
                o2Var.f342279s = new m2(strOptString7, color3, iOptInt2, iJ8, color4, iJ9, iA2, iJ10, color5, (!jSONObject5.has("shadowColor") || x8.K0(jSONObject5.optString("shadowColor", ""))) ? 0 : jSONObject5.optInt("shadowOpacity"), zc1.z.j(jSONObject5, "shadowOffsetX", 0), zc1.z.j(jSONObject5, "shadowOffsetY", 0), zc1.z.j(jSONObject5, "shadowBlurRadius", 0), jSONObject5.optInt("display", 0), jSONObject5.optString("textAlign", ""), zc1.z.j(jSONObject5, "anchorX", 0), zc1.z.j(jSONObject5, "anchorY", 0));
            }
        }
        String strOptString8 = jSONObject2.optString("customCallout");
        if (!x8.K0(strOptString8)) {
            try {
                jSONObject6 = new JSONObject(strOptString8);
            } catch (JSONException unused9) {
                jSONObject6 = null;
            }
            if (jSONObject6 != null) {
                int iOptInt3 = jSONObject6.optInt("viewId", 0);
                int iOptInt4 = jSONObject6.optInt("display", 0);
                boolean zOptBoolean = jSONObject.optBoolean("independent", false);
                int iJ11 = zc1.z.j(jSONObject6, "anchorX", 0);
                int iJ12 = zc1.z.j(jSONObject6, "anchorY", 0);
                com.tencent.mm.plugin.appbrand.jsapi.t tVarE = ((c41.k) lVar.B(c41.k.class)).E(lVar, jSONObject);
                if (tVarE == null || tVarE.q(zOptBoolean) == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseMapJsApi", "componentView or CustomViewContainer is null", null);
                } else {
                    View viewO = ((ba) tVarE.q(zOptBoolean)).o(iOptInt3);
                    Object[] objArr = new Object[2];
                    objArr[0] = Integer.valueOf(iOptInt3);
                    objArr[1] = Boolean.valueOf(viewO != null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseMapJsApi", "viewId:%d view is %b", objArr);
                    if (viewO != null) {
                        m2 m2Var = new m2();
                        o2Var.f342279s = m2Var;
                        m2Var.f342182r = viewO;
                        m2Var.f342178n = iOptInt4;
                        m2Var.f342180p = iJ11;
                        m2Var.f342181q = iJ12;
                    }
                }
            }
        }
        String strOptString9 = jSONObject2.optString("buildingId");
        String strOptString10 = jSONObject2.optString("floorName");
        o2Var.f342274n = strOptString9;
        o2Var.f342275o = strOptString10;
        return o2Var;
    }

    public y2 E(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        if (lVar instanceof com.tencent.mm.plugin.appbrand.jsapi.t) {
            return f3.b(lVar.getAppId(), c3.b(lVar, jSONObject));
        }
        if (lVar.B(c41.k.class) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseMapJsApi", "name:%s IComponentConverter is null, return", k());
            return null;
        }
        com.tencent.mm.plugin.appbrand.jsapi.t tVarE = ((c41.k) lVar.B(c41.k.class)).E(lVar, jSONObject);
        if (tVarE != null) {
            return f3.b(tVarE.getAppId(), c3.b(tVarE, jSONObject));
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseMapJsApi", "name:%s is not componentView", k());
        return null;
    }
}

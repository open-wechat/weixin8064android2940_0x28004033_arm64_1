package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static int f75970a;

    /* renamed from: b, reason: collision with root package name */
    public static int f75971b;

    /* renamed from: c, reason: collision with root package name */
    public static long f75972c;

    /* renamed from: d, reason: collision with root package name */
    public static long f75973d;

    public static void a(com.tencent.mm.plugin.appbrand.jsapi.t tVar, View view, int i16, MotionEvent motionEvent, String str, boolean z16) throws JSONException {
        m5 oVar;
        int actionIndex = motionEvent.getActionIndex();
        int pointerId = motionEvent.getPointerId(actionIndex);
        float x16 = motionEvent.getX(actionIndex);
        float y16 = motionEvent.getY(actionIndex);
        if (f75970a == motionEvent.getAction() && f75971b == pointerId && f75972c == motionEvent.getEventTime() && f75973d == motionEvent.getDownTime()) {
            m2.j("MicroMsg.InsertViewTouchEventDispatch", "action:%d, eventId:%d, eventTime:%d, downTime:%d, don't send Duplicate event", Integer.valueOf(motionEvent.getAction()), Integer.valueOf(pointerId), Long.valueOf(motionEvent.getEventTime()), Long.valueOf(motionEvent.getDownTime()));
            return;
        }
        f75970a = motionEvent.getAction();
        f75971b = pointerId;
        f75972c = motionEvent.getEventTime();
        f75973d = motionEvent.getDownTime();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("data", str);
            jSONObject.put("viewId", i16);
        } catch (JSONException unused) {
        }
        m2.j("MicroMsg.InsertViewTouchEventDispatch", "action:%d, eventId:%d, eventTime:%d, downTime:%d", Integer.valueOf(motionEvent.getAction()), Integer.valueOf(pointerId), Long.valueOf(f75972c), Long.valueOf(f75973d));
        int action = motionEvent.getAction();
        if (action == 0) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(d4.COL_ID, pointerId);
                    jSONObject2.put("x", x16 / zc1.z.f());
                    jSONObject2.put("y", y16 / zc1.z.f());
                } catch (JSONException unused2) {
                }
                jSONObject.put("touch", jSONObject2);
            } catch (JSONException unused3) {
            }
            oVar = new w71.o();
        } else if (action != 1) {
            int i17 = 0;
            if (action == 2) {
                JSONArray jSONArray = new JSONArray();
                try {
                    jSONObject.put("touches", jSONArray);
                } catch (JSONException unused4) {
                }
                w71.r[] rVarArrB = b(motionEvent);
                if (rVarArrB.length > 0) {
                    while (i17 < rVarArrB.length) {
                        jSONArray.put(rVarArrB[i17].a());
                        i17++;
                    }
                }
                oVar = new w71.p();
            } else if (action != 3) {
                oVar = null;
            } else {
                JSONArray jSONArray2 = new JSONArray();
                try {
                    jSONObject.put("touches", jSONArray2);
                } catch (JSONException unused5) {
                }
                w71.r[] rVarArrB2 = b(motionEvent);
                if (rVarArrB2.length > 0) {
                    while (i17 < rVarArrB2.length) {
                        jSONArray2.put(rVarArrB2[i17].a());
                        i17++;
                    }
                }
                oVar = new w71.n();
            }
        } else {
            try {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put(d4.COL_ID, pointerId);
                    jSONObject3.put("x", x16 / zc1.z.f());
                    jSONObject3.put("y", y16 / zc1.z.f());
                } catch (JSONException unused6) {
                }
                jSONObject.put("touch", jSONObject3);
            } catch (JSONException unused7) {
            }
            oVar = new w71.q();
        }
        if (oVar != null && z16) {
            oVar.r(jSONObject.toString());
            tVar.w(oVar);
        } else if (oVar != null) {
            oVar.r(jSONObject.toString());
            tVar.j(oVar, null);
        }
    }

    public static w71.r[] b(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < motionEvent.getPointerCount(); i16++) {
            w71.r rVar = new w71.r();
            rVar.f389520a = motionEvent.getPointerId(i16);
            rVar.f389521b = motionEvent.getX(i16);
            rVar.f389522c = motionEvent.getY(i16);
            arrayList.add(rVar);
        }
        w71.r[] rVarArr = new w71.r[arrayList.size()];
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            rVarArr[i17] = (w71.r) arrayList.get(i17);
        }
        return rVarArr;
    }
}

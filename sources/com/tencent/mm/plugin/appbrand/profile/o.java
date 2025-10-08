package com.tencent.mm.plugin.appbrand.profile;

import com.luggage.trace.Event;
import com.luggage.trace.Frame;
import com.luggage.trace.MemoryUsages;
import com.luggage.trace.ProfileInfo;
import com.luggage.trace.ScreenShotInfo;
import com.luggage.trace.TracerJni;
import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJni;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class o implements d {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f82599d;

    /* renamed from: e, reason: collision with root package name */
    public t8 f82600e;

    /* renamed from: f, reason: collision with root package name */
    public AppBrandCommonBindingJni f82601f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f82602g;

    /* renamed from: h, reason: collision with root package name */
    public double f82603h;

    /* renamed from: i, reason: collision with root package name */
    public double f82604i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f82605m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f82606n;

    public o() {
        int i16 = jc1.l.f279089a;
        int i17 = jc1.l.f279089a;
        this.f82599d = i17 == 0 || i17 == 3;
    }

    public static final void c(JSONArray jSONArray, JSONArray jSONArray2, JSONArray jSONArray3, JSONArray jSONArray4, ProfileInfo profileInfo) throws JSONException {
        if (profileInfo != null) {
            Iterator<Frame> it = profileInfo.getFrameList().iterator();
            while (it.hasNext()) {
                Frame next = it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, next.getName());
                jSONObject.put("category", next.getCategory());
                jSONObject.put("startTime", next.getStartTime());
                jSONObject.put("endTime", next.getEndTime());
                jSONObject.put("thread", next.getThread());
                jSONArray.put(jSONObject);
            }
            Iterator<Event> it5 = profileInfo.getEventList().iterator();
            while (it5.hasNext()) {
                Event next2 = it5.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, next2.getName());
                jSONObject2.put("category", next2.getCategory());
                jSONObject2.put("startTime", next2.getStartTime());
                jSONObject2.put("thread", next2.getThread());
                jSONArray2.put(jSONObject2);
            }
            Iterator<ScreenShotInfo> it6 = profileInfo.getScreenShotInfoList().iterator();
            while (it6.hasNext()) {
                ScreenShotInfo next3 = it6.next();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("startTime", next3.getStartTime());
                jSONObject3.put("data", next3.getData());
                jSONArray3.put(jSONObject3);
            }
            Iterator<MemoryUsages> it7 = profileInfo.getMemoryUsagesList().iterator();
            while (it7.hasNext()) {
                MemoryUsages next4 = it7.next();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("startTime", next4.getStartTime());
                jSONObject4.put("allUsed", next4.getAllUsed());
                jSONObject4.put("jsHeapSizeUsed", next4.getJsHeapSizeUsed());
                jSONArray4.put(jSONObject4);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.profile.d
    public String Q0() throws JSONException {
        String appId;
        ProfileInfo profileInfoH;
        ProfileInfo profileInfoH2;
        m2.j("Luggage.LuggageProfileManager", "profileStop start", null);
        this.f82602g = false;
        this.f82604i = TracerJni.INSTANCE.nativeCurrentMicroseconds();
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        t8 t8Var = this.f82600e;
        String str = "";
        if (t8Var != null) {
            jc1.b bVarC = jc1.l.c(String.valueOf(t8Var != null ? Integer.valueOf(t8Var.hashCode()) : null));
            if (bVarC != null) {
                bVarC.e("");
                profileInfoH2 = bVarC.h();
            } else {
                profileInfoH2 = null;
            }
            c(jSONArray, jSONArray2, jSONArray3, jSONArray4, profileInfoH2);
            StringBuilder sb6 = new StringBuilder("profileStop profileInfo:");
            sb6.append(profileInfoH2 != null ? profileInfoH2.toJsonString() : null);
            m2.j("Luggage.LuggageProfileManager", sb6.toString(), null);
        }
        t8 t8Var2 = this.f82600e;
        if (t8Var2 != null && (appId = t8Var2.getAppId()) != null) {
            jc1.b bVarC2 = jc1.l.c(appId);
            if (bVarC2 != null) {
                bVarC2.e("");
                profileInfoH = bVarC2.h();
            } else {
                profileInfoH = null;
            }
            c(jSONArray, jSONArray2, jSONArray3, jSONArray4, profileInfoH);
        }
        try {
            fb.d dVar = ProfileInfo.Companion;
            String str2 = a3.f181961b;
            t8 t8Var3 = this.f82600e;
            String appId2 = t8Var3 != null ? t8Var3.getAppId() : null;
            if (appId2 != null) {
                str = appId2;
            }
            String str3 = ((IPCString) d0.f(str2, new IPCString(str), n.f82598a.getClass())).f64406d;
            m2.j("Luggage.LuggageProfileManager", "mainProcessProfileInfo value:" + str3, null);
            kotlin.jvm.internal.o.f(str3, "apply(...)");
            c(jSONArray, jSONArray2, jSONArray3, jSONArray4, dVar.a(str3));
        } catch (Exception e16) {
            m2.j("Luggage.LuggageProfileManager", "mainProcessProfileInfo obtain fail e:" + e16, null);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("frames", jSONArray);
        jSONObject.put("events", jSONArray2);
        jSONObject.put("startTime", this.f82603h);
        jSONObject.put("endTime", this.f82604i);
        jSONObject.put("screenshots", jSONArray3);
        jSONObject.put("memoryUsages", jSONArray4);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m2.j("Luggage.LuggageProfileManager", "profileStop result:".concat(string), null);
        return string;
    }

    public abstract void a(t8 t8Var);

    public abstract void b(String str);

    public void d() {
        StringBuilder sb6 = new StringBuilder("unInit componentId:");
        t8 t8Var = this.f82600e;
        sb6.append(t8Var != null ? Integer.valueOf(t8Var.hashCode()) : null);
        sb6.append(" appId:");
        t8 t8Var2 = this.f82600e;
        sb6.append(t8Var2 != null ? t8Var2.getAppId() : null);
        m2.j("Luggage.LuggageProfileManager", sb6.toString(), null);
        t8 t8Var3 = this.f82600e;
        jc1.b bVarJ = jc1.l.j(String.valueOf(t8Var3 != null ? Integer.valueOf(t8Var3.hashCode()) : null));
        if (bVarJ != null) {
            StringBuilder sb7 = new StringBuilder("this:");
            sb7.append(this);
            sb7.append(" unInit componentId:");
            t8 t8Var4 = this.f82600e;
            sb7.append(t8Var4 != null ? Integer.valueOf(t8Var4.hashCode()) : null);
            m2.j("Luggage.LuggageProfileManager", sb7.toString(), null);
            bVarJ.release();
        }
        t8 t8Var5 = this.f82600e;
        jc1.b bVarJ2 = jc1.l.j(String.valueOf(t8Var5 != null ? t8Var5.getAppId() : null));
        if (bVarJ2 != null) {
            StringBuilder sb8 = new StringBuilder("this:");
            sb8.append(this);
            sb8.append(" unInit appId:");
            t8 t8Var6 = this.f82600e;
            sb8.append(t8Var6 != null ? t8Var6.getAppId() : null);
            m2.j("Luggage.LuggageProfileManager", sb8.toString(), null);
            bVarJ2.release();
        }
        m2.j("Luggage.LuggageProfileManager", "unInit done", null);
    }

    @Override // com.tencent.mm.plugin.appbrand.profile.b
    public void m(String data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (this.f82599d) {
            if (!this.f82606n) {
                AppBrandCommonBindingJni appBrandCommonBindingJni = this.f82601f;
                if (appBrandCommonBindingJni != null) {
                    appBrandCommonBindingJni.startInspectorOnJS(0);
                }
                this.f82606n = true;
            }
            AppBrandCommonBindingJni appBrandCommonBindingJni2 = this.f82601f;
            if (appBrandCommonBindingJni2 != null) {
                appBrandCommonBindingJni2.sendInspectorMsg(0, data);
            }
            m2.j("Luggage.LuggageProfileManager", "sendInspectMessage msg:".concat(data), null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.profile.d
    public void y() {
        jc1.b bVarC;
        m2.j("Luggage.LuggageProfileManager", "profileStart", null);
        this.f82602g = true;
        this.f82603h = TracerJni.INSTANCE.nativeCurrentMicroseconds();
        t8 t8Var = this.f82600e;
        if (t8Var != null) {
            if (!this.f82605m) {
                this.f82605m = true;
                return;
            }
            jc1.b bVarC2 = jc1.l.c(String.valueOf(t8Var.hashCode()));
            if (bVarC2 != null) {
                bVarC2.i();
            }
            String appId = t8Var.getAppId();
            if (appId == null || (bVarC = jc1.l.c(appId)) == null) {
                return;
            }
            bVarC.i();
        }
    }
}

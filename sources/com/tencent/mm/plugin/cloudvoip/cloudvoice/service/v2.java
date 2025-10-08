package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class v2 {

    /* renamed from: a */
    public final a0 f90681a;

    /* renamed from: b */
    public final Map f90682b = new HashMap();

    /* renamed from: c */
    public boolean f90683c = false;

    /* renamed from: d */
    public final boolean f90684d = true;

    /* renamed from: e */
    public int f90685e = 640;

    /* renamed from: f */
    public int f90686f = 480;

    public v2(a0 a0Var) {
        this.f90681a = null;
        this.f90681a = a0Var;
    }

    public void a(d dVar) {
        if (dVar.y()) {
            o2 o2Var = o2.INSTANCE;
            o2Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", p41.f0.NAME, null);
            o2Var.m(new p1(o2Var));
            if (dVar instanceof u) {
                o2Var.f90573p0.f((u) dVar, dVar.getMemberId() + "_video");
            }
        } else {
            y2 y2Var = (y2) dVar;
            if (y2Var.v()) {
                o2.INSTANCE.f90573p0.f(y2Var, y2Var.getMemberId() + "_video");
            } else if (y2Var.A()) {
                o2.INSTANCE.f90573p0.f(y2Var, y2Var.getMemberId() + "_screen");
            }
        }
        synchronized (this.f90682b) {
            dVar.k();
            ((HashMap) this.f90682b).remove(Integer.valueOf(dVar.getViewId()));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVideoMgr", "del View, viewId:" + dVar.getViewId() + " memberId:" + dVar.getMemberId(), null);
    }

    public no1.c b(String str) {
        ArrayList arrayList;
        a0 a0Var = this.f90681a;
        if (a0Var == null || (arrayList = a0Var.f90418a) == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            no1.c cVar = (no1.c) it.next();
            if (cVar.f312987b.equals(str)) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10, types: [com.tencent.mm.plugin.cloudvoip.cloudvoice.service.v] */
    /* JADX WARN: Type inference failed for: r15v13, types: [com.tencent.mm.plugin.cloudvoip.cloudvoice.service.n0] */
    public d c(Context context, JSONObject jSONObject, boolean z16) {
        y2 vVar;
        o2 o2Var = o2.INSTANCE;
        if (o2Var.f90570n != n2.InRoom) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenVoice.OpenVoiceVideoMgr", "newView failed, not in room, data:" + jSONObject.toString(), null);
            return null;
        }
        int iOptInt = jSONObject.optInt("viewId", 0);
        String strOptString = jSONObject.optString("openId", "");
        synchronized (this.f90682b) {
            if (((d) ((HashMap) this.f90682b).get(Integer.valueOf(iOptInt))) != null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenVoice.OpenVoiceVideoMgr", "newView failed, already create, viewId: %d openId: %s", Integer.valueOf(iOptInt), strOptString);
                return null;
            }
            no1.c cVarB = b(strOptString);
            if (cVarB == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenVoice.OpenVoiceVideoMgr", "newView failed, not found member, data:" + jSONObject.toString(), null);
                return null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVideoMgr", "new View, mid:" + cVarB.f312986a + " data:" + jSONObject.toString(), null);
            String strOptString2 = jSONObject.optString("type", "camera");
            if (strOptString2.equals("camera")) {
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVideoMgr", "anlin: isSameLayer: mWidth: " + this.f90685e + ", mHeight: " + this.f90686f, null);
                    u uVar = new u(context, cVarB, jSONObject, this.f90685e, this.f90686f);
                    o2Var.f90573p0.a(uVar, cVarB.f312986a + "_video");
                    vVar = uVar;
                } else if (this.f90684d) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVideoMgr", "anlin: isUseNewPlayMode: mWidth: " + this.f90685e + ", mHeight: " + this.f90686f, null);
                    vVar = new n0(context, cVarB, this.f90685e, this.f90686f);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVideoMgr", "anlin: mWidth: " + this.f90685e + ", mHeight: " + this.f90686f, null);
                    vVar = new v(context, cVarB, this.f90685e, this.f90686f);
                }
            } else {
                if (!strOptString2.equals("video") && !strOptString2.equals("screen")) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenVoice.OpenVoiceVideoMgr", "newView failed, type unsupport, data:" + jSONObject.toString(), null);
                    return null;
                }
                y2 y2Var = new y2(context, cVarB, jSONObject);
                if (strOptString2.equals("video")) {
                    o2Var.f90573p0.a(y2Var, cVarB.f312986a + "_video");
                    vVar = y2Var;
                } else {
                    o2Var.f90573p0.a(y2Var, cVarB.f312986a + "_screen");
                    vVar = y2Var;
                }
            }
            if (vVar.y()) {
                o2Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "onCameraStart", null);
                o2Var.m(new o1(o2Var));
            }
            synchronized (this.f90682b) {
                ((HashMap) this.f90682b).put(Integer.valueOf(iOptInt), vVar);
            }
            return vVar;
        }
    }

    public void d() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceVideoMgr", "release", null);
        try {
            synchronized (this) {
                if (this.f90683c) {
                    this.f90683c = false;
                    synchronized (this.f90682b) {
                        ((HashMap) this.f90682b).clear();
                    }
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceVideoMgr", "release error:" + e16.toString(), null);
        }
    }

    public boolean e(int i16, int i17) {
        boolean z16;
        synchronized (this.f90682b) {
            Iterator it = ((HashMap) this.f90682b).entrySet().iterator();
            while (true) {
                z16 = false;
                while (it.hasNext()) {
                    d dVar = (d) ((Map.Entry) it.next()).getValue();
                    if (dVar != null && !dVar.v() && !dVar.A()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVideoMgr", "switchPreviewSize viewId: " + dVar.getViewId() + " openId: " + dVar.getOpenId() + " mid: [" + dVar.getMemberId(), null);
                        if (z16 || dVar.q(i16, i17)) {
                            z16 = true;
                        }
                    }
                }
            }
        }
        return z16;
    }
}

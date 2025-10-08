package com.tencent.mm.feature.finder.live;

import android.view.MotionEvent;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class y4 implements ga1.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u52.d f63163a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ga1.f f63164b;

    public y4(u52.d dVar, ga1.f fVar) {
        this.f63163a = dVar;
        this.f63164b = fVar;
    }

    @Override // ga1.g
    public void a(int i16, int i17) {
        u52.d dVar;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveForSkylineService", "updateSkylineNativeViewSize width:" + i16 + " height:" + i17, null);
        if (i16 <= 0 || i17 <= 0 || (dVar = this.f63163a) == null) {
            return;
        }
        u52.c0 c0Var = dVar.f370095d;
        c0Var.f370075d = i16;
        c0Var.f370076e = i17;
        xh0.w wVar = c0Var.f370080i;
        if (wVar != null) {
            wVar.r(i16, i17);
        }
    }

    @Override // ga1.g
    public void b(String params) {
        kotlin.jvm.internal.o.g(params, "params");
    }

    @Override // ga1.g
    public void c(String params) {
        y72.n nVarD;
        xh0.w wVar;
        kotlin.jvm.internal.o.g(params, "params");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveForSkylineService", this + " removeWithParams params:" + params, null);
        u52.c0 c0Var = this.f63163a.f370095d;
        c0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(c0Var.f370077f, c0Var + " dispose", null);
        c0Var.f370085n = false;
        xh0.w wVar2 = c0Var.f370080i;
        if (wVar2 != null) {
            xh0.w.s(wVar2, true, false, false, 6, null);
        }
        y72.r rVar = c0Var.f370086o;
        if (rVar == null || (nVarD = rVar.d()) == null || (wVar = nVarD.f432761h) == null) {
            return;
        }
        xh0.w.s(wVar, true, false, false, 6, null);
    }

    @Override // ga1.g
    public void d(String params) {
        kotlin.jvm.internal.o.g(params, "params");
        try {
            JSONObject jSONObject = new JSONObject(params);
            String strOptString = jSONObject.optString("type");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("position");
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveForSkylineService", "on update, action = " + strOptString + ", width = " + (jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("width") : 0) + ", height = " + (jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("height") : 0), null);
            u52.d dVar = this.f63163a;
            kotlin.jvm.internal.o.d(strOptString);
            ga1.f invoker = this.f63164b;
            dVar.getClass();
            kotlin.jvm.internal.o.g(invoker, "invoker");
            ah0.v.V(new u52.b(dVar, strOptString, invoker));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderLiveForSkylineService", e16, "parse update params failed", new Object[0]);
        }
    }

    @Override // ga1.g
    public void onTouchEvent(MotionEvent motionEvent) {
        kotlin.jvm.internal.o.g(motionEvent, "motionEvent");
        motionEvent.toString();
    }

    @Override // ga1.g
    public void pause() {
        u52.c0 c0Var = this.f63163a.f370095d;
        c0Var.f370085n = false;
        xh0.w wVar = c0Var.f370080i;
        boolean z16 = wVar != null && ((xh0.t) wVar).u();
        String str = c0Var.f370077f;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, c0Var + " on pause", null);
            xh0.w wVar2 = c0Var.f370080i;
            if (wVar2 != null) {
                xh0.w.y(wVar2, false, 1, null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str, c0Var + " on pause, but ain't playing", null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveForSkylineService", this + " pause", null);
    }

    @Override // ga1.g
    public void resume() {
        u52.c0 c0Var = this.f63163a.f370095d;
        boolean z16 = c0Var.f370085n;
        String str = c0Var.f370077f;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, c0Var + " on resume, but is already active", null);
        } else {
            c0Var.f370085n = true;
            com.tencent.mm.sdk.platformtools.m2.j(str, c0Var + " on resume", null);
            us4.i.c(c0Var.f370079h, null, new u52.b0(c0Var, null), 1, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveForSkylineService", this + " resume", null);
    }
}

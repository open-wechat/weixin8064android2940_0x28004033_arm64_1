package com.tencent.mm.plugin.appbrand.pip;

import com.tencent.mm.autogen.mmdata.rpt.WeAppFloatingVideoStruct;
import com.tencent.mm.plugin.appbrand.widget.AppBrandPipContainerView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class y implements l61.m {

    /* renamed from: a */
    public final /* synthetic */ o0 f82471a;

    public y(o0 o0Var) {
        this.f82471a = o0Var;
    }

    public void a(l61.o oVar) {
        String key = oVar.getKey();
        m2.j(this.f82471a.f82422a, "onError, key: " + key, null);
    }

    public void b(l61.o oVar) {
        AppBrandPipContainerView appBrandPipContainerView;
        String key = oVar.getKey();
        o0 o0Var = this.f82471a;
        m2.j(o0Var.f82422a, "onLoadEnd, key: " + key, null);
        String str = o0Var.f82434m;
        if (str == null || !str.equals(key) || (appBrandPipContainerView = o0Var.f82427f) == null) {
            return;
        }
        appBrandPipContainerView.post(new t(this));
        oVar.start();
    }

    public void c(l61.o oVar) {
        AppBrandPipContainerView appBrandPipContainerView;
        String key = oVar.getKey();
        o0 o0Var = this.f82471a;
        m2.j(o0Var.f82422a, "onLoading, key: " + key, null);
        String str = o0Var.f82434m;
        if (str == null || !str.equals(key) || (appBrandPipContainerView = o0Var.f82427f) == null) {
            return;
        }
        appBrandPipContainerView.post(new s(this));
    }

    public void d(l61.o oVar) {
        String key = oVar.getKey();
        m2.j(this.f82471a.f82422a, "onPause, key: " + key, null);
        if (this.f82471a.D) {
            m2.j(this.f82471a.f82422a, "onPause, runtime paused", null);
            return;
        }
        Integer numC = oVar.c();
        if (numC == null) {
            m2.s(this.f82471a.f82422a, "onPause, pageViewId is null", null);
            return;
        }
        o0 o0Var = this.f82471a;
        int iIntValue = numC.intValue();
        l61.n type = oVar.getType();
        d dVarH = o0Var.h(iIntValue);
        if (dVarH != null) {
            dVarH.c(type, key);
        }
        String str = this.f82471a.f82434m;
        if (str == null || !str.equals(key)) {
            this.f82471a.l(numC.intValue(), key, "onPause");
        }
    }

    public void e(l61.o oVar, boolean z16) {
        c cVarJ;
        AppBrandPipContainerView appBrandPipContainerView;
        String str;
        l61.c cVar;
        String key = oVar.getKey();
        m2.j(this.f82471a.f82422a, "onPlay, key: " + key, null);
        if (this.f82471a.D) {
            m2.j(this.f82471a.f82422a, "onPlay, runtime paused", null);
            return;
        }
        Integer numC = oVar.c();
        l61.c cVar2 = l61.c.NONE;
        int i16 = 1;
        if (numC != null) {
            cVarJ = this.f82471a.j(numC.intValue(), key);
            if (cVarJ != null) {
                l61.c cVar3 = cVarJ.f82334b;
                if ((cVar3 == null || cVar2 == cVar3) ? false : true) {
                    o0 o0Var = this.f82471a;
                    int iIntValue = numC.intValue();
                    l61.n type = oVar.getType();
                    d dVarH = o0Var.h(iIntValue);
                    if (dVarH != null) {
                        if (!o0Var.f82428g) {
                            o0Var.f82425d.setPipPageLifeCycleListener(new p(o0Var));
                            o0Var.f82425d.setOnPageSwitchListener(new r(o0Var));
                            com.tencent.mm.plugin.appbrand.x0.a(o0Var.f82424c.f70470m, new o(o0Var));
                            o0Var.f82425d.setDelegateWrapperFactory(new b0(o0Var));
                            o0Var.f82428g = true;
                        }
                        dVarH.a(type, key);
                    }
                }
            }
        } else {
            m2.s(this.f82471a.f82422a, "onPlay, pageViewId is null", null);
            cVarJ = null;
        }
        k kVar = this.f82471a.C;
        if (kVar != null && cVarJ != null && (cVar = cVarJ.f82334b) != null && cVar2 != cVar) {
            WeAppFloatingVideoStruct weAppFloatingVideoStructA = ((p0) kVar).a(cVarJ.f82341i);
            weAppFloatingVideoStructA.f59370g = 1L;
            int iOrdinal = cVar.ordinal();
            if (iOrdinal != 1) {
                i16 = 2;
                if (iOrdinal != 2) {
                    i16 = 3;
                    if (iOrdinal != 3) {
                        i16 = 0;
                    }
                }
            }
            weAppFloatingVideoStructA.f59371h = i16;
            weAppFloatingVideoStructA.k();
        }
        if (o0.b(this.f82471a) && (str = this.f82471a.f82434m) != null && str.equals(key)) {
            o0 o0Var2 = this.f82471a;
            if (o0Var2.f82427f != null) {
                m2.j(o0Var2.f82422a, "processTransferFromOnPlay for other video is playing", null);
                this.f82471a.f82427f.post(new x(this, z16));
                return;
            }
        }
        String str2 = this.f82471a.f82434m;
        if (str2 != null && str2.equals(key)) {
            m2.j(this.f82471a.f82422a, "onPlay, mark pip video play", null);
            ((rd5.t0) rd5.t0.f344539d).B(new u(this));
            o0 o0Var3 = this.f82471a;
            o0Var3.f82440s = false;
            o0Var3.f82447z.requestFocus();
            return;
        }
        if (numC != null) {
            this.f82471a.d(numC.intValue(), key, "onPlay");
        }
        o0 o0Var4 = this.f82471a;
        if ((o0Var4.f82442u && o0Var4.f82443v) || o0Var4.f82434m == null || (appBrandPipContainerView = o0Var4.f82427f) == null) {
            return;
        }
        appBrandPipContainerView.post(new x(this, z16));
    }

    public void f(l61.o oVar) {
        String key = oVar.getKey();
        m2.j(this.f82471a.f82422a, "onPlayEnd, key: " + key, null);
        String str = this.f82471a.f82434m;
        if (str != null && str.equals(key)) {
            o0 o0Var = this.f82471a;
            if (o0Var.f82427f != null) {
                o0Var.a("onPlayEnd");
                o0Var.f82440s = true;
            }
        }
        Integer numC = oVar.c();
        if (numC != null) {
            o0 o0Var2 = this.f82471a;
            int iIntValue = numC.intValue();
            l61.n type = oVar.getType();
            d dVarH = o0Var2.h(iIntValue);
            if (dVarH != null) {
                dVarH.c(type, key);
            }
            String str2 = this.f82471a.f82434m;
            if (str2 == null || !str2.equals(key)) {
                this.f82471a.l(numC.intValue(), key, "onPlayEnd");
            }
        } else {
            m2.s(this.f82471a.f82422a, "onPlayEnd, pageViewId is null", null);
        }
        if (this.f82471a.f82433l != null) {
            ((rd5.t0) rd5.t0.f344539d).B(new w(this));
        }
    }

    public void g(l61.o oVar) {
        String key = oVar.getKey();
        o0 o0Var = this.f82471a;
        m2.j(o0Var.f82422a, "onStop, key: " + key, null);
        String str = o0Var.f82434m;
        if (str != null && str.equals(key) && o0Var.f82427f != null) {
            o0Var.a("onStop");
            o0Var.f82440s = true;
        }
        Integer numC = oVar.c();
        if (numC == null) {
            m2.s(o0Var.f82422a, "onStop, pageViewId is null", null);
            return;
        }
        int iIntValue = numC.intValue();
        l61.n type = oVar.getType();
        d dVarH = o0Var.h(iIntValue);
        if (dVarH != null) {
            dVarH.c(type, key);
        }
        String str2 = o0Var.f82434m;
        if (str2 == null || !str2.equals(key)) {
            o0Var.l(numC.intValue(), key, "onStop");
        }
    }
}

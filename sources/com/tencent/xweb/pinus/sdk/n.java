package com.tencent.xweb.pinus.sdk;

import com.tencent.xweb.pinus.PSCoreWrapper;
import gg5.i0;
import gg5.j0;
import gg5.w3;

/* loaded from: classes6.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public final o f204452a;

    public n(l lVar) {
        this.f204452a = null;
        PSCoreWrapper pSCoreWrapper = PSCoreWrapper.getInstance();
        if (pSCoreWrapper == null) {
            return;
        }
        try {
            this.f204452a = new p(new i0(pSCoreWrapper.getBridgeClass("ProfileStore"), new Class[0]).a(new Object[0]));
        } catch (UnsupportedOperationException e16) {
            w3.d("ProfileStore", "ProfileStore constructor for pinus error", e16);
        }
    }

    public k a(String str) {
        j0 j0Var;
        o oVar = this.f204452a;
        if (oVar == null) {
            return null;
        }
        p pVar = (p) oVar;
        pVar.getClass();
        try {
            synchronized (pVar) {
                j0Var = pVar.f204454b;
                if (j0Var == null) {
                    j0Var = new j0(pVar.f204453a, "getOrCreateProfile", String.class);
                    pVar.f204454b = j0Var;
                }
            }
            Object objB = j0Var.b(str);
            if (objB == null) {
                return null;
            }
            return new k(objB);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}

package com.tencent.xweb.pinus.sdk;

import com.tencent.xweb.pinus.PSCoreWrapper;
import gg5.j0;
import gg5.w3;

/* loaded from: classes6.dex */
public class k {

    /* renamed from: a */
    public final Object f204440a;

    /* renamed from: b */
    public String f204441b;

    /* renamed from: c */
    public j0 f204442c;

    /* renamed from: d */
    public j0 f204443d;

    /* renamed from: e */
    public j0 f204444e;

    public k(Object obj) {
        PSCoreWrapper pSCoreWrapper = PSCoreWrapper.getInstance();
        if (pSCoreWrapper == null) {
            return;
        }
        if (pSCoreWrapper.getBridgeClass("Profile").isInstance(obj)) {
            this.f204440a = obj;
        } else {
            w3.c("Profile", "Object must be an instance of Profile");
        }
    }

    public final String a() {
        j0 j0Var;
        String str = this.f204441b;
        if (str == null || str.isEmpty()) {
            String str2 = "";
            try {
                synchronized (this) {
                    j0Var = this.f204442c;
                    if (j0Var == null) {
                        j0Var = new j0(this.f204440a, "getName", new Class[0]);
                        this.f204442c = j0Var;
                    }
                }
                str2 = (String) j0Var.b(new Object[0]);
            } catch (UnsupportedOperationException unused) {
            }
            this.f204441b = str2;
        }
        return this.f204441b;
    }
}

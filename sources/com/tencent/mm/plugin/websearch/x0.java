package com.tencent.mm.plugin.websearch;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Map;
import mh4.x1;

/* loaded from: classes9.dex */
public class x0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f171692d;

    /* renamed from: e */
    public final /* synthetic */ Object f171693e;

    /* renamed from: f */
    public final /* synthetic */ Object f171694f;

    /* renamed from: g */
    public final /* synthetic */ Runnable f171695g;

    /* renamed from: h */
    public final /* synthetic */ mh4.d1 f171696h;

    /* renamed from: i */
    public final /* synthetic */ z0 f171697i;

    public x0(z0 z0Var, int i16, Object obj, Object obj2, Runnable runnable, mh4.d1 d1Var) {
        this.f171697i = z0Var;
        this.f171692d = i16;
        this.f171693e = obj;
        this.f171694f = obj2;
        this.f171695g = runnable;
        this.f171696h = d1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f171692d;
        Integer numValueOf = Integer.valueOf(i16);
        Object obj = this.f171693e;
        Object obj2 = this.f171694f;
        m2.j("MicroMsg.WebSearch.PGetController", "step_getJsApi type:%s, reqTag:%s, jsParams:%s", numValueOf, obj, obj2);
        z0 z0Var = this.f171697i;
        x1 x1Var = (x1) ((Map) ((ArrayList) z0Var.f171710b).get(i16)).get(obj);
        if (x1Var == null) {
            x1Var = new x1();
            ((Map) ((ArrayList) z0Var.f171710b).get(i16)).put(obj, x1Var);
        }
        x1Var.f305318b = true;
        if (x1Var.f305320d != null) {
            x1Var.f305322f = obj2;
        } else {
            x1Var.f305320d = obj2;
        }
        if (!x1Var.f305317a) {
            this.f171695g.run();
            z0Var.c(i16, obj);
        } else if (x1Var.f305319c) {
            m2.j("MicroMsg.WebSearch.PGetController", "step_getJsApi preget hit type:%s, reqTag:%s, jsParams:%s", Integer.valueOf(i16), obj, obj2);
            mh4.d1 d1Var = this.f171696h;
            if (d1Var != null) {
                d1Var.a(x1Var);
            }
            ((Map) ((ArrayList) z0Var.f171710b).get(i16)).remove(obj);
        }
    }
}

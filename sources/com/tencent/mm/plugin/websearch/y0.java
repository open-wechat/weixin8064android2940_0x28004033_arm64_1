package com.tencent.mm.plugin.websearch;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Map;
import mh4.x1;

/* loaded from: classes9.dex */
public class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f171699d;

    /* renamed from: e */
    public final /* synthetic */ Object f171700e;

    /* renamed from: f */
    public final /* synthetic */ Object f171701f;

    /* renamed from: g */
    public final /* synthetic */ mh4.d1 f171702g;

    /* renamed from: h */
    public final /* synthetic */ z0 f171703h;

    public y0(z0 z0Var, int i16, Object obj, Object obj2, mh4.d1 d1Var) {
        this.f171703h = z0Var;
        this.f171699d = i16;
        this.f171700e = obj;
        this.f171701f = obj2;
        this.f171702g = d1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f171699d;
        Integer numValueOf = Integer.valueOf(i16);
        Object obj = this.f171700e;
        Object obj2 = this.f171701f;
        m2.j("MicroMsg.WebSearch.PGetController", "step_cgiEnd type:%s reqTag:%s cgiResult:%s", numValueOf, obj, obj2);
        z0 z0Var = this.f171703h;
        x1 x1Var = (x1) ((Map) ((ArrayList) z0Var.f171710b).get(i16)).get(obj);
        if (x1Var == null) {
            m2.e("MicroMsg.WebSearch.PGetController", "step_cgiEnd weird null", null);
            return;
        }
        x1Var.f305321e = obj2;
        x1Var.f305319c = true;
        if (x1Var.f305318b) {
            mh4.d1 d1Var = this.f171702g;
            if (d1Var != null) {
                d1Var.a(x1Var);
            }
            ((Map) ((ArrayList) z0Var.f171710b).get(i16)).remove(obj);
        }
    }
}

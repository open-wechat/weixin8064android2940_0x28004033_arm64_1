package com.tencent.mm.plugin.websearch;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Map;
import mh4.x1;

/* loaded from: classes9.dex */
public class w0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f171681d;

    /* renamed from: e */
    public final /* synthetic */ Object f171682e;

    /* renamed from: f */
    public final /* synthetic */ z0 f171683f;

    public w0(z0 z0Var, int i16, Object obj) {
        this.f171683f = z0Var;
        this.f171681d = i16;
        this.f171682e = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f171681d;
        Integer numValueOf = Integer.valueOf(i16);
        Object obj = this.f171682e;
        m2.j("MicroMsg.WebSearch.PGetController", "step_doCgiReq type:%s, reqTag:%s", numValueOf, obj);
        z0 z0Var = this.f171683f;
        x1 x1Var = (x1) ((Map) ((ArrayList) z0Var.f171710b).get(i16)).get(obj);
        if (x1Var == null) {
            x1Var = new x1();
            ((Map) ((ArrayList) z0Var.f171710b).get(i16)).put(obj, x1Var);
        }
        x1Var.f305317a = true;
    }
}

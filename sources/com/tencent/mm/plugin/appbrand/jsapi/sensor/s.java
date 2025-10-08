package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import com.tencent.mm.plugin.appbrand.utils.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e4 f78138d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f78139e;

    public s(t tVar, e4 e4Var) {
        this.f78139e = tVar;
        this.f78138d = e4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b0 b0VarA = b0.a(this.f78139e.f78140a, false);
        if (b0VarA != null) {
            e4 e4Var = this.f78138d;
            b0VarA.f78083e = e4Var;
            if (b0VarA.f78079a) {
                e4 e4Var2 = b0VarA.f78084f;
                e4 e4Var3 = e4.LANDSCAPE;
                e4 e4Var4 = e4.REVERSE_LANDSCAPE;
                if (e4Var2 == e4Var3 || e4Var2 == e4Var4) {
                    if (e4Var == e4Var4 || e4Var == e4Var3) {
                        b0VarA.d(e4Var);
                        m2.j("MicroMsg.OrientationConfigListenerHelper", "onFourOrientationsChange mAppid:" + b0VarA.f78080b + "; mOrientation:" + e4Var.name(), null);
                    }
                }
            }
        }
    }
}

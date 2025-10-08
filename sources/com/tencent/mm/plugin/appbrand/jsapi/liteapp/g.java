package com.tencent.mm.plugin.appbrand.jsapi.liteapp;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import i40.d0;
import i40.g0;

/* loaded from: classes8.dex */
public class g implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object[] f76717d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t8 f76718e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f76719f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d0 f76720g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f76721h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o f76722i;

    public g(o oVar, Object[] objArr, t8 t8Var, int i16, d0 d0Var, Context context) {
        this.f76722i = oVar;
        this.f76717d = objArr;
        this.f76718e = t8Var;
        this.f76719f = i16;
        this.f76720g = d0Var;
        this.f76721h = context;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCLong iPCLong = (IPCLong) obj;
        Object[] objArr = this.f76717d;
        Object obj2 = objArr[0];
        if (obj2 != null) {
            ((r3) obj2).cancel();
        }
        objArr[1] = Boolean.TRUE;
        t8 t8Var = this.f76718e;
        if (iPCLong != null) {
            long j16 = iPCLong.f64405d;
            if (j16 >= 0) {
                d0 d0Var = this.f76720g;
                if (j16 > 0) {
                    d0Var.f266633n = j16;
                }
                ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).de(t8Var.getF139119d(), d0Var, new f(this));
                return;
            }
        }
        m2.s("MicroMsg.JsApiOpenLiteApp", "Open LiteApp fail", null);
        t8Var.a(this.f76719f, this.f76722i.o("fail"));
    }
}

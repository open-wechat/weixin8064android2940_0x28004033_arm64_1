package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.ui.sc;
import com.tencent.mm.plugin.appbrand.ui.tc;

/* loaded from: classes8.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k6 f76167d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f76168e;

    /* renamed from: f */
    public final /* synthetic */ int f76169f;

    /* renamed from: g */
    public final /* synthetic */ e f76170g;

    public d(k6 k6Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, e eVar) {
        this.f76167d = k6Var;
        this.f76168e = c0Var;
        this.f76169f = i16;
        this.f76170g = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k6 k6Var = this.f76167d;
        tc tcVar = k6Var.f70480s;
        e eVar = this.f76170g;
        int i16 = this.f76169f;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f76168e;
        if (tcVar == null) {
            c0Var.a(i16, eVar.o("fail: timeout"));
        } else if (!(tcVar instanceof sc)) {
            c0Var.a(i16, eVar.o("fail: screenshot invalid"));
        } else {
            k6Var.m0();
            c0Var.a(i16, eVar.o("ok"));
        }
    }
}

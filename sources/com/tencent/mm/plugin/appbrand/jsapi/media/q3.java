package com.tencent.mm.plugin.appbrand.jsapi.media;

import java.util.ArrayList;

/* loaded from: classes10.dex */
public class q3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f77151d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f77152e;

    /* renamed from: f */
    public final /* synthetic */ ArrayList f77153f;

    /* renamed from: g */
    public final /* synthetic */ ArrayList f77154g;

    /* renamed from: h */
    public final /* synthetic */ ArrayList f77155h;

    /* renamed from: i */
    public final /* synthetic */ r3 f77156i;

    public q3(r3 r3Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5) {
        this.f77156i = r3Var;
        this.f77151d = arrayList;
        this.f77152e = arrayList2;
        this.f77153f = arrayList3;
        this.f77154g = arrayList4;
        this.f77155h = arrayList5;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "handle image from album is ok", null);
        r3 r3Var = this.f77156i;
        r3Var.f77187h.f77258d.f76817d = -1;
        r3Var.f77187h.f77258d.f76818e = "image";
        boolean z16 = r3Var.f77187h.f77259e.f76813p;
        ArrayList arrayList = this.f77152e;
        ArrayList arrayList2 = this.f77151d;
        if (z16) {
            r3Var.f77187h.f77258d.f76819f = w3.c0(arrayList2, arrayList, this.f77153f, this.f77154g, this.f77155h);
        } else {
            r3Var.f77187h.f77258d.f76819f = w3.d0(arrayList2, arrayList, r3Var.f77187h.f77259e.f76809i);
        }
        w3 w3Var = r3Var.f77187h;
        w3Var.finishProcess(w3Var.f77258d);
    }
}

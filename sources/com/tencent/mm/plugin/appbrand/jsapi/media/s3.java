package com.tencent.mm.plugin.appbrand.jsapi.media;

import java.util.ArrayList;

/* loaded from: classes10.dex */
public class s3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f77203d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f77204e;

    /* renamed from: f */
    public final /* synthetic */ t3 f77205f;

    public s3(t3 t3Var, ArrayList arrayList, ArrayList arrayList2) {
        this.f77205f = t3Var;
        this.f77203d = arrayList;
        this.f77204e = arrayList2;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "handle image from album is ok", null);
        t3 t3Var = this.f77205f;
        t3Var.f77214g.f77258d.f76817d = -1;
        if (t3Var.f77214g.f77259e.f76809i) {
            t3Var.f77214g.f77258d.f76818e = "mix";
        } else {
            t3Var.f77214g.f77258d.f76818e = "image";
        }
        t3Var.f77214g.f77258d.f76819f = w3.d0(this.f77203d, this.f77204e, t3Var.f77214g.f77259e.f76809i);
        w3 w3Var = t3Var.f77214g;
        w3Var.finishProcess(w3Var.f77258d);
    }
}

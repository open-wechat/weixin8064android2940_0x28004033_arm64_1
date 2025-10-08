package com.tencent.mm.plugin.lite;

import rg0.j1;

/* loaded from: classes10.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f134974d;

    public h0(w wVar) {
        this.f134974d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        rg0.y yVarN = j1.n();
        w wVar = this.f134974d;
        yVarN.a(wVar.f135868l);
        if (j1.n().f345592b.f66669d != null) {
            j1.n().f345592b.f66669d.addMMNetCommonCallback(wVar.f135869m);
        }
    }
}

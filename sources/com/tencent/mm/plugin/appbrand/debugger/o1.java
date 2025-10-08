package com.tencent.mm.plugin.appbrand.debugger;

import com.eclipsesource.mmv8.V8Inspector;

/* loaded from: classes8.dex */
public class o1 implements V8Inspector.JsInspectorChannelServer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f73396a;

    public o1(n1 n1Var) {
        this.f73396a = n1Var;
    }

    @Override // com.eclipsesource.mmv8.V8Inspector.JsInspectorChannelServer
    public int notify(long j16, long j17, String str) {
        return 0;
    }

    @Override // com.eclipsesource.mmv8.V8Inspector.JsInspectorChannelServer
    public int sendData(long j16, String str) {
        this.f73396a.c(j16, str);
        return 0;
    }
}

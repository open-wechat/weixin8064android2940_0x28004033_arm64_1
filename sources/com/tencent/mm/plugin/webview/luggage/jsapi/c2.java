package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.os.Bundle;

/* loaded from: classes15.dex */
public class c2 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q5 f172247d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f172248e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f172249f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f172250g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f172251h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f172252i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f172253m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f172254n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f172255o;

    public c2(d2 d2Var, q5 q5Var, String str, Context context, Bundle bundle, String str2, String str3, String str4, String str5, String str6) {
        this.f172247d = q5Var;
        this.f172248e = str;
        this.f172249f = context;
        this.f172250g = bundle;
        this.f172251h = str2;
        this.f172252i = str3;
        this.f172253m = str4;
        this.f172254n = str5;
        this.f172255o = str6;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.ipcinvoker.w0.b(new b2(this, i16, i17, str, oVar));
        return 0;
    }
}

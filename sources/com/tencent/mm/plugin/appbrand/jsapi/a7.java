package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;

/* loaded from: classes15.dex */
public class a7 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f74276a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f74277b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f74278c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f74279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f74280e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f74281f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f74282g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f74283h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f74284i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ f7 f74285j;

    public a7(f7 f7Var, com.tencent.mm.plugin.appbrand.t8 t8Var, int i16, String str, Bundle bundle, String str2, String str3, String str4, String str5, String str6) {
        this.f74285j = f7Var;
        this.f74276a = t8Var;
        this.f74277b = i16;
        this.f74278c = str;
        this.f74279d = bundle;
        this.f74280e = str2;
        this.f74281f = str3;
        this.f74282g = str4;
        this.f74283h = str5;
        this.f74284i = str6;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplication", "on RunCgi callback errType:%d errCode:%d msg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        iv4.a.a(new z6(this, i16, i17, oVar));
    }
}

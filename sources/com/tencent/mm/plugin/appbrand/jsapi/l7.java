package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;

/* loaded from: classes15.dex */
public class l7 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f76576a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f76577b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f76578c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f76579d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f76580e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f76581f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f76582g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f76583h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f76584i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Bundle f76585j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f76586k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ u7 f76587l;

    public l7(u7 u7Var, com.tencent.mm.plugin.appbrand.t8 t8Var, int i16, String str, String str2, String str3, String str4, String str5, String str6, String str7, Bundle bundle, String str8) {
        this.f76587l = u7Var;
        this.f76576a = t8Var;
        this.f76577b = i16;
        this.f76578c = str;
        this.f76579d = str2;
        this.f76580e = str3;
        this.f76581f = str4;
        this.f76582g = str5;
        this.f76583h = str6;
        this.f76584i = str7;
        this.f76585j = bundle;
        this.f76586k = str8;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplicationDirectly", "on RunCgi callback errType:%d errCode:%d msg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        iv4.a.a(new k7(this, i16, i17, oVar));
    }
}

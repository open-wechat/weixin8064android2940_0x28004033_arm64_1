package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class a1 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t8 f74469a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f74470b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f74471c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f74472d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f74473e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f74474f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f74475g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f74476h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f74477i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ f1 f74478j;

    public a1(f1 f1Var, t8 t8Var, int i16, String str, Bundle bundle, String str2, String str3, String str4, String str5, String str6) {
        this.f74478j = f1Var;
        this.f74469a = t8Var;
        this.f74470b = i16;
        this.f74471c = str;
        this.f74472d = bundle;
        this.f74473e = str2;
        this.f74474f = str3;
        this.f74475g = str4;
        this.f74476h = str5;
        this.f74477i = str6;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        m2.j("MicroMsg.JsApiLaunchApplicationForNative", "on RunCgi callback errType:%d errCode:%d msg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        iv4.a.a(new z0(this, i16, i17, oVar));
    }
}

package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.os.Bundle;

/* loaded from: classes15.dex */
public class v1 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d */
    public final /* synthetic */ boolean f175342d;

    /* renamed from: e */
    public final /* synthetic */ gj4.y2 f175343e;

    /* renamed from: f */
    public final /* synthetic */ String f175344f;

    /* renamed from: g */
    public final /* synthetic */ String f175345g;

    /* renamed from: h */
    public final /* synthetic */ String f175346h;

    /* renamed from: i */
    public final /* synthetic */ Bundle f175347i;

    /* renamed from: m */
    public final /* synthetic */ String f175348m;

    /* renamed from: n */
    public final /* synthetic */ String f175349n;

    /* renamed from: o */
    public final /* synthetic */ String f175350o;

    /* renamed from: p */
    public final /* synthetic */ String f175351p;

    /* renamed from: q */
    public final /* synthetic */ y0 f175352q;

    public v1(y0 y0Var, boolean z16, gj4.y2 y2Var, String str, String str2, String str3, Bundle bundle, String str4, String str5, String str6, String str7) {
        this.f175352q = y0Var;
        this.f175342d = z16;
        this.f175343e = y2Var;
        this.f175344f = str;
        this.f175345g = str2;
        this.f175346h = str3;
        this.f175347i = bundle;
        this.f175348m = str4;
        this.f175349n = str5;
        this.f175350o = str6;
        this.f175351p = str7;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "launchApplication check result errType:%d errCode:%d msg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        iv4.a.a(new u1(this, i16, i17, oVar));
        return 0;
    }
}

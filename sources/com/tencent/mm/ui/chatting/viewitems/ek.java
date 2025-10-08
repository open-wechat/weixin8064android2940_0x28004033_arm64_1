package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes7.dex */
public class ek implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f190941a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f190942b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f190943c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f190944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f190945e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandStatObject f190946f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f190947g;

    public ek(ChattingItemDyeingTemplate chattingItemDyeingTemplate, String str, String str2, int i16, int i17, String str3, AppBrandStatObject appBrandStatObject) {
        this.f190947g = chattingItemDyeingTemplate;
        this.f190941a = str;
        this.f190942b = str2;
        this.f190943c = i16;
        this.f190944d = i17;
        this.f190945e = str3;
        this.f190946f = appBrandStatObject;
    }

    @Override // e65.f
    public void a(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemDyeingTemplate", "update bizInfo fail, skip launch wxa", null);
            return;
        }
        vj.o oVarB = bu0.z.b(this.f190941a);
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(oVarB == null);
        objArr[1] = oVarB == null ? "null" : oVarB.field_appId;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "try to launchWxa, bizInfo == null?: %b, appId: %s", objArr);
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ba(this.f190947g.f190419s.g(), this.f190942b, null, this.f190943c, this.f190944d, this.f190945e, this.f190946f, oVarB != null ? oVarB.field_appId : null);
        c.a(1);
    }
}

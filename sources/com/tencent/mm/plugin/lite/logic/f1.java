package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes12.dex */
public class f1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f135324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.h f135325e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f135326f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z0 f135327g;

    public f1(z0 z0Var, String str, com.tencent.mm.plugin.lite.api.h hVar, String str2) {
        this.f135327g = z0Var;
        this.f135324d = str;
        this.f135325e = hVar;
        this.f135326f = str2;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        boolean z16 = ((IPCBoolean) obj).f64400d;
        String str = this.f135326f;
        com.tencent.mm.plugin.lite.api.h hVar = this.f135325e;
        if (!z16) {
            if (hVar != null) {
                hVar.fail(str, 5);
                return;
            }
            return;
        }
        WxaLiteAppInfo wxaLiteAppInfoX = this.f135327g.x(this.f135324d, null);
        if (hVar != null) {
            if (wxaLiteAppInfoX != null) {
                hVar.success(wxaLiteAppInfoX, 0);
            } else {
                hVar.fail(str, 2);
            }
        }
    }
}

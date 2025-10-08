package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes12.dex */
public class d1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f135307d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.h f135308e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0 f135309f;

    public d1(z0 z0Var, String str, com.tencent.mm.plugin.lite.api.h hVar) {
        this.f135309f = z0Var;
        this.f135307d = str;
        this.f135308e = hVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        boolean z16 = ((IPCBoolean) obj).f64400d;
        com.tencent.mm.plugin.lite.api.h hVar = this.f135308e;
        String str = this.f135307d;
        if (!z16) {
            if (hVar != null) {
                hVar.fail(str, -1);
                return;
            }
            return;
        }
        WxaLiteAppInfo wxaLiteAppInfoX = this.f135309f.x(str, null);
        if (hVar != null) {
            if (wxaLiteAppInfoX != null) {
                hVar.success(wxaLiteAppInfoX, 0);
            } else {
                hVar.fail(str, 2);
            }
        }
    }
}

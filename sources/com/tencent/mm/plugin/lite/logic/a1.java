package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes12.dex */
public class a1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f135277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.h f135278e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0 f135279f;

    public a1(z0 z0Var, String str, com.tencent.mm.plugin.lite.api.h hVar) {
        this.f135279f = z0Var;
        this.f135277d = str;
        this.f135278e = hVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        boolean z16 = ((IPCBoolean) obj).f64400d;
        com.tencent.mm.plugin.lite.api.h hVar = this.f135278e;
        String str = this.f135277d;
        if (!z16) {
            if (hVar != null) {
                hVar.fail(str, 2);
                return;
            }
            return;
        }
        WxaLiteAppInfo wxaLiteAppInfoX = this.f135279f.x(str, null);
        if (hVar != null) {
            if (wxaLiteAppInfoX != null) {
                hVar.success(wxaLiteAppInfoX, 0);
            } else {
                hVar.fail(str, 2);
            }
        }
    }
}

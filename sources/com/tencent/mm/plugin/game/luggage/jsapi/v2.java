package com.tencent.mm.plugin.game.luggage.jsapi;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.ipcinvoker.type.IPCLong;

/* loaded from: classes12.dex */
public class v2 implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f131347a;

    /* renamed from: b */
    public final /* synthetic */ String f131348b;

    /* renamed from: c */
    public final /* synthetic */ x2 f131349c;

    public v2(x2 x2Var, com.tencent.mm.ipcinvoker.r rVar, String str) {
        this.f131349c = x2Var;
        this.f131347a = rVar;
        this.f131348b = str;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String str, int i16) {
        this.f131347a.a(new IPCLong(-1L));
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
        com.tencent.mm.ipcinvoker.r rVar = this.f131347a;
        if (wxaLiteAppInfo == null) {
            rVar.a(new IPCLong(-1L));
        } else {
            rVar.a(new IPCLong(this.f131349c.a(this.f131348b)));
        }
    }
}

package com.tencent.mm.plugin.game.luggage.jsapi;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.ipcinvoker.type.IPCLong;

/* loaded from: classes12.dex */
public class p2 implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f131315a;

    /* renamed from: b */
    public final /* synthetic */ String f131316b;

    /* renamed from: c */
    public final /* synthetic */ s2 f131317c;

    public p2(s2 s2Var, com.tencent.mm.ipcinvoker.r rVar, String str) {
        this.f131317c = s2Var;
        this.f131315a = rVar;
        this.f131316b = str;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String str, int i16) {
        this.f131315a.a(new IPCLong(-1L));
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
        com.tencent.mm.ipcinvoker.r rVar = this.f131315a;
        if (wxaLiteAppInfo == null) {
            rVar.a(new IPCLong(-1L));
        } else {
            rVar.a(new IPCLong(this.f131317c.a(this.f131316b)));
        }
    }
}

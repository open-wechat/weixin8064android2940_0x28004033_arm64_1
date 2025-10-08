package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes12.dex */
public class d2 implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f135310a;

    public d2(g2 g2Var, com.tencent.mm.ipcinvoker.r rVar) {
        this.f135310a = rVar;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String str, int i16) {
        this.f135310a.a(new IPCBoolean(false));
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
        this.f135310a.a(new IPCBoolean(true));
    }
}

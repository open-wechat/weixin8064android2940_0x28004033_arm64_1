package com.tencent.mm.plugin.appbrand.jsapi.liteapp;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.ipcinvoker.type.IPCLong;

/* loaded from: classes12.dex */
public class j implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f76724a;

    /* renamed from: b */
    public final /* synthetic */ String f76725b;

    /* renamed from: c */
    public final /* synthetic */ m f76726c;

    public j(m mVar, com.tencent.mm.ipcinvoker.r rVar, String str) {
        this.f76726c = mVar;
        this.f76724a = rVar;
        this.f76725b = str;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String str, int i16) {
        this.f76724a.a(new IPCLong(-1L));
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
        com.tencent.mm.ipcinvoker.r rVar = this.f76724a;
        if (wxaLiteAppInfo == null) {
            rVar.a(new IPCLong(-1L));
        } else {
            l lVar = m.f76730d;
            rVar.a(new IPCLong(this.f76726c.a(this.f76725b)));
        }
    }
}

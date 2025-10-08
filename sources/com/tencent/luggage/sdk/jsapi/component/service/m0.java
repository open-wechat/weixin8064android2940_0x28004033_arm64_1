package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.wemedia.WeMediaCallback;

/* loaded from: classes8.dex */
public class m0 implements WeMediaCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f28984a;

    public m0(z zVar) {
        this.f28984a = zVar;
    }

    @Override // com.tencent.mm.wemedia.WeMediaCallback
    public String getAbTest(String str) {
        return qy1.d.g().j(str, "", true, true);
    }

    @Override // com.tencent.mm.wemedia.WeMediaCallback
    public String getAbsolutePath(String str) {
        String strO;
        if (!str.startsWith("wxfile://")) {
            return str;
        }
        z zVar = this.f28984a;
        return (((x) zVar.F()).getFileSystem() == null || ((x) zVar.F()).getFileSystem().getAbsoluteFile(str) == null || (strO = ((x) zVar.F()).getFileSystem().getAbsoluteFile(str).o()) == null) ? "" : strO;
    }

    @Override // com.tencent.mm.wemedia.WeMediaCallback
    public boolean getExternalConfig(String str, boolean z16) {
        return qy1.d.g().l(str, z16, true, true);
    }

    @Override // com.tencent.mm.wemedia.WeMediaCallback
    public void reportEvent(String str, String str2, String str3) {
    }
}

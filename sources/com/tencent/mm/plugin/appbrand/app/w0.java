package com.tencent.mm.plugin.appbrand.app;

import android.os.Bundle;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes8.dex */
public class w0 implements CronetLogic.IGetHostIps {

    /* renamed from: a, reason: collision with root package name */
    public static w0 f70967a;

    @Override // com.tencent.mars.cdn.CronetLogic.IGetHostIps
    public String[] getNewDnsIps(String str) {
        Bundle bundle = (Bundle) com.tencent.mm.ipcinvoker.d0.f(com.tencent.mm.sdk.platformtools.z9.f182649a, new IPCString(str), x0.class);
        if (bundle == null) {
            return null;
        }
        return bundle.getStringArray("NEW_DNS_IP");
    }
}

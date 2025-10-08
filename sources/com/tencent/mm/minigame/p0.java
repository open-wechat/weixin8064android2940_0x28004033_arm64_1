package com.tencent.mm.minigame;

import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.shadow.core.common.IWVAStorageDelegate;
import com.tencent.shadow.dynamic.host.ErrorInfo;
import com.tencent.wva.hostsdk.WVAException;

/* loaded from: classes8.dex */
public final class p0 implements IWVAStorageDelegate {

    /* renamed from: a, reason: collision with root package name */
    public static final p0 f65062a = new p0();

    /* renamed from: b, reason: collision with root package name */
    public static String f65063b;

    public final String a(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        return q7.b("wvaFileSystem") + '/' + appId + '/';
    }

    @Override // com.tencent.shadow.core.common.IWVAStorageDelegate
    public String getDataDirPath() {
        if (f65063b == null) {
            ErrorInfo errorInfo = nf5.f.f310974a;
            throw new WVAException(nf5.f.f310974a, "WVAStorageDelegate appid is null");
        }
        StringBuilder sb6 = new StringBuilder();
        String str = f65063b;
        kotlin.jvm.internal.o.d(str);
        sb6.append(a(str));
        sb6.append("dataFiles/");
        String string = sb6.toString();
        w6.v(string);
        return string;
    }

    @Override // com.tencent.shadow.core.common.IWVAStorageDelegate
    public String getExternalDirPath() {
        if (f65063b == null) {
            ErrorInfo errorInfo = nf5.f.f310974a;
            throw new WVAException(nf5.f.f310974a, "WVAStorageDelegate appid is null");
        }
        StringBuilder sb6 = new StringBuilder();
        String str = f65063b;
        kotlin.jvm.internal.o.d(str);
        sb6.append(a(str));
        sb6.append("externalFiles/");
        String string = sb6.toString();
        w6.v(string);
        return string;
    }
}

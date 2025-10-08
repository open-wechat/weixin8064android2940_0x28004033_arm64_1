package com.tencent.mapsdk.internal;

import com.tencent.map.tools.net.NetMethod;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.components.protocol.service.net.annotation.NetRequest;
import com.tencent.mapsdk.internal.cn;

/* loaded from: classes11.dex */
public interface cz extends cn.a {
    @NetRequest(method = NetMethod.POST, path = "sdk/log")
    NetResponse reportBehavior(byte[] bArr);
}

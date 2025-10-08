package com.tencent.mapsdk.internal;

import com.tencent.map.tools.net.NetMethod;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.components.protocol.service.net.annotation.NetRequest;
import com.tencent.mapsdk.internal.cn;
import gl.d4;

/* loaded from: classes11.dex */
public interface db extends cn.a {
    @NetRequest(method = NetMethod.GET, path = "map/poi/detail", queryKeys = {d4.COL_ID, "key"})
    NetResponse poiDetail(String str, String str2);
}

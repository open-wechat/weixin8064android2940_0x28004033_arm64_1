package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import com.tencent.map.tools.net.NetManager;
import com.tencent.map.tools.net.NetResponse;

/* loaded from: classes11.dex */
public final class ma extends lu {
    @Override // com.tencent.mapsdk.internal.lu
    public final byte[] f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        NetResponse netResponseDoGet = NetManager.getInstance().builder().url(str).doGet();
        return (netResponseDoGet == null || !netResponseDoGet.available()) ? super.f(str) : netResponseDoGet.data;
    }
}

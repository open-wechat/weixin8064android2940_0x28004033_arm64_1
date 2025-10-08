package com.tencent.ilink;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlUtil;

/* loaded from: classes14.dex */
public final /* synthetic */ class AppDeviceSession$$a implements ZidlUtil.InterfaceBuilder {
    @Override // com.tencent.wechat.zidl2.ZidlUtil.InterfaceBuilder
    public final ZidlBaseCaller call(String str, String str2, long j16) {
        return NetworkManager.buildZidlObjForHolder(str, str2, j16);
    }
}

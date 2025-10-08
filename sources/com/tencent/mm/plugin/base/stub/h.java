package com.tencent.mm.plugin.base.stub;

import com.tencent.mm.opensdk.constants.Build;
import java.util.HashMap;
import java.util.Map;
import tq4.of;

/* loaded from: classes4.dex */
public class h extends g {

    /* renamed from: b, reason: collision with root package name */
    public static final Map f88332b;

    static {
        HashMap map = new HashMap();
        f88332b = map;
        map.put("_build_info_sdk_int_", Integer.valueOf(of.f366641a));
        map.put("_build_info_sdk_name_", Build.SDK_VERSION_NAME);
        map.put("_wxapp_pay_entry_classname_", "com.tencent.mm.plugin.base.stub.WXPayEntryActivity");
    }
}

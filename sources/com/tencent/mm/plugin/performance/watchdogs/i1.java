package com.tencent.mm.plugin.performance.watchdogs;

import c70.w2;
import com.tencent.xwebsdk.BuildConfig;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class i1 implements w2 {
    public i1(h1 h1Var) {
    }

    @Override // c70.w2
    public String a() {
        return null;
    }

    @Override // c70.w2
    public String b() {
        return String.valueOf(BuildConfig.SDK_VERSION_CODE);
    }

    @Override // c70.w2
    public String c() {
        return null;
    }

    @Override // c70.w2
    public String d() {
        return String.valueOf(0);
    }

    @Override // c70.w2
    public String extra() {
        return null;
    }

    @Override // c70.v2
    public Map getExtra() {
        HashMap map = new HashMap();
        map.put("TbsVersion", String.valueOf(0));
        map.put("XWalkSdkVersion", b());
        return map;
    }

    @Override // c70.v2
    public String getTag() {
        return "WebViewVer";
    }
}

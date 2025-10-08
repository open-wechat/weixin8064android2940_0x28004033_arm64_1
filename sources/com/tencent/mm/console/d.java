package com.tencent.mm.console;

import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;

/* loaded from: classes7.dex */
public class d implements j23.g0 {
    @Override // j23.g0
    public void K(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("shortlink", "checkMagicPkg failed with %s", str);
        ((rd5.t0) rd5.t0.f344539d).B(new c(this, str));
    }

    @Override // j23.g0
    public void L(WxaMagicPkgInfo wxaMagicPkgInfo) {
        com.tencent.mm.sdk.platformtools.m2.j("shortlink", "checkMagicPkg success with %s", wxaMagicPkgInfo);
        if (wxaMagicPkgInfo != null) {
            ((rd5.t0) rd5.t0.f344539d).B(new b(this, wxaMagicPkgInfo));
        }
    }
}

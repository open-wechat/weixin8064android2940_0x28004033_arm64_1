package com.tencent.mm.console;

import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;
import tw4.u7;

/* loaded from: classes7.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WxaMagicPkgInfo f61709d;

    public b(d dVar, WxaMagicPkgInfo wxaMagicPkgInfo) {
        this.f61709d = wxaMagicPkgInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, this.f61709d.f139152n, 1).show();
    }
}

package com.tencent.mm.feature.wxpay;

import com.tencent.mm.autogen.events.BeforeAggressiveCleanCacheEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import nt0.kc;

/* loaded from: classes8.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BeforeAggressiveCleanCacheEvent f63881d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxPayFeatureService$1 f63882e;

    public i(WxPayFeatureService$1 wxPayFeatureService$1, BeforeAggressiveCleanCacheEvent beforeAggressiveCleanCacheEvent) {
        this.f63882e = wxPayFeatureService$1;
        this.f63881d = beforeAggressiveCleanCacheEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f63881d.f51346g.f213888a;
        boolean z16 = (i16 & 1) == 1;
        m2.j("MicroMsg.WxPayFeatureService", "receive BeforeAggressiveCleanCacheEvent, flag:%s isOtherCleanEvent:%s", Integer.valueOf(i16), Boolean.valueOf(z16));
        if (z16) {
            this.f63882e.f63874d.aa();
            m2.j("MicroMsg.WxPayFeatureService", "WPHK clean config cache", null);
            r4 r4VarH = r4.H("mmkv.wallet");
            r4VarH.R("MMKV_KEY_WPHK_CONFIG_DATA");
            r4VarH.putLong("MMKV_KEY_WPHK_CONFIG_TIMESTAMP", kc.a());
            g0.INSTANCE.y(1882, 121);
        }
    }
}

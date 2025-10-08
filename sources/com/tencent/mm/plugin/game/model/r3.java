package com.tencent.mm.plugin.game.model;

import android.os.Bundle;
import com.tencent.mm.game.report.api.GameWebPerformanceInfo;

/* loaded from: classes6.dex */
public class r3 implements e20.e {

    /* renamed from: a */
    public final /* synthetic */ String f131995a;

    /* renamed from: b */
    public final /* synthetic */ GameWebPerformanceInfo f131996b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f131997c;

    /* renamed from: d */
    public final /* synthetic */ Bundle f131998d;

    public r3(String str, GameWebPerformanceInfo gameWebPerformanceInfo, com.tencent.mm.ipcinvoker.r rVar, Bundle bundle) {
        this.f131995a = str;
        this.f131996b = gameWebPerformanceInfo;
        this.f131997c = rVar;
        this.f131998d = bundle;
    }

    @Override // e20.e
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "preLoadWePkgAndWebCore end, time = %d", Long.valueOf(System.currentTimeMillis()));
        com.tencent.mm.ipcinvoker.w0.c(true, new q3(this));
    }
}

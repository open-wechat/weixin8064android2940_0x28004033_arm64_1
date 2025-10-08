package com.tencent.mm.feature.lite;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63357d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f63358e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f63359f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f63360g;

    public y0(i iVar, String str, int i16, String str2) {
        this.f63360g = iVar;
        this.f63357d = str;
        this.f63358e = i16;
        this.f63359f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Integer numValueOf = Integer.valueOf(this.f63358e);
        String str = this.f63357d;
        String str2 = this.f63359f;
        m2.j("MicroMsg.LiteAppFeatureService", "preloadLiteApp onTimer, appId:%s, engineId:%s, path:%s", str, numValueOf, str2);
        this.f63360g.Fd(str, str2);
    }
}

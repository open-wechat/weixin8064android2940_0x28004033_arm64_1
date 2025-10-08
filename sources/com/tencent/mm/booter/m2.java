package com.tencent.mm.booter;

/* loaded from: classes.dex */
public class m2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f60538d;

    public m2(int i16) {
        this.f60538d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10675, this.f60538d + "," + com.tencent.mm.sdk.platformtools.a0.f181947b);
    }
}

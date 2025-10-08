package com.tencent.mm.plugin.luckymoney.story;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;

/* loaded from: classes4.dex */
public class u0 implements dm.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f137226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f137227e;

    public u0(String str, long j16) {
        this.f137226d = str;
        this.f137227e = j16;
    }

    @Override // dm.k
    public void y(String str, dm.g gVar) {
        m2.j("MicroMsg.EnvelopeStoryVideoManager", "preload complete: %s %s", str, Integer.valueOf(gVar.field_retCode));
        ((HashSet) EnvelopeStoryVideoManager.f137112o).remove(str);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19228, this.f137226d, 0, 4, 0, 0, 0, Long.valueOf((SystemClock.elapsedRealtime() - this.f137227e) / 1000), 0);
    }
}

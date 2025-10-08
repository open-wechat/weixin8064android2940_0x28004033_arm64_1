package com.tencent.mm.plugin.scanner.view;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class g extends xc5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Integer f150565a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f150566b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f150567c;

    public g(e eVar, Integer num, di5.l lVar) {
        this.f150567c = eVar;
        this.f150565a = num;
        this.f150566b = lVar;
    }

    @Override // xc5.e
    public void a() {
        StringBuilder sb6 = new StringBuilder("retryOpenCameraDelay ");
        sb6.append(this.f150565a);
        sb6.append("s: ");
        ScanCardRectView scanCardRectView = this.f150567c.f150559a;
        int i16 = ScanCardRectView.f150519z;
        sb6.append(((xc5.c) scanCardRectView.f201916e).f422472b);
        sb6.append(", cameraFacing:");
        sb6.append(((xc5.c) this.f150567c.f150559a.f201916e).f422485o);
        m2.j("MicroMsg.ScanCardRectView", sb6.toString(), null);
        this.f150566b.invoke(Boolean.valueOf(((xc5.c) this.f150567c.f150559a.f201916e).f422472b));
    }
}

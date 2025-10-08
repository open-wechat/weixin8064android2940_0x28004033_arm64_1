package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes10.dex */
public class l3 implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SightCaptureUI f140567a;

    public l3(SightCaptureUI sightCaptureUI) {
        this.f140567a = sightCaptureUI;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.i0
    public void a(int i16) {
        v63.n nVar = this.f140567a.f140431m;
        if (nVar != null) {
            nVar.q(true, true, i16);
        }
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.i0
    public void b(int i16) {
        v63.n nVar = this.f140567a.f140431m;
        if (nVar != null) {
            nVar.q(false, true, i16);
        }
    }
}

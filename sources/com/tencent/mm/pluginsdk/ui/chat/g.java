package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public class g implements tw4.y1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppPanel f180013a;

    public g(AppPanel appPanel) {
        this.f180013a = appPanel;
    }

    @Override // tw4.y1
    public void a(int i16, int i17) {
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        AppPanel appPanel = this.f180013a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "onMeasure width: %d, heigth:%d, isMeasured:%b, gridWidth:%d, gridHeight:%d", numValueOf, numValueOf2, Boolean.valueOf(appPanel.f179654t), Integer.valueOf(appPanel.f179652r), Integer.valueOf(appPanel.f179653s));
        if ((appPanel.f179654t && Math.abs(appPanel.f179653s - i17) < 10) || i17 == 0 || i16 == 0) {
            return;
        }
        appPanel.getScreenOrientation();
        appPanel.f179654t = true;
        appPanel.f179653s = i17;
        appPanel.f179652r = i16;
        AppPanel.f(appPanel);
    }
}

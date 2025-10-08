package com.tencent.mm.plugin.appbrand.page;

import android.text.TextUtils;
import android.view.View;
import java.util.ConcurrentModificationException;

/* loaded from: classes8.dex */
public class ob implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wb f81854d;

    public ob(wb wbVar) {
        this.f81854d = wbVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        wb wbVar = this.f81854d;
        if (TextUtils.isEmpty(wbVar.f82106a.e1())) {
            return;
        }
        if (wbVar.f82111f) {
            try {
                wbVar.f82106a.I.removeOnLayoutChangeListener(this);
            } catch (ConcurrentModificationException unused) {
                wbVar.f82106a.q0(new nb(this, this));
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageViewOrientationExtensionImpl[AppBrandSplashAd]", "pageArea onLayoutChange appId[%s], url[%s], frozen[%b]", wbVar.f82106a.getAppId(), wbVar.f82106a.e1(), Boolean.valueOf(wbVar.f82112g));
            if (wbVar.f82112g) {
                wbVar.f82113h = true;
            } else {
                wbVar.a();
            }
        }
    }
}

package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenHeaderTipsListener;

/* loaded from: classes8.dex */
public class x7 implements DialogInterface.OnShowListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HalfScreenConfig f85106d;

    public x7(AppBrandUI appBrandUI, HalfScreenConfig halfScreenConfig) {
        this.f85106d = halfScreenConfig;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        WeAppHalfScreenHeaderTipsListener weAppHalfScreenHeaderTipsListener;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "handleDeclarePrompt: onShow", null);
        HalfScreenConfig halfScreenConfig = this.f85106d;
        if (halfScreenConfig == null || !halfScreenConfig.c() || (weAppHalfScreenHeaderTipsListener = halfScreenConfig.S) == null) {
            return;
        }
        weAppHalfScreenHeaderTipsListener.b();
    }
}

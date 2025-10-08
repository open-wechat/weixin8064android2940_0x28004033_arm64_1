package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.api.WeAppOpenDeclarePromptBundle;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenHeaderTipsListener;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUIDeclarePromptIPC;

/* loaded from: classes8.dex */
public class w7 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeAppOpenDeclarePromptBundle f85077d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HalfScreenConfig f85078e;

    public w7(AppBrandUI appBrandUI, WeAppOpenDeclarePromptBundle weAppOpenDeclarePromptBundle, HalfScreenConfig halfScreenConfig) {
        this.f85077d = weAppOpenDeclarePromptBundle;
        this.f85078e = halfScreenConfig;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        WeAppHalfScreenHeaderTipsListener weAppHalfScreenHeaderTipsListener;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "handleDeclarePrompt: onCancel", null);
        String str = com.tencent.mm.sdk.platformtools.a3.f181961b;
        WeAppOpenDeclarePromptBundle weAppOpenDeclarePromptBundle = this.f85077d;
        com.tencent.mm.ipcinvoker.d0.d(str, new AppBrandUIDeclarePromptIPC.IPCDeclarePromptCallbackParam(weAppOpenDeclarePromptBundle.f70640d, true, weAppOpenDeclarePromptBundle.f70641e), AppBrandUIDeclarePromptIPC.class, new v7(this));
        HalfScreenConfig halfScreenConfig = this.f85078e;
        if (halfScreenConfig == null || !halfScreenConfig.c() || (weAppHalfScreenHeaderTipsListener = halfScreenConfig.S) == null) {
            return;
        }
        weAppHalfScreenHeaderTipsListener.a();
    }
}

package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.api.WeAppOpenDeclarePromptBundle;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenHeaderTipsListener;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUIDeclarePromptIPC;

/* loaded from: classes8.dex */
public class u7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeAppOpenDeclarePromptBundle f85020d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HalfScreenConfig f85021e;

    public u7(AppBrandUI appBrandUI, WeAppOpenDeclarePromptBundle weAppOpenDeclarePromptBundle, HalfScreenConfig halfScreenConfig) {
        this.f85020d = weAppOpenDeclarePromptBundle;
        this.f85021e = halfScreenConfig;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WeAppHalfScreenHeaderTipsListener weAppHalfScreenHeaderTipsListener;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "handleDeclarePrompt: onClick", null);
        String str = com.tencent.mm.sdk.platformtools.a3.f181961b;
        WeAppOpenDeclarePromptBundle weAppOpenDeclarePromptBundle = this.f85020d;
        com.tencent.mm.ipcinvoker.d0.d(str, new AppBrandUIDeclarePromptIPC.IPCDeclarePromptCallbackParam(weAppOpenDeclarePromptBundle.f70640d, false, weAppOpenDeclarePromptBundle.f70641e), AppBrandUIDeclarePromptIPC.class, new t7(this));
        HalfScreenConfig halfScreenConfig = this.f85021e;
        if (halfScreenConfig == null || !halfScreenConfig.c() || (weAppHalfScreenHeaderTipsListener = halfScreenConfig.S) == null) {
            return;
        }
        weAppHalfScreenHeaderTipsListener.a();
    }
}

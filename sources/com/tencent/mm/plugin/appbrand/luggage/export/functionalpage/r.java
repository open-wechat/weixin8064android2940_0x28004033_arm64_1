package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPluginUI;

/* loaded from: classes8.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f80766d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f80767e;

    public r(t tVar, Context context) {
        this.f80767e = tVar;
        this.f80766d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f80766d;
        if (context instanceof AppBrandPluginUI) {
            ((AppBrandPluginUI) context).finish();
        }
    }
}

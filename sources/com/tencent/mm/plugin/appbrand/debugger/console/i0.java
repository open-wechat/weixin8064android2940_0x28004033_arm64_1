package com.tencent.mm.plugin.appbrand.debugger.console;

import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class i0 implements pp4.a {
    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        m2.j("MicroMsg.AppBrand.ConsolePrinterAccessible", "onResultAllow", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        n0.f73265a.a();
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        m2.j("MicroMsg.AppBrand.ConsolePrinterAccessible", "onResultCancel", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        m2.j("MicroMsg.AppBrand.ConsolePrinterAccessible", "onResultRefuse", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
    }
}

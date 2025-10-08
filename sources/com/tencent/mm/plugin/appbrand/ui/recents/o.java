package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p f84902d;

    public o(p pVar) {
        this.f84902d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f84902d.f84907v.f84787y.notifyDataSetChanged();
        } catch (IllegalStateException e16) {
            m2.s("MicroMsg.AppBrandLauncherRecentsList", "onLayoutChildren retry notifyDataSetChanged after scroll e=%s", e16);
        }
    }
}

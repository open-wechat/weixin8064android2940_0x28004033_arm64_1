package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f174411d;

    public h(i iVar) {
        this.f174411d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVar = this.f174411d;
        if (iVar.f174427h.e9() != null) {
            Bundle bundle = iVar.f174423d;
            if (bundle == null || bundle.getInt("isRefresh") != 1 || iVar.f174423d.getString("widgetId") == null) {
                iVar.f174427h.e9().Y(iVar.f174424e, iVar.f174425f, iVar.f174426g);
            } else {
                iVar.f174427h.e9().e0(iVar.f174423d.getString("widgetId"), iVar.f174424e);
            }
        }
    }
}

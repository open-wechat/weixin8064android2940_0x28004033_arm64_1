package com.tencent.mm.plugin.ipcall.ui;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallContactUI f134303d;

    public d1(IPCallContactUI iPCallContactUI) {
        this.f134303d = iPCallContactUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        IPCallContactUI iPCallContactUI = this.f134303d;
        w wVar = iPCallContactUI.f134082h;
        if (wVar == null || iPCallContactUI.f134081g == null || wVar.f134578v) {
            return;
        }
        String str = iPCallContactUI.f134088q;
        wVar.f134576t = str;
        if (x8.K0(str)) {
            wVar.f134577u = false;
        } else {
            wVar.f134577u = true;
        }
        ((HashMap) wVar.f196427g).clear();
        wVar.q();
        wVar.notifyDataSetChanged();
        iPCallContactUI.f134095x.sendEmptyMessage(2);
        iPCallContactUI.f134081g.invalidateViews();
    }
}

package com.tencent.mm.plugin.appbrand.jsapi;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class gd implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wc f76477d;

    public gd(wc wcVar) {
        this.f76477d = wcVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        wc wcVar = this.f76477d;
        if (itemId == 1) {
            wcVar.getClass();
            wcVar.b(new kd(wcVar));
            return;
        }
        if (itemId == 2) {
            wcVar.getClass();
            wcVar.b(new ld(wcVar));
        } else if (itemId == 3) {
            wcVar.getClass();
            wcVar.b(new zc(wcVar));
        } else {
            if (itemId != 4) {
                return;
            }
            wc.a(wcVar);
        }
    }
}

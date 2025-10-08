package com.tencent.mm.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public abstract class ub implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public long f197708d = -1;

    public int a() {
        return 1;
    }

    public boolean b() {
        return false;
    }

    public abstract void c(MenuItem menuItem);

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCustomMenuItemClickListener", "button onclick", null);
        int iA = a();
        if (iA == 0) {
            c(menuItem);
        } else if (iA == 1) {
            if (this.f197708d != -1) {
                long jNanoTime = (System.nanoTime() - this.f197708d) / 1000000;
                if (jNanoTime < 500) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCustomMenuItemClickListener", "click time limited limitetime:%d, delaytime:%d", Long.valueOf(jNanoTime), 500L);
                    return false;
                }
            }
            this.f197708d = System.nanoTime();
            if (b()) {
                menuItem.setEnabled(false);
                com.tencent.mm.sdk.platformtools.x3.i(new tb(this, menuItem), 500L);
            }
            c(menuItem);
        }
        return false;
    }
}

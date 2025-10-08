package com.tencent.mm.ui.chatting.component;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class ec implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MenuItem.OnMenuItemClickListener f187320d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tb f187321e;

    public ec(tb tbVar, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f187321e = tbVar;
        this.f187320d = onMenuItemClickListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f187320d;
        if (onMenuItemClickListener != null) {
            onMenuItemClickListener.onMenuItemClick(new tw4.h4(this.f187321e.f186947d.g(), 0, 0));
        }
    }
}

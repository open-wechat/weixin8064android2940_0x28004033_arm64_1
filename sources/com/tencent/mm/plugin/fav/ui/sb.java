package com.tencent.mm.plugin.fav.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public class sb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb f95764d;

    public sb(tb tbVar) {
        this.f95764d = tbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (rg0.j1.d().o() == 6 || rg0.j1.d().o() == 4) {
            return;
        }
        tb tbVar = this.f95764d;
        xb xbVar = tbVar.f95793d;
        if (xbVar.f95921d == 1) {
            MMActivity mMActivity = xbVar.f95923f;
            tw4.e1.r(mMActivity, mMActivity.getString(R.string.f46471wu), "");
            tbVar.f95793d.b();
        }
    }
}

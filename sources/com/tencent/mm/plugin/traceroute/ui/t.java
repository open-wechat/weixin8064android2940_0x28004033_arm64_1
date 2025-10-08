package com.tencent.mm.plugin.traceroute.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import tw4.e1;

/* loaded from: classes11.dex */
public class t implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NetworkDiagnoseUI f165361d;

    public t(NetworkDiagnoseUI networkDiagnoseUI) {
        this.f165361d = networkDiagnoseUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = NetworkDiagnoseUI.f165334o;
        NetworkDiagnoseUI networkDiagnoseUI = this.f165361d;
        networkDiagnoseUI.getClass();
        e1.j(networkDiagnoseUI, R.string.bau, R.string.bp9, R.string.f46580zu, R.string.f46474wx, new a0(networkDiagnoseUI), new b0(networkDiagnoseUI));
        return true;
    }
}

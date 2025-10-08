package com.tencent.mm.plugin.shake.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class e0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShakeMsgListUI f152503d;

    public e0(ShakeMsgListUI shakeMsgListUI) {
        this.f152503d = shakeMsgListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ShakeMsgListUI shakeMsgListUI = this.f152503d;
        tw4.e1.J(shakeMsgListUI.getContext(), true, shakeMsgListUI.getString(R.string.j2x), "", shakeMsgListUI.getString(R.string.i8e), shakeMsgListUI.getString(R.string.f46319sg), new c0(this), new d0(this));
        return true;
    }
}

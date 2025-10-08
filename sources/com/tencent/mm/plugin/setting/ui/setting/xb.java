package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes6.dex */
public final class xb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ cc f152189d;

    public xb(cc ccVar) {
        this.f152189d = ccVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        cc ccVar = this.f152189d;
        BaseMvvmActivity baseMvvmActivityC3 = ccVar.C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setResult(2);
        }
        BaseMvvmActivity baseMvvmActivityC32 = ccVar.C3();
        if (baseMvvmActivityC32 == null) {
            return false;
        }
        baseMvvmActivityC32.finish();
        return false;
    }
}

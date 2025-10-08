package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class p8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ x8 f151898d;

    public p8(x8 x8Var) {
        this.f151898d = x8Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        x8 x8Var = this.f151898d;
        BaseMvvmActivity baseMvvmActivityC3 = x8Var.C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.finish();
        }
        BaseMvvmActivity baseMvvmActivityC32 = x8Var.C3();
        if (baseMvvmActivityC32 == null) {
            return false;
        }
        baseMvvmActivityC32.setResult(1);
        return false;
    }
}

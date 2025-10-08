package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes6.dex */
public final class sb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ wb f152006d;

    public sb(wb wbVar) {
        this.f152006d = wbVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        BaseMvvmActivity baseMvvmActivityC3 = this.f152006d.C3();
        if (baseMvvmActivityC3 == null) {
            return false;
        }
        baseMvvmActivityC3.finish();
        return false;
    }
}

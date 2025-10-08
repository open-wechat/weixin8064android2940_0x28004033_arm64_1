package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class ki implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseMvvmActivity f151746d;

    public ki(BaseMvvmActivity baseMvvmActivity) {
        this.f151746d = baseMvvmActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f151746d.finish();
        return false;
    }
}

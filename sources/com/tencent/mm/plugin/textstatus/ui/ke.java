package com.tencent.mm.plugin.textstatus.ui;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class ke implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ qe f164124d;

    public ke(qe qeVar) {
        this.f164124d = qeVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        AppCompatActivity activity = this.f164124d.getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity == null) {
            return true;
        }
        mMActivity.onBackPressed();
        return true;
    }
}

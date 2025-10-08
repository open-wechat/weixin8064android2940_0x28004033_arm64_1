package com.tencent.mm.plugin.textstatus.ui;

import android.view.MenuItem;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes7.dex */
public final class jb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusHistoryUI f164091d;

    public jb(TextStatusHistoryUI textStatusHistoryUI) {
        this.f164091d = textStatusHistoryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FragmentActivity activity = this.f164091d.getActivity();
        if (activity == null) {
            return true;
        }
        activity.finish();
        return true;
    }
}

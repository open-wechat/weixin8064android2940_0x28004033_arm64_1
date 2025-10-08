package com.tencent.mm.plugin.textstatus.ui;

import android.view.MenuItem;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes7.dex */
public final class i2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StatusAlbumUI f164057d;

    public i2(StatusAlbumUI statusAlbumUI) {
        this.f164057d = statusAlbumUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FragmentActivity activity = this.f164057d.getActivity();
        if (activity == null) {
            return true;
        }
        activity.finish();
        return true;
    }
}

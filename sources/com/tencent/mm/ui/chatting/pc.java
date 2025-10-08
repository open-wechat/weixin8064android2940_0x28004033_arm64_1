package com.tencent.mm.ui.chatting;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class pc implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextPreviewUI f189849d;

    public pc(TextPreviewUI textPreviewUI) {
        this.f189849d = textPreviewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f189849d.finish();
        return true;
    }
}

package com.tencent.mm.plugin.emoji.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class r3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmoticonNewPersonCenterManagerActivity f92689d;

    public r3(EmoticonNewPersonCenterManagerActivity emoticonNewPersonCenterManagerActivity) {
        this.f92689d = emoticonNewPersonCenterManagerActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f92689d.finish();
        return true;
    }
}

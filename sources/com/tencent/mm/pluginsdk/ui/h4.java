package com.tencent.mm.pluginsdk.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class h4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoiceInputUI f180415d;

    public h4(VoiceInputUI voiceInputUI) {
        this.f180415d = voiceInputUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws IllegalAccessException, IllegalArgumentException {
        this.f180415d.K6(1);
        return true;
    }
}

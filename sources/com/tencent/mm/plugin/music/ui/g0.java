package com.tencent.mm.plugin.music.ui;

import android.content.res.Resources;
import com.tencent.mm.plugin.music.ui.MusicMainUI;

/* loaded from: classes9.dex */
public class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MusicMainUI.AnonymousClass4 f141923d;

    public g0(MusicMainUI.AnonymousClass4 anonymousClass4) {
        this.f141923d = anonymousClass4;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        MusicMainUI.this.f141889i.setCurrentItem(r0.getCurrentItem() - 1);
    }
}

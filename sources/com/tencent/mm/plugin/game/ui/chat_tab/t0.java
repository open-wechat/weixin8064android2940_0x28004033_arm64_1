package com.tencent.mm.plugin.game.ui.chat_tab;

import com.tencent.mm.plugin.game.ui.chat_tab.GameTabWidget2;

/* loaded from: classes6.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f132873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameTabWidget2.AnonymousClass3 f132874e;

    public t0(GameTabWidget2.AnonymousClass3 anonymousClass3, int i16) {
        this.f132874e = anonymousClass3;
        this.f132873d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        GameTabWidget2.AnonymousClass3 anonymousClass3 = this.f132874e;
        int i16 = this.f132873d;
        if (i16 == 0) {
            GameTabWidget2.this.setVisibility(8);
        } else if (i16 == 1) {
            GameTabWidget2.this.setVisibility(0);
        }
    }
}

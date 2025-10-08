package com.tencent.mm.plugin.game.ui.chat_tab;

import android.database.DataSetObserver;

/* loaded from: classes6.dex */
public class u0 extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameTabWidget2 f132876a;

    public u0(GameTabWidget2 gameTabWidget2) {
        this.f132876a = gameTabWidget2;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        GameTabWidget2.a(this.f132876a);
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        GameTabWidget2.a(this.f132876a);
    }
}

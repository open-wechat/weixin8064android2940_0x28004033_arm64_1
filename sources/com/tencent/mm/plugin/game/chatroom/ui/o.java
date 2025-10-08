package com.tencent.mm.plugin.game.chatroom.ui;

import androidx.lifecycle.k0;

/* loaded from: classes9.dex */
public final class o implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f130451d;

    public o(t tVar) {
        this.f130451d = tVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        fu2.b bVar = (fu2.b) obj;
        if (bVar != null) {
            q.a(q.f130453a, bVar, this.f130451d, true);
        }
    }
}

package com.tencent.mm.ui.chatting;

import android.view.MotionEvent;

/* loaded from: classes7.dex */
public final class ba implements com.tencent.mm.ui.pc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ia f186857a;

    public ba(ia iaVar) {
        this.f186857a = iaVar;
    }

    @Override // com.tencent.mm.ui.pc
    public void a(MotionEvent motionEvent) {
        if (motionEvent != null) {
            this.f186857a.c4(motionEvent);
        }
    }

    @Override // com.tencent.mm.ui.pc
    public String key() {
        return String.valueOf(this.f186857a.hashCode());
    }
}

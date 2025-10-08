package com.tencent.mm.ui.chatting.adapter;

import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class n implements q {

    /* renamed from: b, reason: collision with root package name */
    public final int f186800b;

    public n(int i16) {
        this.f186800b = i16;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.q
    public int getAdapterPosition() {
        return this.f186800b;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.q
    public x0 getViewHolderScope() {
        return null;
    }

    public String toString() {
        return "" + this.f186800b;
    }
}

package com.tencent.mm.ui.chatting.presenter;

/* loaded from: classes7.dex */
public class l1 extends androidx.recyclerview.widget.t0 {

    /* renamed from: b */
    public final /* synthetic */ u1 f189954b;

    public l1(u1 u1Var) {
        this.f189954b = u1Var;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        return ((com.tencent.mm.ui.chatting.adapter.w) this.f189954b.f190016e.get(i16)).f186812c == Integer.MAX_VALUE ? 4 : 1;
    }
}

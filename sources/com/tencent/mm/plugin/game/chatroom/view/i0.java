package com.tencent.mm.plugin.game.chatroom.view;

/* loaded from: classes9.dex */
public class i0 implements androidx.recyclerview.widget.o1 {

    /* renamed from: a */
    public final /* synthetic */ j0 f130743a;

    public i0(j0 j0Var) {
        this.f130743a = j0Var;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        this.f130743a.notifyItemRangeChanged(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        this.f130743a.notifyItemRangeInserted(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        this.f130743a.notifyItemRangeRemoved(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
        this.f130743a.notifyItemMoved(i16, i17);
    }
}

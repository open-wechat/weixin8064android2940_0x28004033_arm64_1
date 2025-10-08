package com.tencent.mm.plugin.game.chatroom.view;

/* loaded from: classes9.dex */
public class d3 implements androidx.recyclerview.widget.o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i3 f130665a;

    public d3(i3 i3Var) {
        this.f130665a = i3Var;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        i3 i3Var = this.f130665a;
        i3Var.f130770r.Y1.notifyItemRangeChanged(i16, i17, obj);
        int i18 = i3Var.f130770r.f130558f2;
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        this.f130665a.f130770r.Y1.notifyItemRangeInserted(i16, i17);
        if (this.f130665a.f130770r.f130558f2 == 1) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            c3 c3Var = new c3(this, i16, i17);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(c3Var, 0L, false);
        }
        int i18 = this.f130665a.f130770r.f130558f2;
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        i3 i3Var = this.f130665a;
        i3Var.f130770r.Y1.notifyItemRangeRemoved(i16, i17);
        int i18 = i3Var.f130770r.f130558f2;
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
        i3 i3Var = this.f130665a;
        i3Var.f130770r.Y1.notifyItemMoved(i16, i17);
        int i18 = i3Var.f130770r.f130558f2;
    }
}

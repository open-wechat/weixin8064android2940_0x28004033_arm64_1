package com.tencent.mm.ui;

/* loaded from: classes7.dex */
public class ai implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bi f185552d;

    public ai(bi biVar) {
        this.f185552d = biVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        zc1.e0 e0Var = this.f185552d.f186294a.f185490r;
        if (e0Var != null && e0Var.f443487a != null) {
            this.f185552d.f186294a.f185486n.edit().putBoolean("room_add_blacklist", ((Boolean) this.f185552d.f186294a.f185490r.f443487a).booleanValue()).commit();
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f185552d.f186294a.f185480e).notifyDataSetChanged();
    }
}

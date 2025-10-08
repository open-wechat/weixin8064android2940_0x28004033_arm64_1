package com.tencent.mm.ui;

/* loaded from: classes7.dex */
public class ci implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f193360d;

    /* renamed from: e */
    public final /* synthetic */ di f193361e;

    public ci(di diVar, boolean z16) {
        this.f193361e = diVar;
        this.f193360d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f193361e.f195410a.f185490r.f443487a = Boolean.valueOf(this.f193360d);
        this.f193361e.f195410a.f185486n.edit().putBoolean("room_add_blacklist", this.f193360d).commit();
        ((com.tencent.mm.ui.base.preference.h0) this.f193361e.f195410a.f185480e).notifyDataSetChanged();
    }
}

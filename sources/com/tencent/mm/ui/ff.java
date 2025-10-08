package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class ff implements rh.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NewChattingTabUI f195486d;

    public ff(NewChattingTabUI newChattingTabUI) {
        this.f195486d = newChattingTabUI;
    }

    @Override // rh.a
    public void a(int i16) {
        if (pg.a.i("clicfg_matrix_trim_memory_chattingtab_prepared_bitmap", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "systemTrim: recyclePrepareBitmap", null);
            this.f195486d.p();
        }
    }

    @Override // rh.a
    public void b() {
        if (pg.a.i("clicfg_matrix_trim_memory_chattingtab_prepared_bitmap", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "backgroundTrim: recyclePrepareBitmap", null);
            this.f195486d.p();
        }
    }
}

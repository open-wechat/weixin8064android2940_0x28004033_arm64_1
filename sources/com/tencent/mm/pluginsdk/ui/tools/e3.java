package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes9.dex */
public final class e3 implements ea.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FileSelectorUI f181144d;

    public e3(FileSelectorUI fileSelectorUI) {
        this.f181144d = fileSelectorUI;
    }

    @Override // ea.c
    public void W1(ea.i iVar) {
        Object obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "onTabReselected() called with: tab = " + iVar, null);
        if (iVar == null || (obj = iVar.f219935a) == null || !(obj instanceof e7)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "onTabReselected " + obj, null);
    }

    @Override // ea.c
    public void j1(ea.i iVar) {
        Object obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "onTabSelected() called with: tab = " + iVar, null);
        o1 o1Var = FileSelectorUI.E;
        FileSelectorUI fileSelectorUI = this.f181144d;
        fileSelectorUI.getClass();
        if (iVar == null || (obj = iVar.f219935a) == null || !(obj instanceof e7)) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("handleTabSelected item ");
        e7 e7Var = (e7) obj;
        int i16 = e7Var.f181152c;
        sb6.append(i16);
        sb6.append(" selected");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", sb6.toString(), null);
        e7Var.a(false);
        if (i16 == 4) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).Ca(145, new q2(obj, iVar, fileSelectorUI, i16), "android.permission.READ_EXTERNAL_STORAGE");
            return;
        }
        e7Var.a(true);
        iVar.b();
        fileSelectorUI.W6(i16);
    }

    @Override // ea.c
    public void m2(ea.i iVar) {
        Object obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "onTabUnselected() called with: tab = " + iVar, null);
        if (iVar == null || (obj = iVar.f219935a) == null || !(obj instanceof e7)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "onTabUnselected " + obj, null);
        ((e7) obj).a(false);
    }
}

package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes10.dex */
public final class d2 extends c2 {

    /* renamed from: p */
    public int f181125p;

    /* renamed from: q */
    public boolean f181126q;

    /* renamed from: r */
    public final /* synthetic */ FileSelectorUI f181127r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(FileSelectorUI fileSelectorUI) {
        super(0L, null, 0L, null, null, null, 0L, 0, false, null, false, false, 4095, null);
        this.f181127r = fileSelectorUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.c2
    public c2 a() {
        d2 d2Var = new d2(this.f181127r);
        b(d2Var);
        d2Var.f181126q = this.f181126q;
        d2Var.f181125p = this.f181125p;
        return d2Var;
    }
}

package x52;

/* loaded from: classes.dex */
public final class yh implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f420848d;

    public yh(com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f420848d = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        this.f420848d.o(null);
        g4Var.clear();
        for (int i16 = 1; i16 < 16; i16++) {
            g4Var.f(i16, String.valueOf(i16));
        }
    }
}

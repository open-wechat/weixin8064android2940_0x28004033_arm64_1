package pl3;

/* loaded from: classes6.dex */
public final class w2 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f328327d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f328328e;

    public w2(com.tencent.mm.ui.widget.dialog.i1 i1Var, int i16) {
        this.f328327d = i1Var;
        this.f328328e = i16;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.g(0, "\u4ee5X\u5b9e\u9a8c\u4e3a\u4e3b", 0);
        g4Var.g(1, "\u4ee5\u7ef4\u4fee\u5382\u4e3a\u4e3b", 0);
        this.f328327d.R1 = this.f328328e;
    }
}

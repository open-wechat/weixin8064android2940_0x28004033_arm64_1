package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

/* loaded from: classes12.dex */
public final class q0 implements pj3.f {

    /* renamed from: a */
    public final /* synthetic */ a1 f146972a;

    public q0(a1 a1Var) {
        this.f146972a = a1Var;
    }

    @Override // pj3.f
    public void b(int i16, String musicKey) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        a1 a1Var = this.f146972a;
        oj3.c cVar = a1Var.f146913y;
        if (cVar != null) {
            cVar.O0(musicKey, bk3.x.f16861a);
        }
        oj3.c cVar2 = a1Var.f146913y;
        if (cVar2 != null) {
            cVar2.M0(musicKey);
        }
        a1Var.D++;
    }

    @Override // pj3.f
    public void c(int i16, String musicKey) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        a1 a1Var = this.f146972a;
        oj3.c cVar = a1Var.f146913y;
        if (cVar != null) {
            cVar.O0(musicKey, bk3.v.f16859a);
        }
        oj3.c cVar2 = a1Var.f146913y;
        if (cVar2 == null) {
            return;
        }
        cVar2.M0("");
    }

    @Override // pj3.f
    public void e(int i16, String musicKey, jk3.g mode) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        kotlin.jvm.internal.o.g(mode, "mode");
        oj3.c cVar = this.f146972a.f146913y;
        if (cVar != null) {
            cVar.O0(musicKey, new bk3.t(mode));
        }
    }

    @Override // pj3.f
    public void f(int i16, String musicKey) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        oj3.c cVar = this.f146972a.f146913y;
        if (cVar != null) {
            cVar.O0(musicKey, bk3.w.f16860a);
        }
    }
}

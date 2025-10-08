package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public class r1 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ e2 f129404n;

    public r1(e2 e2Var, FTS5SearchMessageLogic$1 fTS5SearchMessageLogic$1) {
        this.f129404n = e2Var;
    }

    @Override // fs2.c
    public String getName() {
        return "DeleteKefuMessage";
    }

    @Override // fs2.c
    public boolean i() {
        ls2.f fVar = this.f129404n.f129296h;
        ((com.tencent.mm.plugin.fts.o) fVar.f223637f).j(String.format("UPDATE %s SET status = ? WHERE aux_index LIKE '%%%s';", fVar.q(), "@kefu.openim"), new Integer[]{-1});
        return false;
    }
}

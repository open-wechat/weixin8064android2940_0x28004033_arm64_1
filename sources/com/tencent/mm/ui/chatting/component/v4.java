package com.tencent.mm.ui.chatting.component;

import java.util.HashSet;

/* loaded from: classes3.dex */
public class v4 implements hb0.s0 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188231d;

    /* renamed from: e */
    public final /* synthetic */ HashSet f188232e;

    /* renamed from: f */
    public final /* synthetic */ c5 f188233f;

    public v4(c5 c5Var, com.tencent.mm.storage.i8 i8Var, HashSet hashSet) {
        this.f188233f = c5Var;
        this.f188231d = i8Var;
        this.f188232e = hashSet;
    }

    @Override // hb0.s0
    public void l(hb0.p0 p0Var) {
        com.tencent.mm.storage.i8 i8Var = this.f188231d;
        if (i8Var.I0().equals(p0Var.f260401a)) {
            ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
            String str = p0Var.f260401a;
            aw0.t2 t2VarG = aw0.b3.g(str);
            if (t2VarG == null || !t2VarG.i()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingMoreBtnBarHelper", "oreh downloadVideoAndFav fialed msgID:%d, fileName:%s", Long.valueOf(i8Var.getMsgId()), str);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingMoreBtnBarHelper", "oreh downloadVideoAndFav suc msgID:%d, fileName:%s", Long.valueOf(i8Var.getMsgId()), str);
            }
            ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
            aw0.m2.ya().y(this);
            Long lValueOf = Long.valueOf(i8Var.getMsgId());
            HashSet hashSet = this.f188232e;
            hashSet.remove(lValueOf);
            this.f188233f.a(hashSet);
        }
    }
}

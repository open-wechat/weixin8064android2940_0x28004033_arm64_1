package com.tencent.mm.ui.chatting;

import android.os.Looper;

/* loaded from: classes7.dex */
public class l9 implements hb0.s0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d02.b f189709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f189710e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q9 f189711f;

    public l9(q9 q9Var, d02.b bVar, Object obj) {
        this.f189711f = q9Var;
        this.f189709d = bVar;
        this.f189710e = obj;
    }

    @Override // hb0.s0
    public void l(hb0.p0 p0Var) {
        d02.b bVar = this.f189709d;
        if (bVar.f207338d.I0().equals(p0Var.f260401a)) {
            ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
            String str = p0Var.f260401a;
            aw0.t2 t2VarG = aw0.b3.g(str);
            com.tencent.mm.storage.i8 i8Var = bVar.f207338d;
            if (t2VarG == null || !t2VarG.i()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavMsgHandle", "oreh downloadVideoAndFav fialed msgID:%d, fileName:%s", Long.valueOf(i8Var.getMsgId()), str);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavMsgHandle", "oreh downloadVideoAndFav suc msgID:%d, fileName:%s", Long.valueOf(i8Var.getMsgId()), str);
            ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
            aw0.m2.ya().y(this);
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new k9(this));
        }
    }
}

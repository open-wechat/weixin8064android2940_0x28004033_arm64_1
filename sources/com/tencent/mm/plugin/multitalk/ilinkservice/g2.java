package com.tencent.mm.plugin.multitalk.ilinkservice;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import wq4.l40;
import wq4.rp6;
import wq4.sp6;

/* loaded from: classes13.dex */
public class g2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l40 f140788d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f140789e;

    public g2(h2 h2Var, l40 l40Var) {
        this.f140789e = h2Var;
        this.f140788d = l40Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.ipcinvoker.wx_extension.x xVar = (com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class);
        i4 i4Var = this.f140789e.f140797a;
        v vVar = i4Var.f140828i;
        long j16 = i4Var.f140830l1;
        vVar.getClass();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new rp6();
        lVar.f66575b = new sp6();
        l40 l40Var = this.f140788d;
        lVar.f66577d = l40Var.f403736f;
        lVar.f66576c = l40Var.f403737g;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        boolean z16 = l40Var.f403738h;
        lVar.f66583j = z16;
        if (z16) {
            lVar.f66584k = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        }
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        ((rp6) oVarA.f66620a.f66594a).f409221d = l40Var.f403735e;
        ((z30.i) xVar).aa(oVarA, new f2(this));
    }
}

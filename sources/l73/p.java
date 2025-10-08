package l73;

import com.tencent.mm.autogen.mmdata.rpt.ReferMsgActionStruct;
import lw.k0;
import lw.n0;
import lw.o0;
import lw.p0;

/* loaded from: classes15.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f296445d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f296446e;

    public p(k0 k0Var, int i16) {
        this.f296445d = k0Var;
        this.f296446e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ReferMsgActionStruct referMsgActionStruct = new ReferMsgActionStruct();
        referMsgActionStruct.f57022d = this.f296445d.f301141d;
        o0 o0Var = o0.f301156e;
        referMsgActionStruct.f57028j = 2L;
        n0 n0Var = n0.f301152e;
        referMsgActionStruct.f57029k = 1L;
        p0[] p0VarArr = p0.f301162d;
        referMsgActionStruct.f57026h = 2L;
        referMsgActionStruct.f57024f = this.f296446e;
        referMsgActionStruct.k();
    }
}

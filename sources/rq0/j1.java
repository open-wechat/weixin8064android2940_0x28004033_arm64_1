package rq0;

import com.tencent.mm.modelgeo.Addr;

/* loaded from: classes.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ o1 f348045d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(o1 o1Var) {
        super(1);
        this.f348045d = o1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Addr addr = (Addr) obj;
        com.tencent.mm.sdk.platformtools.m2.j("LocationUIC", "requestClipPoi: result addr " + addr, null);
        ((w0) this.f348045d.f348206z).invoke(addr != null ? mr0.h.a(addr) : null);
        return oh5.f0.f319900a;
    }
}

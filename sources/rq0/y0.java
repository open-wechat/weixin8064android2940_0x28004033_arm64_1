package rq0;

import com.tencent.mm.modelgeo.Addr;

/* loaded from: classes.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f348504d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(kotlinx.coroutines.q qVar) {
        super(1);
        this.f348504d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Addr addr = (Addr) obj;
        com.tencent.mm.sdk.platformtools.m2.j("LocationUIC", "onPermissionsGranted: result addr " + addr, null);
        ao0.q.a(this.f348504d, addr != null ? mr0.h.a(addr) : null);
        return oh5.f0.f319900a;
    }
}

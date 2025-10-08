package gl0;

import android.content.Context;

/* loaded from: classes11.dex */
public final class a2 extends j2 {
    public a2() {
        super(5);
    }

    @Override // gl0.j2
    public boolean a() {
        if (!j2.f254112b.a() || !nl.k.j(nl.k.N, null, 1, null)) {
            return false;
        }
        p1 p1VarA = p1.f254161d.a();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (p1VarA.i(context)) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "abort: not-appStandby", null);
        return false;
    }

    @Override // gl0.j2
    public t2 b() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "#recyclingAppStandby", null);
        if (a()) {
            return a3.b(a3.f254075d.a(), this.f254121a);
        }
        return null;
    }
}

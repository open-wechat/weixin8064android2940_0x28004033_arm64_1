package qb2;

import wq4.jp1;

/* loaded from: classes3.dex */
public final class pb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f334799d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f334800e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb(long j16, long j17) {
        super(0);
        this.f334799d = j16;
        this.f334800e = j17;
    }

    @Override // di5.a
    public Object invoke() {
        jp1 jp1Var;
        jp1 jp1Var2;
        StringBuilder sb6 = new StringBuilder("heartBeat liveId:");
        sb6.append(this.f334799d);
        sb6.append(" delay:");
        sb6.append(this.f334800e);
        sb6.append(" curLive:");
        nc ncVar = nc.f334681a;
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        boolean z16 = false;
        sb6.append((x0Var == null || (jp1Var2 = x0Var.f444317q) == null) ? null : Long.valueOf(jp1Var2.getLong(0)));
        sb6.append(" liveId:");
        sb6.append(this.f334799d);
        sb6.append(" isFinish: ");
        de deVar = nc.f334688d0;
        sb6.append(deVar != null ? Boolean.valueOf(deVar.f334274b) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", sb6.toString(), null);
        if (this.f334799d > 0) {
            zd2.x0 x0Var2 = (zd2.x0) ncVar.i(zd2.x0.class);
            if (x0Var2 != null && (jp1Var = x0Var2.f444317q) != null && jp1Var.getLong(0) == this.f334799d) {
                z16 = true;
            }
            if (z16) {
                de deVar2 = nc.f334688d0;
                if (deVar2 != null) {
                    deVar2.b();
                }
                de deVar3 = nc.f334688d0;
                if (deVar3 != null) {
                    deVar3.c(Long.valueOf(this.f334800e));
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

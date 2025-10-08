package qb2;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class ib extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f334491d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib(kotlin.jvm.internal.g0 g0Var) {
        super(0);
        this.f334491d = g0Var;
    }

    @Override // di5.a
    public Object invoke() {
        long j16 = this.f334491d.f292780d;
        tb2.e eVar = tb2.e.f363001m;
        if (eVar != null) {
            zd2.x0 x0Var = (zd2.x0) eVar.a(zd2.x0.class);
            StringBuilder sb6 = new StringBuilder("keepAliveGuard it.isLiveStarted():");
            sb6.append(((zd2.v0) x0Var.business(zd2.v0.class)).W4());
            sb6.append(" heartbeatGuardEnable:");
            sb6.append(z6.f335187a > 0);
            sb6.append(" liveId:");
            jp1 jp1Var = x0Var.f444317q;
            sb6.append(jp1Var != null ? Long.valueOf(jp1Var.getLong(0)) : null);
            sb6.append(" HEART_BEAT_GUARD_INTERVAL:");
            sb6.append(z6.f335187a);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGuard", sb6.toString(), null);
            if (z6.f335189c) {
                if (((zd2.v0) x0Var.business(zd2.v0.class)).W4()) {
                    oa oaVar = new oa(x0Var.f444317q.getLong(0));
                    de5.c cVar = z6.f335190d;
                    if (cVar != null) {
                        cVar.cancel(false);
                    }
                    rd5.t0 t0Var = (rd5.t0) rd5.t0.f344539d;
                    t0Var.getClass();
                    z6.f335190d = t0Var.z(oaVar, j16 + CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL, false);
                } else {
                    de5.c cVar2 = z6.f335190d;
                    if (cVar2 != null) {
                        cVar2.cancel(false);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

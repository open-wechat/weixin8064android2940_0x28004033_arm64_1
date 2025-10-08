package i84;

import b94.l1;
import b94.n1;
import b94.z0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObject;
import com.tencent.unit_rc.WeakPtr;
import gf5.gc0;
import gf5.pb0;
import rd5.t0;

/* loaded from: classes9.dex */
public final class m extends BaseObject implements l1, z0 {

    /* renamed from: d */
    public final g74.a f268354d;

    /* renamed from: e */
    public WeakPtr f268355e;

    /* renamed from: f */
    public int f268356f;

    public m(g74.a tingBizType) {
        kotlin.jvm.internal.o.g(tingBizType, "tingBizType");
        this.f268354d = tingBizType;
        this.f268356f = -1;
    }

    @Override // b94.z0
    public void H0(String listenId, pb0 pb0Var) {
        kotlin.jvm.internal.o.g(listenId, "listenId");
        ((t0) t0.f344539d).h(new i(this, listenId, pb0Var), "MicroMsg.TingPlayAppNotificationModule");
    }

    public final void g0(n1 n1Var) {
        String str = "attachPlayApp playApp: %s, tingBizType: " + this.f268354d;
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(n1Var != null ? n1Var.hashCode() : 0);
        m2.j("MicroMsg.TingPlayAppNotificationModule", str, objArr);
        this.f268355e = new WeakPtr(n1Var);
    }

    @Override // b94.l1
    public void n(gc0 playingInfo) {
        kotlin.jvm.internal.o.g(playingInfo, "playingInfo");
        ((t0) t0.f344539d).h(new j(this, playingInfo), "MicroMsg.TingPlayAppNotificationModule");
        ((t0) t0.f344539d).B(new k(playingInfo, this));
    }
}

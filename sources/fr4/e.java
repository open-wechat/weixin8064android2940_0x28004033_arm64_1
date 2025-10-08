package fr4;

import com.tencent.mm.network.l0;
import com.tencent.mm.network.n0;
import com.tencent.mm.network.v0;
import com.tencent.mm.network.z0;
import hr4.u;

/* loaded from: classes9.dex */
public class e extends n0 {

    /* renamed from: d, reason: collision with root package name */
    public final v0 f232982d;

    /* renamed from: e, reason: collision with root package name */
    public final l0 f232983e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f232984f = false;

    public e(v0 v0Var, l0 l0Var) {
        this.f232982d = v0Var;
        this.f232983e = l0Var;
    }

    @Override // com.tencent.mm.network.o0
    public void F3(int i16, int i17, int i18, String str, z0 z0Var, byte[] bArr, int i19, int i26) {
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        Integer numValueOf3 = Integer.valueOf(i18);
        Boolean bool = Boolean.FALSE;
        u.b("MicroMsg.RemoteOnGYNetEnd", "onGYNetEnd netId:%d, errType:%d, errCode:%d, isCancel:%b, hash[,%d]", numValueOf, numValueOf2, numValueOf3, bool, Integer.valueOf(this.f232982d.hashCode()));
        if (this.f232984f) {
            return;
        }
        this.f232984f = true;
        u.b("MicroMsg.RemoteOnGYNetEnd", "onGYNetEnd netId:%d, errType:%d, errCode:%d, isCancel:%b", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), bool);
        this.f232983e.onGYNetEnd(i16, i17, i18, str, this.f232982d, bArr);
    }
}

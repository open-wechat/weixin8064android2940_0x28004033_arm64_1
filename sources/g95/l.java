package g95;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;

/* loaded from: classes13.dex */
public final class l extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f236919d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar) {
        super(0);
        this.f236919d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.MVR.RenderComponentManager", "triger remote render ", null);
        n nVar = this.f236919d;
        h95.e eVar = new h95.e(0, "remote_render", 1, null);
        n nVar2 = this.f236919d;
        kotlinx.coroutines.l.d(nVar2.f236923f, null, null, new k(eVar, nVar2, null), 3, null);
        n.b(nVar, eVar, null, 0, 3, null);
        return eVar;
    }
}

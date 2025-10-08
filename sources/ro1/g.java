package ro1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.l;
import oh5.n;
import qo1.j;
import qo1.k;

/* loaded from: classes12.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f347623d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(0);
        this.f347623d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f347623d;
        k kVar = new k((so1.k) ((n) hVar.f347630m).getValue());
        l.d(kVar.f338375g, null, null, new j(kVar, null), 3, null);
        m2.j("MicroMsg.MTR.MTRExecutor", "executor started", null);
        h.a(hVar, kVar, null, 1, 1, null);
        return kVar;
    }
}

package n03;

import android.nfc.cardemulation.HostApduService;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class s implements z51.a {

    /* renamed from: a */
    public final /* synthetic */ t f307944a;

    /* renamed from: b */
    public final /* synthetic */ i f307945b;

    public s(t tVar, i iVar) {
        this.f307944a = tVar;
        this.f307945b = iVar;
    }

    @Override // z51.a
    public void a(JSONObject params, HostApduService hostService) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(hostService, "hostService");
    }

    @Override // z51.a
    public void b(JSONObject resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        l lVar = t.f307946r;
        m2.j("LiteAppNFCServiceMgr", "unregister onServiceCallback=" + resp, null);
        if (b.a(resp)) {
            t.a(this.f307944a);
        }
        this.f307945b.a(resp);
    }
}

package n03;

import android.nfc.cardemulation.HostApduService;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class r implements z51.a {

    /* renamed from: a */
    public final /* synthetic */ ic.d f307943a;

    public r(ic.d dVar) {
        this.f307943a = dVar;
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
        m2.j("LiteAppNFCServiceMgr", "requestPermission onServiceCallback=" + resp, null);
        this.f307943a.a(resp, true, false);
    }
}

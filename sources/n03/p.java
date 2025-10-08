package n03;

import android.nfc.cardemulation.HostApduService;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class p implements z51.a {
    @Override // z51.a
    public void a(JSONObject params, HostApduService hostService) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(hostService, "hostService");
    }

    @Override // z51.a
    public void b(JSONObject resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        l lVar = t.f307946r;
        m2.j("LiteAppNFCServiceMgr", "patchRegister resp=" + resp, null);
    }
}

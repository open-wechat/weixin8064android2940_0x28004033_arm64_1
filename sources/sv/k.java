package sv;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class k implements xj.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ xj.j f359286a;

    public k(xj.j jVar) {
        this.f359286a = jVar;
    }

    @Override // xj.j
    public void a(boolean z16, String err_msg, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(err_msg, "err_msg");
        m2.j("MircoMsg.BizPublishImageExternalService", "hookPublishCallback, success: " + z16 + ", err_msg: " + err_msg + ", extraInfo: " + jSONObject, null);
        if (z16) {
            return;
        }
        this.f359286a.a(z16, err_msg, null);
    }
}

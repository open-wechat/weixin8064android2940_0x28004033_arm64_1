package eu0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import xj.j;

/* loaded from: classes.dex */
public final class f implements j {
    @Override // xj.j
    public void a(boolean z16, String err_msg, JSONObject jSONObject) {
        o.g(err_msg, "err_msg");
        m2.j("MicroMsg.BizProfileCardFragment", "openPublish success: " + z16 + ", err_msg: " + err_msg, null);
    }
}

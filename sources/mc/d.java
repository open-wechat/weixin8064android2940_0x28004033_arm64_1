package mc;

import com.tencent.kinda.framework.module.impl.NetworkServiceImpl;
import com.tencent.liteapp.framework.dynamic_module.model.WXPLiteAppNetworkResponse;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final NetworkServiceImpl f303822a = new NetworkServiceImpl();

    public final void a(JSONObject config, ByteBuffer data, a callback) {
        o.g(config, "config");
        o.g(data, "data");
        o.g(callback, "callback");
        try {
            m2.j("MicroMsg.WXPLiteAppNetworkService", "request cgi - config size: %d data size: %d", Integer.valueOf(config.length()), Integer.valueOf(data.capacity()));
            e eVar = new e(config, data);
            eVar.f303831i = new c(eVar, this, callback);
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(eVar.f303823a);
            objArr[1] = eVar.f303824b;
            byte[] bArr = eVar.f303830h;
            objArr[2] = bArr != null ? Integer.valueOf(bArr.length) : null;
            m2.j("MicroMsg.WXPLiteAppNetworkService", "start invoke cgi - cgiId: %d cgiUrl: %s dataSize: %d", objArr);
            this.f303822a.invoke(eVar, null);
        } catch (IllegalArgumentException e16) {
            String message = e16.getMessage();
            if (message == null) {
                message = e16.toString();
            }
            m2.e("MicroMsg.WXPLiteAppNetworkService", "invoke argument error, message: %s", message);
            callback.onResp(new WXPLiteAppNetworkResponse(-2, message, null));
        } catch (JSONException e17) {
            String message2 = e17.getMessage();
            if (message2 == null) {
                message2 = e17.toString();
            }
            m2.e("MicroMsg.WXPLiteAppNetworkService", "invoke argument error, message: %s", message2);
            callback.onResp(new WXPLiteAppNetworkResponse(-2, message2, null));
        } catch (Exception e18) {
            String message3 = e18.getMessage();
            if (message3 == null) {
                message3 = e18.toString();
            }
            m2.e("MicroMsg.WXPLiteAppNetworkService", "invoke system error, message: %s", message3);
            callback.onResp(new WXPLiteAppNetworkResponse(-1, message3, null));
        }
    }
}

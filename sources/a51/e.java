package a51;

import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class e extends d {
    public static final int CTRL_INDEX = 1152;
    public static final String NAME = "openCustomerServiceChatForFakeNative";

    /* renamed from: g, reason: collision with root package name */
    public final boolean f1219g = true;

    @Override // a51.d
    public void C(OpenIMKefuStartConversationRequest request) {
        o.g(request, "request");
        request.f68088g = true;
    }

    @Override // a51.d
    public boolean D() {
        return this.f1219g;
    }

    @Override // a51.d
    public String G(l lVar, JSONObject extInfo, JSONObject data) {
        o.g(extInfo, "extInfo");
        o.g(data, "data");
        String strOptString = extInfo.optString("entity", super.G(lVar, extInfo, data));
        o.f(strOptString, "optString(...)");
        return strOptString;
    }
}

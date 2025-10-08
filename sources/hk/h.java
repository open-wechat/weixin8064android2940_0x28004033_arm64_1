package hk;

import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h extends q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f262320d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f262321e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, k kVar) {
        super(3);
        this.f262320d = str;
        this.f262321e = kVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String errorMsg = (String) obj3;
        o.g(errorMsg, "errorMsg");
        JSONObject jSONObject = new JSONObject();
        String str = this.f262320d;
        if (iIntValue2 == 0 && iIntValue == 0) {
            jSONObject.put("result", true);
            jSONObject.put("errMsg", errorMsg);
            jSONObject.put(TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY, str);
        } else {
            jSONObject.put("result", false);
            jSONObject.put("errMsg", errorMsg);
            jSONObject.put(TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY, str);
        }
        m2.j("MicroMsg.LiteAppJsApiFavoriteAction", "[handleDeleteFavorite] errType = " + iIntValue2 + ", errCode = " + iIntValue + ", errMsg = " + errorMsg + ", identifier = " + str + ", return json = " + jSONObject, null);
        this.f262321e.f134947f.d(jSONObject, false);
        return f0.f319900a;
    }
}

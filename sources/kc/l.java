package kc;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class l implements UseCaseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f288302a;

    public l(di5.p pVar) {
        this.f288302a = pVar;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData data) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MicroMsg.WeixinPayService.openBioSettingImpl", "callback from openBioSettingImpl", null);
        JSONObject jSONObject = new JSONObject();
        boolean bool = data.getBool("result");
        String string = data.getString("token");
        jSONObject.putOpt("result", Boolean.valueOf(bool));
        jSONObject.putOpt("token", string);
        this.f288302a.invoke(c.i(d.f288290a, jSONObject, null, 2, null), Boolean.FALSE);
    }
}

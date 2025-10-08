package kc;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class s implements UseCaseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f288311a;

    public s(di5.p pVar) {
        this.f288311a = pVar;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public final void call(ITransmitKvData iTransmitKvData) {
        String json = iTransmitKvData.toJson();
        try {
            this.f288311a.invoke(c.i(d.f288290a, new JSONObject(json), null, 2, null), Boolean.TRUE);
        } catch (Exception unused) {
            m2.e("MicroMsg.WeixinPayService.StartKindaUseCaseImpl", "startUseCase json parse failed: %s", json);
        }
    }
}

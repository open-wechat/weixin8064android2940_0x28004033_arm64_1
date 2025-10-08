package kc;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.VoidITransmitKvDataCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class u extends VoidITransmitKvDataCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f288313a;

    public u(di5.p pVar) {
        this.f288313a = pVar;
    }

    @Override // com.tencent.kinda.gen.VoidITransmitKvDataCallback
    public void call(ITransmitKvData iTransmitKvData) {
        m2.j("MicroMsg.WeixinPayService.StartNativeUseCaseImpl", "quit callback", null);
        this.f288313a.invoke(c.i(d.f288290a, null, null, 3, null), Boolean.FALSE);
    }
}

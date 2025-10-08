package ey2;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayProxyUI;

/* loaded from: classes4.dex */
public class h1 implements UseCaseCallback {

    /* renamed from: a */
    public final /* synthetic */ HoneyPayProxyUI f224541a;

    public h1(HoneyPayProxyUI honeyPayProxyUI) {
        this.f224541a = honeyPayProxyUI;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        this.f224541a.finish();
    }
}

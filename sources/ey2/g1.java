package ey2;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayProxyUI;

/* loaded from: classes4.dex */
public class g1 implements UseCaseCallback {

    /* renamed from: a */
    public final /* synthetic */ HoneyPayProxyUI f224538a;

    public g1(HoneyPayProxyUI honeyPayProxyUI) {
        this.f224538a = honeyPayProxyUI;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        this.f224538a.finish();
    }
}

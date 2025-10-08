package ey2;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardManagerUI;

/* loaded from: classes4.dex */
public class h implements UseCaseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HoneyPayCardManagerUI f224539a;

    public h(HoneyPayCardManagerUI honeyPayCardManagerUI) {
        this.f224539a = honeyPayCardManagerUI;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        this.f224539a.finish();
    }
}

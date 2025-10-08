package pd0;

import android.app.Activity;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.VoidITransmitKvDataCallback;
import com.tencent.mm.framework.app.modal.DCEPHandler$startDCEPPay$observer$1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f326617d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f326618e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DCEPHandler$startDCEPPay$observer$1 f326619f;

    public b(String str, Activity activity, DCEPHandler$startDCEPPay$observer$1 dCEPHandler$startDCEPPay$observer$1) {
        this.f326617d = str;
        this.f326618e = activity;
        this.f326619f = dCEPHandler$startDCEPPay$observer$1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoidITransmitKvDataCallback voidITransmitKvDataCallback = (VoidITransmitKvDataCallback) c.f326620a.remove(this.f326617d);
        if (voidITransmitKvDataCallback != null) {
            m2.j("MicroMsg.DCEPHandler", "callback from resume", null);
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putString("procSts", "0001");
            iTransmitKvDataCreate.putInt("ret_scene", 2);
            voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
            Activity activity = this.f326618e;
            o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            ((MMFragmentActivity) activity).getLifecycle().c(this.f326619f);
        }
    }
}

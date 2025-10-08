package pd0;

import android.content.Intent;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.VoidITransmitKvDataCallback;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.v9;

/* loaded from: classes9.dex */
public final class a implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f326616d;

    public a(String str) {
        this.f326616d = str;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.DCEPHandler", "mmSetOnActivityResultCallback: " + i16 + ", " + i17 + ", " + intent, null);
        VoidITransmitKvDataCallback voidITransmitKvDataCallback = (VoidITransmitKvDataCallback) c.f326620a.remove(this.f326616d);
        if (voidITransmitKvDataCallback != null) {
            m2.j("MicroMsg.DCEPHandler", "callback from activity result", null);
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putString("procSts", "0001");
            iTransmitKvDataCreate.putInt("ret_scene", 2);
            voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
        }
    }
}

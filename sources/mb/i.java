package mb;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;

/* loaded from: classes9.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public d f303735a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f303736b = new j(this);

    public final void a(int i16) {
        Handler handler = this.f303736b;
        Message messageObtainMessage = handler.obtainMessage(100);
        Bundle bundle = new Bundle();
        bundle.putInt(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, i16);
        messageObtainMessage.setData(bundle);
        handler.sendMessage(messageObtainMessage);
    }
}

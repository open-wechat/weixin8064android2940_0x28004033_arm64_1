package b0;

import android.os.Bundle;
import android.os.Handler;
import android.support.v4.os.ResultReceiver;

/* loaded from: classes11.dex */
public class e extends b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ResultReceiver f10510e;

    public e(ResultReceiver resultReceiver) {
        this.f10510e = resultReceiver;
    }

    @Override // b0.c
    public void q5(int i16, Bundle bundle) {
        ResultReceiver resultReceiver = this.f10510e;
        Handler handler = resultReceiver.f4863e;
        if (handler != null) {
            handler.post(new f(resultReceiver, i16, bundle));
        } else {
            resultReceiver.a(i16, bundle);
        }
    }
}

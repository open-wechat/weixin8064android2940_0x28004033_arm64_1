package b0;

import android.os.Bundle;
import android.support.v4.os.ResultReceiver;

/* loaded from: classes11.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final int f10511d;

    /* renamed from: e */
    public final Bundle f10512e;

    /* renamed from: f */
    public final /* synthetic */ ResultReceiver f10513f;

    public f(ResultReceiver resultReceiver, int i16, Bundle bundle) {
        this.f10513f = resultReceiver;
        this.f10511d = i16;
        this.f10512e = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f10513f.a(this.f10511d, this.f10512e);
    }
}

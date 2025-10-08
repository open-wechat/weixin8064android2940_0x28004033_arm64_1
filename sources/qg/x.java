package qg;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes11.dex */
public class x extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f336691a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, Looper looper) {
        super(looper);
        this.f336691a = yVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Object obj = message.obj;
        if (obj instanceof Bundle) {
            Bundle bundle = (Bundle) obj;
            synchronized (this.f336691a.f336694c) {
                Bundle[] bundleArr = this.f336691a.f336694c;
                bundleArr[0] = bundle;
                bundleArr.notifyAll();
            }
        }
    }
}

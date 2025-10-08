package android.support.v4.media;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;

/* loaded from: classes11.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final Messenger f4789a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f4790b;

    public k(IBinder iBinder, Bundle bundle) {
        this.f4789a = new Messenger(iBinder);
        this.f4790b = bundle;
    }

    public final void a(int i16, Bundle bundle, Messenger messenger) throws RemoteException {
        Message messageObtain = Message.obtain();
        messageObtain.what = i16;
        messageObtain.arg1 = 1;
        messageObtain.setData(bundle);
        messageObtain.replyTo = messenger;
        this.f4789a.send(messageObtain);
    }
}

package v4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class m0 implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final Messenger f378167a;

    public m0(Messenger messenger) {
        this.f378167a = messenger;
    }

    public IBinder a() {
        return this.f378167a.getBinder();
    }

    public void b(String str, List list, Bundle bundle, Bundle bundle2) throws RemoteException {
        Bundle bundle3 = new Bundle();
        bundle3.putString("data_media_item_id", str);
        bundle3.putBundle("data_options", bundle);
        bundle3.putBundle("data_notify_children_changed_options", bundle2);
        if (list != null) {
            bundle3.putParcelableArrayList("data_media_item_list", list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
        }
        c(3, bundle3);
    }

    public final void c(int i16, Bundle bundle) throws RemoteException {
        Message messageObtain = Message.obtain();
        messageObtain.what = i16;
        messageObtain.arg1 = 2;
        messageObtain.setData(bundle);
        this.f378167a.send(messageObtain);
    }
}

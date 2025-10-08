package android.support.v4.media;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.support.v4.media.session.y;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public class a extends Handler {

    /* renamed from: a */
    public final WeakReference f4776a;

    /* renamed from: b */
    public WeakReference f4777b;

    public a(i iVar) {
        this.f4776a = new WeakReference(iVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Handler
    public void handleMessage(Message message) {
        WeakReference weakReference = this.f4777b;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        WeakReference weakReference2 = this.f4776a;
        if (weakReference2.get() == null) {
            return;
        }
        Bundle data = message.getData();
        y.a(data);
        i iVar = (i) weakReference2.get();
        Messenger messenger = (Messenger) this.f4777b.get();
        try {
            int i16 = message.what;
            if (i16 == 1) {
                y.a(data.getBundle("data_root_hints"));
                data.getString("data_media_item_id");
                iVar.getClass();
                message = message;
            } else if (i16 == 2) {
                iVar.getClass();
                message = message;
            } else if (i16 != 3) {
                message.toString();
                message = message;
            } else {
                y.a(data.getBundle("data_options"));
                y.a(data.getBundle("data_notify_children_changed_options"));
                String string = data.getString("data_media_item_id");
                data.getParcelableArrayList("data_media_item_list");
                f fVar = (f) iVar;
                if (fVar.f4787g != messenger) {
                    message = message;
                } else {
                    s.e.a(fVar.f4785e.getOrDefault(string, null));
                    message = l.f4791b;
                }
            }
        } catch (BadParcelableException unused) {
            if (message.what == 1) {
                iVar.getClass();
            }
        }
    }
}

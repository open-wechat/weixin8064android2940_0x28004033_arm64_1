package v4;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import androidx.media.MediaBrowserServiceCompat;

/* loaded from: classes11.dex */
public final class n0 extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final k0 f378175a;

    public n0(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        this.f378175a = new k0(mediaBrowserServiceCompat);
    }

    public void a(Runnable runnable) {
        if (Thread.currentThread() == getLooper().getThread()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Bundle data = message.getData();
        int i16 = message.what;
        k0 k0Var = this.f378175a;
        switch (i16) {
            case 1:
                Bundle bundle = data.getBundle("data_root_hints");
                android.support.v4.media.session.y.a(bundle);
                String string = data.getString("data_package_name");
                int i17 = data.getInt("data_calling_pid");
                int i18 = data.getInt("data_calling_uid");
                m0 m0Var = new m0(message.replyTo);
                MediaBrowserServiceCompat mediaBrowserServiceCompat = k0Var.f378163a;
                boolean z16 = false;
                if (string == null) {
                    mediaBrowserServiceCompat.getClass();
                } else {
                    String[] packagesForUid = mediaBrowserServiceCompat.getPackageManager().getPackagesForUid(i18);
                    int length = packagesForUid.length;
                    int i19 = 0;
                    while (true) {
                        if (i19 < length) {
                            if (packagesForUid[i19].equals(string)) {
                                z16 = true;
                            } else {
                                i19++;
                            }
                        }
                    }
                }
                if (z16) {
                    mediaBrowserServiceCompat.f7381h.a(new b0(k0Var, m0Var, string, i17, i18, bundle));
                    return;
                }
                throw new IllegalArgumentException("Package/uid mismatch: uid=" + i18 + " package=" + string);
            case 2:
                k0Var.f378163a.f7381h.a(new c0(k0Var, new m0(message.replyTo)));
                return;
            case 3:
                Bundle bundle2 = data.getBundle("data_options");
                android.support.v4.media.session.y.a(bundle2);
                k0Var.f378163a.f7381h.a(new d0(k0Var, new m0(message.replyTo), data.getString("data_media_item_id"), c4.e.a(data, "data_callback_token"), bundle2));
                return;
            case 4:
                k0Var.f378163a.f7381h.a(new e0(k0Var, new m0(message.replyTo), data.getString("data_media_item_id"), c4.e.a(data, "data_callback_token")));
                return;
            case 5:
                String string2 = data.getString("data_media_item_id");
                ResultReceiver resultReceiver = (ResultReceiver) data.getParcelable("data_result_receiver");
                m0 m0Var2 = new m0(message.replyTo);
                k0Var.getClass();
                if (TextUtils.isEmpty(string2) || resultReceiver == null) {
                    return;
                }
                k0Var.f378163a.f7381h.a(new f0(k0Var, m0Var2, string2, resultReceiver));
                return;
            case 6:
                Bundle bundle3 = data.getBundle("data_root_hints");
                android.support.v4.media.session.y.a(bundle3);
                k0Var.f378163a.f7381h.a(new g0(k0Var, new m0(message.replyTo), data.getInt("data_calling_uid"), data.getString("data_package_name"), data.getInt("data_calling_pid"), bundle3));
                return;
            case 7:
                k0Var.f378163a.f7381h.a(new h0(k0Var, new m0(message.replyTo)));
                return;
            case 8:
                Bundle bundle4 = data.getBundle("data_search_extras");
                android.support.v4.media.session.y.a(bundle4);
                String string3 = data.getString("data_search_query");
                ResultReceiver resultReceiver2 = (ResultReceiver) data.getParcelable("data_result_receiver");
                m0 m0Var3 = new m0(message.replyTo);
                k0Var.getClass();
                if (TextUtils.isEmpty(string3) || resultReceiver2 == null) {
                    return;
                }
                k0Var.f378163a.f7381h.a(new i0(k0Var, m0Var3, string3, bundle4, resultReceiver2));
                return;
            case 9:
                Bundle bundle5 = data.getBundle("data_custom_action_extras");
                android.support.v4.media.session.y.a(bundle5);
                String string4 = data.getString("data_custom_action");
                ResultReceiver resultReceiver3 = (ResultReceiver) data.getParcelable("data_result_receiver");
                m0 m0Var4 = new m0(message.replyTo);
                k0Var.getClass();
                if (TextUtils.isEmpty(string4) || resultReceiver3 == null) {
                    return;
                }
                k0Var.f378163a.f7381h.a(new j0(k0Var, m0Var4, string4, bundle5, resultReceiver3));
                return;
            default:
                message.toString();
                return;
        }
    }

    @Override // android.os.Handler
    public boolean sendMessageAtTime(Message message, long j16) {
        Bundle data = message.getData();
        data.setClassLoader(android.support.v4.media.l.class.getClassLoader());
        data.putInt("data_calling_uid", Binder.getCallingUid());
        int callingPid = Binder.getCallingPid();
        if (callingPid > 0) {
            data.putInt("data_calling_pid", callingPid);
        } else if (!data.containsKey("data_calling_pid")) {
            data.putInt("data_calling_pid", -1);
        }
        return super.sendMessageAtTime(message, j16);
    }
}

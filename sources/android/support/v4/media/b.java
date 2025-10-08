package android.support.v4.media;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.view.KeyEvent;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class b extends MediaBrowser.ConnectionCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f4778a;

    public b(d dVar) {
        this.f4778a = dVar;
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public void onConnected() {
        d dVar = this.f4778a;
        c cVar = dVar.f4780b;
        if (cVar != null) {
            f fVar = (f) cVar;
            MediaBrowser mediaBrowser = fVar.f4782b;
            try {
                Bundle extras = mediaBrowser.getExtras();
                if (extras != null) {
                    extras.getInt("extra_service_version", 0);
                    IBinder iBinderA = c4.e.a(extras, "extra_messenger");
                    if (iBinderA != null) {
                        fVar.f4786f = new k(iBinderA, fVar.f4783c);
                        a aVar = fVar.f4784d;
                        Messenger messenger = new Messenger(aVar);
                        fVar.f4787g = messenger;
                        aVar.getClass();
                        aVar.f4777b = new WeakReference(messenger);
                        try {
                            k kVar = fVar.f4786f;
                            Context context = fVar.f4781a;
                            Messenger messenger2 = fVar.f4787g;
                            kVar.getClass();
                            Bundle bundle = new Bundle();
                            bundle.putString("data_package_name", context.getPackageName());
                            bundle.putInt("data_calling_pid", Process.myPid());
                            bundle.putBundle("data_root_hints", kVar.f4790b);
                            kVar.a(6, bundle, messenger2);
                        } catch (RemoteException unused) {
                        }
                    }
                    android.support.v4.media.session.f fVarC = android.support.v4.media.session.e.c(c4.e.a(extras, "extra_session_binder"));
                    if (fVarC != null) {
                        MediaSession.Token sessionToken = mediaBrowser.getSessionToken();
                        fVar.f4788h = sessionToken != null ? new MediaSessionCompat$Token(sessionToken, fVarC, null) : null;
                    }
                }
            } catch (IllegalStateException unused2) {
            }
        }
        x4.a aVar2 = (x4.a) dVar;
        f fVar2 = (f) aVar2.f419961f.f4792a;
        if (fVar2.f4788h == null) {
            MediaSession.Token sessionToken2 = fVar2.f4782b.getSessionToken();
            fVar2.f4788h = sessionToken2 != null ? new MediaSessionCompat$Token(sessionToken2, null, null) : null;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = fVar2.f4788h;
        new ConcurrentHashMap();
        if (mediaSessionCompat$Token == null) {
            throw new IllegalArgumentException("sessionToken must not be null");
        }
        android.support.v4.media.session.j jVar = new android.support.v4.media.session.j(aVar2.f419958c, mediaSessionCompat$Token);
        KeyEvent keyEvent = (KeyEvent) aVar2.f419959d.getParcelableExtra("android.intent.extra.KEY_EVENT");
        if (keyEvent == null) {
            throw new IllegalArgumentException("KeyEvent may not be null");
        }
        jVar.f4836a.dispatchMediaButtonEvent(keyEvent);
        aVar2.a();
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public void onConnectionFailed() {
        d dVar = this.f4778a;
        c cVar = dVar.f4780b;
        if (cVar != null) {
            cVar.getClass();
        }
        ((x4.a) dVar).a();
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public void onConnectionSuspended() {
        d dVar = this.f4778a;
        c cVar = dVar.f4780b;
        if (cVar != null) {
            f fVar = (f) cVar;
            fVar.f4786f = null;
            fVar.f4787g = null;
            fVar.f4788h = null;
            a aVar = fVar.f4784d;
            aVar.getClass();
            aVar.f4777b = new WeakReference(null);
        }
        ((x4.a) dVar).a();
    }
}

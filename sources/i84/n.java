package i84;

import android.media.browse.MediaBrowser;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class n extends MediaBrowser.ConnectionCallback {
    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public void onConnected() {
        MediaSession.Token sessionToken;
        q.f268361c = false;
        MediaBrowser mediaBrowser = q.f268359a;
        if (mediaBrowser == null || (sessionToken = mediaBrowser.getSessionToken()) == null) {
            return;
        }
        q.f268360b = new MediaController(a3.f181960a, sessionToken);
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public void onConnectionFailed() {
        q.f268361c = false;
        m2.j("MicroMsg.TingPlayAppSessionController", "onConnectionFailed", null);
        zs4.b.g(o.f268357d);
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public void onConnectionSuspended() {
        super.onConnectionSuspended();
        m2.j("MicroMsg.TingPlayAppSessionController", "onConnectionSuspended", null);
    }
}

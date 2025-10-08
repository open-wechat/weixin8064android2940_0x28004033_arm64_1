package l84;

import android.media.browse.MediaBrowser;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class y extends MediaBrowser.ConnectionCallback {
    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public void onConnected() {
        MediaSession.Token sessionToken;
        b0.f296689d = false;
        MediaBrowser mediaBrowser = b0.f296687b;
        if (mediaBrowser == null || (sessionToken = mediaBrowser.getSessionToken()) == null) {
            return;
        }
        b0.f296688c = new MediaController(a3.f181960a, sessionToken);
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public void onConnectionFailed() {
        b0.f296689d = false;
        m2.j("MicroMsg.TingPlayAppSessionController", "onConnectionFailed", null);
        b0.f296686a.a();
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public void onConnectionSuspended() {
        super.onConnectionSuspended();
        b0 b0Var = b0.f296686a;
        m2.j("MicroMsg.TingPlayAppSessionController", "onConnectionSuspended", null);
    }
}

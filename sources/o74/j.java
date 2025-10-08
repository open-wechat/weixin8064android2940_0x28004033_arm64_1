package o74;

import android.media.browse.MediaBrowser;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import b94.e2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import f74.v4;
import vj.ka;

/* loaded from: classes9.dex */
public final class j extends MediaBrowser.ConnectionCallback {
    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public void onConnected() {
        MediaSession.Token sessionToken;
        m.f317232c = false;
        MediaBrowser mediaBrowser = m.f317230a;
        if (mediaBrowser == null || (sessionToken = mediaBrowser.getSessionToken()) == null) {
            return;
        }
        m.f317231b = new MediaController(a3.f181960a, sessionToken);
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public void onConnectionFailed() {
        m.f317232c = false;
        m2.j("MicroMsg.TingMediaController", "onConnectionFailed", null);
        e2 e2VarH0 = r.f317237d.h0();
        if ((e2VarH0 != null ? v4.b(e2VarH0) : null) == ka.f383151f) {
            m2.j("MicroMsg.TingMediaController", "dot not do tryConnect for idle now", null);
        } else {
            zs4.b.g(k.f317228d);
        }
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public void onConnectionSuspended() {
        super.onConnectionSuspended();
        m2.j("MicroMsg.TingMediaController", "onConnectionSuspended", null);
    }
}

package v4;

import android.content.Context;
import android.os.Bundle;
import android.os.Messenger;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.MediaSessionCompat$Token;
import androidx.media.MediaBrowserServiceCompat;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public abstract class r extends MediaBrowserService {

    /* renamed from: d */
    public final /* synthetic */ s f378180d;

    public r(s sVar, Context context) {
        this.f378180d = sVar;
        attachBaseContext(context);
    }

    @Override // android.service.media.MediaBrowserService
    public MediaBrowserService.BrowserRoot onGetRoot(String str, int i16, Bundle bundle) {
        Bundle bundle2;
        int i17;
        l lVar;
        android.support.v4.media.session.f fVar;
        android.support.v4.media.session.y.a(bundle);
        Bundle bundle3 = bundle == null ? null : new Bundle(bundle);
        s sVar = this.f378180d;
        MediaBrowserServiceCompat mediaBrowserServiceCompat = sVar.f378187d;
        if (bundle3 == null || bundle3.getInt("extra_client_version", 0) == 0) {
            bundle2 = null;
            i17 = -1;
        } else {
            bundle3.remove("extra_client_version");
            sVar.f378186c = new Messenger(mediaBrowserServiceCompat.f7381h);
            Bundle bundle4 = new Bundle();
            bundle4.putInt("extra_service_version", 2);
            c4.e.b(bundle4, "extra_messenger", sVar.f378186c.getBinder());
            MediaSessionCompat$Token mediaSessionCompat$Token = mediaBrowserServiceCompat.f7382i;
            if (mediaSessionCompat$Token != null) {
                synchronized (mediaSessionCompat$Token.f4798d) {
                    fVar = mediaSessionCompat$Token.f4800f;
                }
                c4.e.b(bundle4, "extra_session_binder", fVar == null ? null : fVar.asBinder());
            } else {
                ((ArrayList) sVar.f378184a).add(bundle4);
            }
            int i18 = bundle3.getInt("extra_calling_pid", -1);
            bundle3.remove("extra_calling_pid");
            i17 = i18;
            bundle2 = bundle4;
        }
        n nVar = new n(sVar.f378187d, str, i17, i16, bundle3, null);
        mediaBrowserServiceCompat.getClass();
        l lVarT = mediaBrowserServiceCompat.T(str, i16, bundle3);
        if (lVarT == null) {
            lVar = null;
        } else {
            if (sVar.f378186c != null) {
                mediaBrowserServiceCompat.f7379f.add(nVar);
            }
            Bundle bundle5 = lVarT.f378165b;
            if (bundle2 == null) {
                bundle2 = bundle5;
            } else if (bundle5 != null) {
                bundle2.putAll(bundle5);
            }
            lVar = new l(lVarT.f378164a, bundle2);
        }
        if (lVar == null) {
            return null;
        }
        return new MediaBrowserService.BrowserRoot(lVar.f378164a, lVar.f378165b);
    }

    @Override // android.service.media.MediaBrowserService
    public void onLoadChildren(String str, MediaBrowserService.Result result) {
        a0 a0Var = new a0(result);
        s sVar = this.f378180d;
        sVar.getClass();
        q qVar = new q(sVar, str, a0Var);
        MediaBrowserServiceCompat mediaBrowserServiceCompat = sVar.f378187d;
        n nVar = mediaBrowserServiceCompat.f7378e;
        mediaBrowserServiceCompat.a0(str, qVar);
    }
}

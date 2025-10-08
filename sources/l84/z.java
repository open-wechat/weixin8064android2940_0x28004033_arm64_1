package l84;

import android.content.ComponentName;
import android.media.browse.MediaBrowser;
import com.tencent.mm.plugin.ting.playapp.basic.now_playing.TingPlayAppMediaBrowserService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes9.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final z f296739d = new z();

    public z() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        MediaBrowser mediaBrowser = b0.f296687b;
        if (!(mediaBrowser != null && mediaBrowser.isConnected()) && !b0.f296689d) {
            b0.f296689d = true;
            b0.f296687b = new MediaBrowser(a3.f181960a, new ComponentName(a3.f181960a, (Class<?>) TingPlayAppMediaBrowserService.class), new y(), null);
            m2.j("MicroMsg.TingPlayAppSessionController", "mainThreadConnect", null);
            MediaBrowser mediaBrowser2 = b0.f296687b;
            if (mediaBrowser2 != null) {
                mediaBrowser2.connect();
            }
        }
        return f0.f319900a;
    }
}

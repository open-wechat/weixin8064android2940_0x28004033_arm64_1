package o74;

import android.content.ComponentName;
import android.media.browse.MediaBrowser;
import com.tencent.mm.plugin.ting.media.TingMediaBrowserService;
import com.tencent.mm.sdk.platformtools.a3;
import oh5.f0;

/* loaded from: classes9.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final k f317228d = new k();

    public k() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        MediaBrowser mediaBrowser = m.f317230a;
        if (!(mediaBrowser != null && mediaBrowser.isConnected()) && !m.f317232c) {
            m.f317232c = true;
            MediaBrowser mediaBrowser2 = new MediaBrowser(a3.f181960a, new ComponentName(a3.f181960a, (Class<?>) TingMediaBrowserService.class), new j(), null);
            m.f317230a = mediaBrowser2;
            mediaBrowser2.connect();
        }
        return f0.f319900a;
    }
}

package i84;

import android.content.ComponentName;
import android.media.browse.MediaBrowser;
import com.tencent.mm.plugin.ting.media.TingMediaBrowserService1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes9.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final o f268357d = new o();

    public o() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        MediaBrowser mediaBrowser = q.f268359a;
        if (!(mediaBrowser != null && mediaBrowser.isConnected()) && !q.f268361c) {
            q.f268361c = true;
            q.f268359a = new MediaBrowser(a3.f181960a, new ComponentName(a3.f181960a, (Class<?>) TingMediaBrowserService1.class), new n(), null);
            m2.j("MicroMsg.TingPlayAppSessionController", "mainThreadConnect", null);
            MediaBrowser mediaBrowser2 = q.f268359a;
            if (mediaBrowser2 != null) {
                mediaBrowser2.connect();
            }
        }
        return f0.f319900a;
    }
}

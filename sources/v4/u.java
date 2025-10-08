package v4;

import androidx.media.MediaBrowserServiceCompat;

/* loaded from: classes11.dex */
public class u extends s {

    /* renamed from: e */
    public final /* synthetic */ MediaBrowserServiceCompat f378189e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        super(mediaBrowserServiceCompat);
        this.f378189e = mediaBrowserServiceCompat;
    }

    @Override // v4.o
    public void onCreate() {
        t tVar = new t(this, this.f378189e);
        this.f378185b = tVar;
        tVar.onCreate();
    }
}

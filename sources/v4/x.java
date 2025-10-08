package v4;

import androidx.media.MediaBrowserServiceCompat;

/* loaded from: classes11.dex */
public class x extends u {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat f378194f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        super(mediaBrowserServiceCompat);
        this.f378194f = mediaBrowserServiceCompat;
    }

    @Override // v4.u, v4.o
    public void onCreate() {
        w wVar = new w(this, this.f378194f);
        this.f378185b = wVar;
        wVar.onCreate();
    }
}

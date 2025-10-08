package android.support.v4.media.session;

import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public abstract class g extends b {

    /* renamed from: e */
    public final WeakReference f4835e;

    public g(h hVar) {
        this.f4835e = new WeakReference(hVar);
    }

    @Override // android.support.v4.media.session.c
    public void sh(PlaybackStateCompat playbackStateCompat) {
        s.e.a(this.f4835e.get());
    }
}

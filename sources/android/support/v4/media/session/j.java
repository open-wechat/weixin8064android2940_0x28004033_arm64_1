package android.support.v4.media.session;

import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.ResultReceiver;
import androidx.versionedparcelable.ParcelImpl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final MediaController f4836a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4837b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final List f4838c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f4839d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final MediaSessionCompat$Token f4840e;

    public j(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        f fVar;
        this.f4840e = mediaSessionCompat$Token;
        MediaController mediaController = new MediaController(context, (MediaSession.Token) mediaSessionCompat$Token.f4799e);
        this.f4836a = mediaController;
        synchronized (mediaSessionCompat$Token.f4798d) {
            fVar = mediaSessionCompat$Token.f4800f;
        }
        if (fVar == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ResultReceiver(this) { // from class: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver

                /* renamed from: d, reason: collision with root package name */
                public final WeakReference f4794d;

                {
                    super(null);
                    this.f4794d = new WeakReference(this);
                }

                @Override // android.os.ResultReceiver
                public void onReceiveResult(int i16, Bundle bundle) {
                    j jVar = (j) this.f4794d.get();
                    if (jVar == null || bundle == null) {
                        return;
                    }
                    synchronized (jVar.f4837b) {
                        MediaSessionCompat$Token mediaSessionCompat$Token2 = jVar.f4840e;
                        f fVarC = e.c(c4.e.a(bundle, "android.support.v4.media.session.EXTRA_BINDER"));
                        synchronized (mediaSessionCompat$Token2.f4798d) {
                            mediaSessionCompat$Token2.f4800f = fVarC;
                        }
                        MediaSessionCompat$Token mediaSessionCompat$Token3 = jVar.f4840e;
                        p5.e eVar = null;
                        try {
                            Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
                            if (bundle2 != null) {
                                bundle2.setClassLoader(p5.b.class.getClassLoader());
                                Parcelable parcelable = bundle2.getParcelable("a");
                                if (!(parcelable instanceof ParcelImpl)) {
                                    throw new IllegalArgumentException("Invalid parcel");
                                }
                                eVar = ((ParcelImpl) parcelable).f8083d;
                            }
                        } catch (RuntimeException unused) {
                        }
                        synchronized (mediaSessionCompat$Token3.f4798d) {
                            mediaSessionCompat$Token3.f4801g = eVar;
                        }
                        jVar.a();
                    }
                }
            });
        }
    }

    public void a() {
        f fVar;
        MediaSessionCompat$Token mediaSessionCompat$Token = this.f4840e;
        synchronized (mediaSessionCompat$Token.f4798d) {
            fVar = mediaSessionCompat$Token.f4800f;
        }
        if (fVar == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.f4838c;
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            arrayList.clear();
            return;
        }
        s.e.a(it.next());
        this.f4839d.put(null, new i(null));
        throw null;
    }
}

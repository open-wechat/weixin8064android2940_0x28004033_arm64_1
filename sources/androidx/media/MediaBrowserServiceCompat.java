package androidx.media;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import t0.b;
import v4.l;
import v4.n;
import v4.n0;
import v4.o;
import v4.p;
import v4.s;
import v4.u;
import v4.x;
import v4.y;
import v4.z;

/* loaded from: classes11.dex */
public abstract class MediaBrowserServiceCompat extends Service {

    /* renamed from: m */
    public static final /* synthetic */ int f7376m = 0;

    /* renamed from: d */
    public o f7377d;

    /* renamed from: e */
    public final n f7378e = new n(this, "android.media.session.MediaController", -1, -1, null, null);

    /* renamed from: f */
    public final ArrayList f7379f = new ArrayList();

    /* renamed from: g */
    public final b f7380g = new b();

    /* renamed from: h */
    public final n0 f7381h = new n0(this);

    /* renamed from: i */
    public MediaSessionCompat$Token f7382i;

    static {
        Log.isLoggable("MBServiceCompat", 3);
    }

    public abstract l T(String str, int i16, Bundle bundle);

    public abstract void a0(String str, z zVar);

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public void g0(MediaSessionCompat$Token mediaSessionCompat$Token) {
        if (mediaSessionCompat$Token == null) {
            throw new IllegalArgumentException("Session token may not be null");
        }
        if (this.f7382i != null) {
            throw new IllegalStateException("The session token has already been set");
        }
        this.f7382i = mediaSessionCompat$Token;
        s sVar = (s) this.f7377d;
        sVar.f378187d.f7381h.a(new p(sVar, mediaSessionCompat$Token));
    }

    public List o(List list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i16 = bundle.getInt("android.media.browse.extra.PAGE", -1);
        int i17 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        if (i16 == -1 && i17 == -1) {
            return list;
        }
        int i18 = i17 * i16;
        int size = i18 + i17;
        if (i16 < 0 || i17 < 1 || i18 >= list.size()) {
            return Collections.emptyList();
        }
        if (size > list.size()) {
            size = list.size();
        }
        return list.subList(i18, size);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return ((s) this.f7377d).f378185b.onBind(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 28) {
            this.f7377d = new y(this);
        } else if (i16 >= 26) {
            this.f7377d = new x(this);
        } else {
            this.f7377d = new u(this);
        }
        this.f7377d.onCreate();
    }
}

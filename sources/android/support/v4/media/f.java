package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Messenger;
import android.os.Process;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* loaded from: classes11.dex */
public abstract class f implements e, i, c {

    /* renamed from: a */
    public final Context f4781a;

    /* renamed from: b */
    public final MediaBrowser f4782b;

    /* renamed from: c */
    public final Bundle f4783c;

    /* renamed from: d */
    public final a f4784d = new a(this);

    /* renamed from: e */
    public final t0.b f4785e = new t0.b();

    /* renamed from: f */
    public k f4786f;

    /* renamed from: g */
    public Messenger f4787g;

    /* renamed from: h */
    public MediaSessionCompat$Token f4788h;

    public f(Context context, ComponentName componentName, d dVar, Bundle bundle) {
        this.f4781a = context;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        this.f4783c = bundle2;
        bundle2.putInt("extra_client_version", 1);
        bundle2.putInt("extra_calling_pid", Process.myPid());
        dVar.f4780b = this;
        this.f4782b = new MediaBrowser(context, componentName, dVar.f4779a, bundle2);
    }
}

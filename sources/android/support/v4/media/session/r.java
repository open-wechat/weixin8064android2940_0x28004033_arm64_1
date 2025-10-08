package android.support.v4.media.session;

import android.app.PendingIntent;
import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.support.v4.media.MediaMetadataCompat;
import v4.o0;

/* loaded from: classes11.dex */
public abstract class r implements p {

    /* renamed from: a */
    public final MediaSession f4849a;

    /* renamed from: b */
    public final MediaSessionCompat$Token f4850b;

    /* renamed from: d */
    public final Bundle f4852d;

    /* renamed from: g */
    public PlaybackStateCompat f4855g;

    /* renamed from: h */
    public MediaMetadataCompat f4856h;

    /* renamed from: i */
    public o f4857i;

    /* renamed from: j */
    public o0 f4858j;

    /* renamed from: c */
    public final Object f4851c = new Object();

    /* renamed from: e */
    public boolean f4853e = false;

    /* renamed from: f */
    public final RemoteCallbackList f4854f = new RemoteCallbackList();

    public r(Context context, String str, p5.e eVar, Bundle bundle) {
        MediaSession mediaSessionE = e(context, str, bundle);
        this.f4849a = mediaSessionE;
        this.f4850b = new MediaSessionCompat$Token(mediaSessionE.getSessionToken(), new q(this), eVar);
        this.f4852d = bundle;
        mediaSessionE.setFlags(3);
    }

    @Override // android.support.v4.media.session.p
    public void a(o oVar, Handler handler) {
        synchronized (this.f4851c) {
            this.f4857i = oVar;
            this.f4849a.setCallback(oVar == null ? null : oVar.f4844b, handler);
            if (oVar != null) {
                oVar.j(this, handler);
            }
        }
    }

    @Override // android.support.v4.media.session.p
    public void b(o0 o0Var) {
        synchronized (this.f4851c) {
            this.f4858j = o0Var;
        }
    }

    @Override // android.support.v4.media.session.p
    public MediaSessionCompat$Token c() {
        return this.f4850b;
    }

    @Override // android.support.v4.media.session.p
    public o0 d() {
        o0 o0Var;
        synchronized (this.f4851c) {
            o0Var = this.f4858j;
        }
        return o0Var;
    }

    public MediaSession e(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public void f(PendingIntent pendingIntent) {
        this.f4849a.setMediaButtonReceiver(pendingIntent);
    }

    @Override // android.support.v4.media.session.p
    public o getCallback() {
        o oVar;
        synchronized (this.f4851c) {
            oVar = this.f4857i;
        }
        return oVar;
    }

    @Override // android.support.v4.media.session.p
    public String getCallingPackage() {
        MediaSession mediaSession = this.f4849a;
        try {
            return (String) mediaSession.getClass().getMethod("getCallingPackage", new Class[0]).invoke(mediaSession, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.support.v4.media.session.p
    public PlaybackStateCompat r() {
        return this.f4855g;
    }
}

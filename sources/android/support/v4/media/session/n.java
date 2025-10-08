package android.support.v4.media.session;

import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import androidx.versionedparcelable.ParcelImpl;
import v4.o0;

/* loaded from: classes11.dex */
public class n extends MediaSession.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f4842a;

    public n(o oVar) {
        this.f4842a = oVar;
    }

    public final r a() {
        r rVar;
        synchronized (this.f4842a.f4843a) {
            rVar = (r) this.f4842a.f4846d.get();
        }
        if (rVar == null || this.f4842a != rVar.getCallback()) {
            return null;
        }
        return rVar;
    }

    public final void b(p pVar) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        String callingPackage = pVar.getCallingPackage();
        if (TextUtils.isEmpty(callingPackage)) {
            callingPackage = "android.media.session.MediaController";
        }
        pVar.b(new o0(callingPackage, -1, -1));
    }

    @Override // android.media.session.MediaSession.Callback
    public void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        f fVar;
        p5.e eVar;
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        y.a(bundle);
        b(rVarA);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                Bundle bundle2 = new Bundle();
                MediaSessionCompat$Token mediaSessionCompat$Token = rVarA.f4850b;
                synchronized (mediaSessionCompat$Token.f4798d) {
                    fVar = mediaSessionCompat$Token.f4800f;
                }
                c4.e.b(bundle2, "android.support.v4.media.session.EXTRA_BINDER", fVar == null ? null : fVar.asBinder());
                synchronized (mediaSessionCompat$Token.f4798d) {
                    eVar = mediaSessionCompat$Token.f4801g;
                }
                if (eVar != null) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putParcelable("a", new ParcelImpl(eVar));
                    bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                }
                resultReceiver.send(0, bundle2);
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                o oVar = this.f4842a;
                oVar.getClass();
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                o oVar2 = this.f4842a;
                bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX");
                oVar2.getClass();
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                o oVar3 = this.f4842a;
                oVar3.getClass();
            } else if (!str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                this.f4842a.getClass();
            }
        } catch (BadParcelableException unused) {
        }
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onCustomAction(String str, Bundle bundle) {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        y.a(bundle);
        b(rVarA);
        try {
            boolean zEquals = str.equals("android.support.v4.media.session.action.PLAY_FROM_URI");
            o oVar = this.f4842a;
            if (zEquals) {
                y.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                oVar.getClass();
            } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                oVar.getClass();
            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                y.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                oVar.getClass();
            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                y.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                oVar.getClass();
            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                y.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                oVar.getClass();
            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                oVar.getClass();
            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE");
                oVar.getClass();
            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE");
                oVar.getClass();
            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                y.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                oVar.getClass();
            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                oVar.getClass();
            } else {
                oVar.getClass();
            }
        } catch (BadParcelableException unused) {
        }
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onFastForward() {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        b(rVarA);
        this.f4842a.getClass();
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public boolean onMediaButtonEvent(Intent intent) {
        r rVarA = a();
        if (rVarA == null) {
            return false;
        }
        b(rVarA);
        boolean zB = this.f4842a.b(intent);
        rVarA.b(null);
        return zB || super.onMediaButtonEvent(intent);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onPause() {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        b(rVarA);
        this.f4842a.c();
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onPlay() {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        b(rVarA);
        this.f4842a.d();
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onPlayFromMediaId(String str, Bundle bundle) {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        y.a(bundle);
        b(rVarA);
        this.f4842a.e(str, bundle);
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onPlayFromSearch(String str, Bundle bundle) {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        y.a(bundle);
        b(rVarA);
        this.f4842a.getClass();
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onPlayFromUri(Uri uri, Bundle bundle) {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        y.a(bundle);
        b(rVarA);
        this.f4842a.getClass();
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onPrepare() {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        b(rVarA);
        this.f4842a.getClass();
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onPrepareFromMediaId(String str, Bundle bundle) {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        y.a(bundle);
        b(rVarA);
        this.f4842a.getClass();
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onPrepareFromSearch(String str, Bundle bundle) {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        y.a(bundle);
        b(rVarA);
        this.f4842a.getClass();
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onPrepareFromUri(Uri uri, Bundle bundle) {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        y.a(bundle);
        b(rVarA);
        this.f4842a.getClass();
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onRewind() {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        b(rVarA);
        this.f4842a.getClass();
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onSeekTo(long j16) {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        b(rVarA);
        this.f4842a.f(j16);
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onSetPlaybackSpeed(float f16) {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        b(rVarA);
        this.f4842a.getClass();
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onSetRating(Rating rating) {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        b(rVarA);
        RatingCompat.a(rating);
        this.f4842a.getClass();
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onSkipToNext() {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        b(rVarA);
        this.f4842a.g();
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onSkipToPrevious() {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        b(rVarA);
        this.f4842a.h();
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onSkipToQueueItem(long j16) {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        b(rVarA);
        this.f4842a.getClass();
        rVarA.b(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public void onStop() {
        r rVarA = a();
        if (rVarA == null) {
            return;
        }
        b(rVarA);
        this.f4842a.i();
        rVarA.b(null);
    }
}

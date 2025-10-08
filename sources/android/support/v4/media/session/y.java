package android.support.v4.media.session;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.TypedValue;
import androidx.media.session.MediaButtonReceiver;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class y {

    /* renamed from: c */
    public static int f4859c;

    /* renamed from: a */
    public final p f4860a;

    /* renamed from: b */
    public final ArrayList f4861b = new ArrayList();

    public y(Context context, String str) {
        ComponentName componentName;
        PendingIntent broadcast;
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("tag must not be null or empty");
        }
        int i16 = MediaButtonReceiver.f7383a;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers.size() == 1) {
            ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
            componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
        } else {
            listQueryBroadcastReceivers.size();
            componentName = null;
        }
        if (componentName != null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            broadcast = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? TPMediaCodecProfileLevel.HEVCHighTierLevel62 : 0);
        } else {
            broadcast = null;
        }
        int i17 = Build.VERSION.SDK_INT;
        if (i17 >= 29) {
            this.f4860a = new u(context, str, null, null);
        } else if (i17 >= 28) {
            this.f4860a = new t(context, str, null, null);
        } else {
            this.f4860a = new s(context, str, null, null);
        }
        f(new l(this), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
        ((r) this.f4860a).f(broadcast);
        new ConcurrentHashMap();
        MediaSessionCompat$Token mediaSessionCompat$TokenB = b();
        if (i17 >= 29) {
            new k(context, mediaSessionCompat$TokenB);
        } else {
            new j(context, mediaSessionCompat$TokenB);
        }
        if (f4859c == 0) {
            f4859c = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static void a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(y.class.getClassLoader());
        }
    }

    public static PlaybackStateCompat c(PlaybackStateCompat playbackStateCompat, MediaMetadataCompat mediaMetadataCompat) {
        int i16;
        if (playbackStateCompat != null) {
            long j16 = playbackStateCompat.f4808e;
            long j17 = -1;
            if (j16 != -1 && ((i16 = playbackStateCompat.f4807d) == 3 || i16 == 4 || i16 == 5)) {
                if (playbackStateCompat.f4814n > 0) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long j18 = ((long) (playbackStateCompat.f4810g * (jElapsedRealtime - r6))) + j16;
                    if (mediaMetadataCompat != null) {
                        Bundle bundle = mediaMetadataCompat.f4771d;
                        if (bundle.containsKey("android.media.metadata.DURATION")) {
                            j17 = bundle.getLong("android.media.metadata.DURATION", 0L);
                        }
                    }
                    long j19 = (j17 < 0 || j18 <= j17) ? j18 < 0 ? 0L : j18 : j17;
                    ArrayList arrayList = new ArrayList();
                    long j26 = playbackStateCompat.f4809f;
                    long j27 = playbackStateCompat.f4811h;
                    int i17 = playbackStateCompat.f4812i;
                    CharSequence charSequence = playbackStateCompat.f4813m;
                    List list = playbackStateCompat.f4815o;
                    if (list != null) {
                        arrayList.addAll(list);
                    }
                    return new PlaybackStateCompat(playbackStateCompat.f4807d, j19, j26, playbackStateCompat.f4810g, j27, i17, charSequence, jElapsedRealtime, arrayList, playbackStateCompat.f4816p, playbackStateCompat.f4817q);
                }
            }
        }
        return playbackStateCompat;
    }

    public MediaSessionCompat$Token b() {
        return this.f4860a.c();
    }

    public void d() throws NoSuchFieldException, SecurityException {
        r rVar = (r) this.f4860a;
        rVar.f4853e = true;
        rVar.f4854f.kill();
        int i16 = Build.VERSION.SDK_INT;
        MediaSession mediaSession = rVar.f4849a;
        if (i16 == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception unused) {
            }
        }
        mediaSession.setCallback(null);
        mediaSession.release();
    }

    public void e(boolean z16) {
        ((r) this.f4860a).f4849a.setActive(z16);
        Iterator it = this.f4861b.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
    }

    public void f(o oVar, Handler handler) {
        p pVar = this.f4860a;
        if (oVar == null) {
            pVar.a(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        pVar.a(oVar, handler);
    }

    public void g(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        r rVar = (r) this.f4860a;
        rVar.f4856h = mediaMetadataCompat;
        if (mediaMetadataCompat == null) {
            mediaMetadata = null;
        } else {
            if (mediaMetadataCompat.f4772e == null) {
                Parcel parcelObtain = Parcel.obtain();
                mediaMetadataCompat.writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                mediaMetadataCompat.f4772e = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(parcelObtain);
                parcelObtain.recycle();
            }
            mediaMetadata = mediaMetadataCompat.f4772e;
        }
        rVar.f4849a.setMetadata(mediaMetadata);
    }

    public void h(PlaybackStateCompat playbackStateCompat) {
        PlaybackState playbackState;
        r rVar = (r) this.f4860a;
        rVar.f4855g = playbackStateCompat;
        synchronized (rVar.f4851c) {
            int iBeginBroadcast = rVar.f4854f.beginBroadcast();
            while (true) {
                iBeginBroadcast--;
                if (iBeginBroadcast < 0) {
                    break;
                } else {
                    try {
                        ((c) rVar.f4854f.getBroadcastItem(iBeginBroadcast)).sh(playbackStateCompat);
                    } catch (RemoteException unused) {
                    }
                }
            }
            rVar.f4854f.finishBroadcast();
        }
        MediaSession mediaSession = rVar.f4849a;
        if (playbackStateCompat == null) {
            playbackState = null;
        } else {
            if (playbackStateCompat.f4818r == null) {
                PlaybackState.Builder builderD = b0.d();
                b0.x(builderD, playbackStateCompat.f4807d, playbackStateCompat.f4808e, playbackStateCompat.f4810g, playbackStateCompat.f4814n);
                b0.u(builderD, playbackStateCompat.f4809f);
                b0.s(builderD, playbackStateCompat.f4811h);
                b0.v(builderD, playbackStateCompat.f4813m);
                for (PlaybackStateCompat.CustomAction customAction : playbackStateCompat.f4815o) {
                    PlaybackState.CustomAction.Builder builderE = b0.e(customAction.f4819d, customAction.f4820e, customAction.f4821f);
                    b0.w(builderE, customAction.f4822g);
                    b0.a(builderD, b0.b(builderE));
                }
                b0.t(builderD, playbackStateCompat.f4816p);
                c0.b(builderD, playbackStateCompat.f4817q);
                playbackStateCompat.f4818r = b0.c(builderD);
            }
            playbackState = playbackStateCompat.f4818r;
        }
        mediaSession.setPlaybackState(playbackState);
    }
}

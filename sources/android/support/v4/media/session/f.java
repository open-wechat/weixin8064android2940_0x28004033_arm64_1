package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IInterface;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.view.KeyEvent;
import java.util.List;

/* loaded from: classes11.dex */
public interface f extends IInterface {
    boolean A1();

    void B4(boolean z16);

    Bundle Ba();

    void Bf(int i16, int i17, String str);

    void C1(Uri uri, Bundle bundle);

    void C5(c cVar);

    void D2(String str, Bundle bundle);

    void Db(MediaDescriptionCompat mediaDescriptionCompat, int i16);

    void H6(c cVar);

    int H8();

    void Ia(String str, Bundle bundle);

    void Jc(long j16);

    void Kd(RatingCompat ratingCompat);

    ParcelableVolumeInfo L8();

    void Md(int i16, int i17, String str);

    void N3(int i16);

    void Na(Uri uri, Bundle bundle);

    PendingIntent P1();

    boolean Q3();

    void S7(boolean z16);

    boolean V5();

    void Vc(int i16);

    int W9();

    void Xd(MediaDescriptionCompat mediaDescriptionCompat);

    int Zb();

    void ae(MediaDescriptionCompat mediaDescriptionCompat);

    void cf();

    void e4(String str, Bundle bundle, MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper);

    Bundle getExtras();

    long getFlags();

    MediaMetadataCompat getMetadata();

    String getPackageName();

    String getTag();

    void je(String str, Bundle bundle);

    void m3(RatingCompat ratingCompat, Bundle bundle);

    void next();

    void pause();

    void play();

    void prepare();

    void previous();

    PlaybackStateCompat r();

    void r1(String str, Bundle bundle);

    void rewind();

    List rg();

    boolean sb(KeyEvent keyEvent);

    void seekTo(long j16);

    void stop();

    void vg(int i16);

    void w2(String str, Bundle bundle);

    void xf(float f16);

    CharSequence z6();
}

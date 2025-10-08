package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.view.KeyEvent;
import java.util.List;
import v4.o0;

/* loaded from: classes11.dex */
public class q extends e {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f4848e;

    public q(r rVar) {
        this.f4848e = rVar;
    }

    @Override // android.support.v4.media.session.f
    public boolean A1() {
        return false;
    }

    @Override // android.support.v4.media.session.f
    public void B4(boolean z16) {
    }

    @Override // android.support.v4.media.session.f
    public Bundle Ba() {
        r rVar = this.f4848e;
        if (rVar.f4852d == null) {
            return null;
        }
        return new Bundle(rVar.f4852d);
    }

    @Override // android.support.v4.media.session.f
    public void Bf(int i16, int i17, String str) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void C1(Uri uri, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void C5(c cVar) {
        if (this.f4848e.f4853e) {
            return;
        }
        this.f4848e.f4854f.register(cVar, new o0("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (this.f4848e.f4851c) {
            this.f4848e.getClass();
        }
    }

    @Override // android.support.v4.media.session.f
    public void D2(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void Db(MediaDescriptionCompat mediaDescriptionCompat, int i16) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void H6(c cVar) {
        this.f4848e.f4854f.unregister(cVar);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (this.f4848e.f4851c) {
            this.f4848e.getClass();
        }
    }

    @Override // android.support.v4.media.session.f
    public int H8() {
        this.f4848e.getClass();
        return 0;
    }

    @Override // android.support.v4.media.session.f
    public void Ia(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void Jc(long j16) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void Kd(RatingCompat ratingCompat) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public ParcelableVolumeInfo L8() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void Md(int i16, int i17, String str) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void N3(int i16) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void Na(Uri uri, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public PendingIntent P1() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public boolean Q3() {
        this.f4848e.getClass();
        return false;
    }

    @Override // android.support.v4.media.session.f
    public void S7(boolean z16) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public boolean V5() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void Vc(int i16) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public int W9() {
        this.f4848e.getClass();
        return 0;
    }

    @Override // android.support.v4.media.session.f
    public void Xd(MediaDescriptionCompat mediaDescriptionCompat) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public int Zb() {
        this.f4848e.getClass();
        return 0;
    }

    @Override // android.support.v4.media.session.f
    public void ae(MediaDescriptionCompat mediaDescriptionCompat) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void cf() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void e4(String str, Bundle bundle, MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public Bundle getExtras() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public long getFlags() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public MediaMetadataCompat getMetadata() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public String getPackageName() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public String getTag() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void je(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void m3(RatingCompat ratingCompat, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void next() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void pause() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void play() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void prepare() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void previous() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public PlaybackStateCompat r() {
        r rVar = this.f4848e;
        return y.c(rVar.f4855g, rVar.f4856h);
    }

    @Override // android.support.v4.media.session.f
    public void r1(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void rewind() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public List rg() {
        return null;
    }

    @Override // android.support.v4.media.session.f
    public boolean sb(KeyEvent keyEvent) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void seekTo(long j16) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void stop() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void vg(int i16) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void w2(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public void xf(float f16) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.f
    public CharSequence z6() {
        throw new AssertionError();
    }
}

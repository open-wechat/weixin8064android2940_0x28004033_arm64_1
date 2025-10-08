package d8;

import android.media.AudioTrack;
import android.os.SystemClock;
import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes15.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public AudioTrack f208771a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f208772b;

    /* renamed from: c, reason: collision with root package name */
    public int f208773c;

    /* renamed from: d, reason: collision with root package name */
    public long f208774d;

    /* renamed from: e, reason: collision with root package name */
    public long f208775e;

    /* renamed from: f, reason: collision with root package name */
    public long f208776f;

    /* renamed from: g, reason: collision with root package name */
    public long f208777g;

    /* renamed from: h, reason: collision with root package name */
    public long f208778h;

    /* renamed from: i, reason: collision with root package name */
    public long f208779i;

    public p(o oVar) {
    }

    public long a() {
        if (this.f208777g != -9223372036854775807L) {
            return Math.min(this.f208779i, this.f208778h + ((((SystemClock.elapsedRealtime() * 1000) - this.f208777g) * this.f208773c) / 1000000));
        }
        int playState = this.f208771a.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = this.f208771a.getPlaybackHeadPosition() & KeyboardMap.kValueMask;
        if (this.f208772b) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f208776f = this.f208774d;
            }
            playbackHeadPosition += this.f208776f;
        }
        if (this.f208774d > playbackHeadPosition) {
            this.f208775e++;
        }
        this.f208774d = playbackHeadPosition;
        return playbackHeadPosition + (this.f208775e << 32);
    }

    public long b() {
        throw new UnsupportedOperationException();
    }

    public long c() {
        throw new UnsupportedOperationException();
    }

    public void d(AudioTrack audioTrack, boolean z16) {
        this.f208771a = audioTrack;
        this.f208772b = z16;
        this.f208777g = -9223372036854775807L;
        this.f208774d = 0L;
        this.f208775e = 0L;
        this.f208776f = 0L;
        if (audioTrack != null) {
            this.f208773c = audioTrack.getSampleRate();
        }
    }

    public boolean e() {
        return false;
    }
}

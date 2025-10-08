package d8;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* loaded from: classes15.dex */
public class q extends p {

    /* renamed from: j, reason: collision with root package name */
    public final AudioTimestamp f208780j;

    /* renamed from: k, reason: collision with root package name */
    public long f208781k;

    /* renamed from: l, reason: collision with root package name */
    public long f208782l;

    /* renamed from: m, reason: collision with root package name */
    public long f208783m;

    public q() {
        super(null);
        this.f208780j = new AudioTimestamp();
    }

    @Override // d8.p
    public long b() {
        return this.f208783m;
    }

    @Override // d8.p
    public long c() {
        return this.f208780j.nanoTime;
    }

    @Override // d8.p
    public void d(AudioTrack audioTrack, boolean z16) {
        super.d(audioTrack, z16);
        this.f208781k = 0L;
        this.f208782l = 0L;
        this.f208783m = 0L;
    }

    @Override // d8.p
    public boolean e() {
        AudioTrack audioTrack = this.f208771a;
        AudioTimestamp audioTimestamp = this.f208780j;
        boolean timestamp = audioTrack.getTimestamp(audioTimestamp);
        if (timestamp) {
            long j16 = audioTimestamp.framePosition;
            if (this.f208782l > j16) {
                this.f208781k++;
            }
            this.f208782l = j16;
            this.f208783m = j16 + (this.f208781k << 32);
        }
        return timestamp;
    }
}

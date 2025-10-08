package d8;

import android.media.AudioTrack;

/* loaded from: classes14.dex */
public class o extends Thread {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioTrack f208769d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f208770e;

    public o(w wVar, AudioTrack audioTrack) {
        this.f208770e = wVar;
        this.f208769d = audioTrack;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        w wVar = this.f208770e;
        AudioTrack audioTrack = this.f208769d;
        try {
            audioTrack.flush();
            audioTrack.release();
        } finally {
            wVar.f208797f.open();
        }
    }
}

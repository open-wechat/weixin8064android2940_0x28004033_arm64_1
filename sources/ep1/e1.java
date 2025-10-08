package ep1;

import android.media.MediaPlayer;

/* loaded from: classes10.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaPlayer[] f222732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f222733e;

    public e1(MediaPlayer[] mediaPlayerArr, Object obj) {
        this.f222732d = mediaPlayerArr;
        this.f222733e = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f222732d[0] = new sn.g();
        try {
            synchronized (this.f222733e) {
                this.f222733e.notify();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.F2fRcvVoiceListener", e16, "", new Object[0]);
        }
    }
}

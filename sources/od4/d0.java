package od4;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public class d0 implements MediaPlayer.OnCompletionListener {

    /* renamed from: a */
    public final /* synthetic */ String f318777a;

    /* renamed from: b */
    public final /* synthetic */ long f318778b;

    /* renamed from: c */
    public final /* synthetic */ boolean f318779c;

    /* renamed from: d */
    public final /* synthetic */ int f318780d;

    /* renamed from: e */
    public final /* synthetic */ k0 f318781e;

    public d0(k0 k0Var, String str, long j16, boolean z16, int i16) {
        this.f318781e = k0Var;
        this.f318777a = str;
        this.f318778b = j16;
        this.f318779c = z16;
        this.f318780d = i16;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        k0 k0Var = this.f318781e;
        if (jCurrentTimeMillis - k0Var.f318809g > 70000) {
            k0Var.f318808f = 4;
        }
        if (k0Var.f318807e) {
            String str = this.f318777a;
            long j16 = this.f318778b;
            j0 j0Var = new j0(k0Var, str, j16, this.f318779c, this.f318780d);
            k0Var.f318813k = j0Var;
            k0Var.f318812j.postDelayed(j0Var, j16);
        }
    }
}

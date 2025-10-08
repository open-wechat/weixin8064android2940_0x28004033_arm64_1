package p65;

import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.player.OnCompositionUpdateListener;
import com.tencent.tav.player.Player;
import java.util.ArrayList;
import tb4.e0;

/* loaded from: classes13.dex */
public final class e implements OnCompositionUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ long f325523a;

    /* renamed from: b */
    public final /* synthetic */ g f325524b;

    /* renamed from: c */
    public final /* synthetic */ CMTime f325525c;

    /* renamed from: d */
    public final /* synthetic */ long f325526d;

    /* renamed from: e */
    public final /* synthetic */ CMTime f325527e;

    /* renamed from: f */
    public final /* synthetic */ boolean f325528f;

    public e(long j16, g gVar, CMTime cMTime, long j17, CMTime cMTime2, boolean z16) {
        this.f325523a = j16;
        this.f325524b = gVar;
        this.f325525c = cMTime;
        this.f325526d = j17;
        this.f325527e = cMTime2;
        this.f325528f = z16;
    }

    @Override // com.tencent.tav.player.OnCompositionUpdateListener
    public final void onUpdated(Player player, boolean z16) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f325523a;
        g gVar = this.f325524b;
        c cVar = gVar.f325541j;
        if (cVar != null) {
            ArrayList arrayList = ((e0) cVar).f363085a.f363156q.f14177b;
            if (arrayList.size() < 50) {
                arrayList.add(Long.valueOf(jCurrentTimeMillis));
            }
            g0 g0Var = g0.INSTANCE;
            g0Var.z(1468L, 11L);
            g0Var.B(1468L, 12L, jCurrentTimeMillis);
        }
        r65.b.c("VideoCompositionPlayer", "on composition update, success:" + z16 + ", position:" + (player.position().getTimeUs() / 1000) + ", originPosition:" + this.f325525c + ", isStarted:" + gVar.f325539h + ", cost:" + (SystemClock.elapsedRealtime() - this.f325526d), new Object[0]);
        player.seekToTime(this.f325527e);
        if (this.f325528f || gVar.f325539h) {
            player.play();
        }
        gVar.f325540i = false;
    }
}

package p65;

import android.graphics.Bitmap;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.player.Player;
import com.tencent.tav.player.PlayerItem;
import com.tencent.tavkit.composition.TAVSource;
import kotlin.jvm.internal.o;
import l65.w;

/* loaded from: classes13.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public w f325532a;

    /* renamed from: b, reason: collision with root package name */
    public Player f325533b;

    /* renamed from: c, reason: collision with root package name */
    public TAVSource f325534c;

    /* renamed from: d, reason: collision with root package name */
    public PlayerItem f325535d;

    /* renamed from: e, reason: collision with root package name */
    public a f325536e;

    /* renamed from: f, reason: collision with root package name */
    public int f325537f;

    /* renamed from: g, reason: collision with root package name */
    public int f325538g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f325539h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f325540i;

    /* renamed from: j, reason: collision with root package name */
    public c f325541j;

    public g(w composition) {
        o.g(composition, "composition");
        this.f325532a = composition;
        TAVSource tAVSourceC = w.c(composition, false, 1, null);
        this.f325534c = tAVSourceC;
        PlayerItem playerItem = new PlayerItem(tAVSourceC.getAsset());
        this.f325535d = playerItem;
        playerItem.setVideoComposition(this.f325534c.getVideoComposition());
        this.f325535d.setAudioMix(this.f325534c.getAudioMix());
        Bitmap bitmap = this.f325532a.f296267n;
        if (bitmap != null) {
            this.f325535d.setEnableLut(true, bitmap);
        }
        PlayerItem playerItem2 = this.f325535d;
        playerItem2.setDecoderFactory(this.f325532a.f296271r);
        Player player = new Player(playerItem2);
        this.f325533b = player;
        player.setPlayRange(this.f325532a.i());
        this.f325532a.getClass();
        this.f325539h = false;
        this.f325540i = false;
        Player player2 = this.f325533b;
        if (player2 != null) {
            player2.setPlayerListener(new d(this));
        }
        r65.b.c("VideoCompositionPlayer", "create player, composition:" + this.f325532a, new Object[0]);
    }

    public final long a() {
        CMTime cMTimeCurrentTime;
        Player player = this.f325533b;
        return ((player == null || (cMTimeCurrentTime = player.currentTime()) == null) ? 0L : cMTimeCurrentTime.getTimeUs()) / 1000;
    }

    public final void b(boolean z16) {
        r65.b.c("VideoCompositionPlayer", "setLoop:" + z16, new Object[0]);
        Player player = this.f325533b;
        if (player != null) {
            player.setLoop(z16);
        }
    }

    public final void c() {
        Player player;
        r65.b.c("VideoCompositionPlayer", "start, isUpdatingComposition:" + this.f325540i, new Object[0]);
        if (!this.f325540i && (player = this.f325533b) != null) {
            player.play();
        }
        this.f325539h = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(l65.w r17, boolean r18, boolean r19, long r20) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p65.g.d(l65.w, boolean, boolean, long):void");
    }
}

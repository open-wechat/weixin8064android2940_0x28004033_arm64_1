package f12;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import java.util.concurrent.CopyOnWriteArrayList;
import nt0.kc;
import wq4.hy1;

/* loaded from: classes3.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f225497d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f225498e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f225499f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f225500g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f225501h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f225502i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f225503m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f225504n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(j2 j2Var, int i16, long j16, Bundle bundle, int i17, int i18, String str, int i19) {
        super(0);
        this.f225497d = j2Var;
        this.f225498e = i16;
        this.f225499f = j16;
        this.f225500g = bundle;
        this.f225501h = i17;
        this.f225502i = i18;
        this.f225503m = str;
        this.f225504n = i19;
    }

    @Override // di5.a
    public Object invoke() {
        hy1 hy1Var = new hy1();
        hy1Var.set(0, Long.valueOf(this.f225499f));
        Bundle bundle = this.f225500g;
        hy1Var.set(1, Integer.valueOf(bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_WIDTH)));
        hy1Var.set(2, Integer.valueOf(bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_HEIGHT)));
        hy1Var.set(3, Integer.valueOf(this.f225501h));
        hy1Var.set(4, Integer.valueOf(bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_GOP)));
        hy1Var.set(5, Integer.valueOf(bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_BITRATE)));
        hy1Var.set(6, Integer.valueOf(bundle.getInt(TXLiveConstants.NET_STATUS_AUDIO_BITRATE)));
        hy1Var.set(7, Integer.valueOf(this.f225502i));
        hy1Var.set(8, Integer.valueOf(bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_CACHE)));
        hy1Var.set(9, Integer.valueOf(bundle.getInt(TXLiveConstants.NET_STATUS_AUDIO_CACHE)));
        hy1Var.set(10, Integer.valueOf(bundle.getInt(TXLiveConstants.NET_STATUS_V_SUM_CACHE_SIZE)));
        hy1Var.set(11, Integer.valueOf(bundle.getInt(TXLiveConstants.NET_STATUS_AV_PLAY_INTERVAL)));
        hy1Var.set(12, Integer.valueOf(bundle.getInt(TXLiveConstants.NET_STATUS_AV_RECV_INTERVAL)));
        hy1Var.set(13, Integer.valueOf((int) bundle.getFloat(TXLiveConstants.NET_STATUS_AUDIO_CACHE_THRESHOLD)));
        hy1Var.set(14, Integer.valueOf(bundle.getInt(TXLiveConstants.NET_STATUS_NET_JITTER)));
        hy1Var.set(15, Integer.valueOf(bundle.getInt(TXLiveConstants.NET_STATUS_QUALITY_LEVEL)));
        long j16 = bundle.getLong("NET_STATUS_START_TIME", 0L);
        hy1Var.set(19, Integer.valueOf((int) (j16 / 1000)));
        hy1Var.set(16, Integer.valueOf((int) (kc.c() - j16)));
        if (bundle.getString(TXLiveConstants.NET_STATUS_CPU_USAGE) != null) {
            hy1Var.set(26, Float.valueOf(x8.D1((String) ph5.n0.V(wk5.n0.b0(r3, new String[]{"/"}, false, 0, 6, null)), 0)));
            hy1Var.set(27, Float.valueOf(x8.D1((String) ph5.n0.g0(wk5.n0.b0(r3, new String[]{"/"}, false, 0, 6, null)), 0)));
        }
        String string = bundle.getString(TXLiveConstants.NET_STATUS_SERVER_IP);
        if (string == null) {
            string = "";
        }
        hy1Var.set(24, string);
        hy1Var.set(31, this.f225503m);
        hy1Var.set(32, Integer.valueOf(this.f225504n));
        j2 j2Var = this.f225497d;
        int size = j2Var.f225534p.size();
        CopyOnWriteArrayList copyOnWriteArrayList = j2Var.f225534p;
        int i16 = this.f225498e;
        if (size > i16) {
            int i17 = size - i16;
            for (int i18 = 0; i18 < i17; i18++) {
                eo.l.a(copyOnWriteArrayList);
            }
        }
        copyOnWriteArrayList.add(hy1Var);
        return oh5.f0.f319900a;
    }
}

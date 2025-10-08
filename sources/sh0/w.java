package sh0;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import java.util.LinkedList;
import ph5.n0;

/* loaded from: classes3.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final w f356154a = new w();

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedList f356155b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public static long f356156c;

    public final synchronized vh0.e a() {
        return (vh0.e) n0.i0(f356155b);
    }

    public final vh0.e b(Bundle bundle) {
        String string;
        vh0.e eVar = new vh0.e(0L, 0, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, 0, 0, 0, 0, null, 0, 0.0f, 0.0f, 0, 0, 0L, 0L, -1, 7, null);
        long j16 = bundle != null ? bundle.getLong("NET_STATUS_START_TIME", 0L) : 0L;
        eVar.f381650a = bundle != null ? bundle.getLong("NET_STATUS_LIVE_ID", 0L) : 0L;
        eVar.f381651b = bundle != null ? bundle.getInt("NET_STATUS_ROLE", 0) : 0;
        eVar.f381652c = bundle != null ? bundle.getInt("NET_STATUS_MODE", 0) : 0;
        eVar.f381654e = bundle != null ? bundle.getInt("NET_STATUS_NET_TYPE", 0) : 0;
        eVar.f381653d = bundle != null ? bundle.getLong("NET_STATUS_TIMESTAMP", 0L) : 0L;
        eVar.f381672w = (int) (j16 / 1000);
        eVar.f381670u = System.currentTimeMillis() - j16;
        String string2 = bundle != null ? bundle.getString(TXLiveConstants.NET_STATUS_CPU_USAGE) : null;
        if (string2 != null) {
            String str = string2;
            eVar.D = x8.D1((String) n0.V(wk5.n0.b0(str, new String[]{"/"}, false, 0, 6, null)), 0);
            eVar.E = x8.D1((String) n0.g0(wk5.n0.b0(str, new String[]{"/"}, false, 0, 6, null)), 0);
        }
        eVar.f381655f = bundle != null ? bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_WIDTH) : 0;
        eVar.f381656g = bundle != null ? bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_HEIGHT) : 0;
        eVar.f381657h = bundle != null ? bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_FPS) : 0;
        eVar.f381658i = bundle != null ? bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_GOP) : 0;
        eVar.f381659j = bundle != null ? bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_BITRATE) : 0;
        eVar.f381660k = bundle != null ? bundle.getInt(TXLiveConstants.NET_STATUS_AUDIO_BITRATE) : 0;
        eVar.f381661l = bundle != null ? bundle.getInt(TXLiveConstants.NET_STATUS_NET_SPEED) : 0;
        eVar.f381662m = bundle != null ? bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_CACHE) : 0;
        eVar.f381663n = bundle != null ? bundle.getInt(TXLiveConstants.NET_STATUS_AUDIO_CACHE) : 0;
        eVar.f381664o = bundle != null ? bundle.getInt(TXLiveConstants.NET_STATUS_V_SUM_CACHE_SIZE) : 0;
        eVar.f381665p = bundle != null ? bundle.getInt(TXLiveConstants.NET_STATUS_AV_PLAY_INTERVAL) : 0;
        eVar.f381666q = bundle != null ? bundle.getInt(TXLiveConstants.NET_STATUS_AV_RECV_INTERVAL) : 0;
        eVar.f381667r = (int) (bundle != null ? bundle.getFloat(TXLiveConstants.NET_STATUS_AUDIO_CACHE_THRESHOLD) : 0.0f);
        eVar.f381668s = bundle != null ? bundle.getInt(TXLiveConstants.NET_STATUS_NET_JITTER) : 0;
        eVar.f381669t = bundle != null ? bundle.getInt(TXLiveConstants.NET_STATUS_QUALITY_LEVEL) : 0;
        if (bundle == null || (string = bundle.getString(TXLiveConstants.NET_STATUS_SERVER_IP)) == null) {
            string = "";
        }
        eVar.B = string;
        eVar.f381675z = bundle != null ? bundle.getInt("NET_STATUS_RTT") : 0;
        eVar.F = bundle != null ? bundle.getInt("NET_STATUS_UP_LOSS") : 0;
        eVar.G = bundle != null ? bundle.getInt("NET_STATUS_DOWN_LOSS") : 0;
        eVar.H = bundle != null ? bundle.getLong("NET_STATUS_SEND_BYTES") : 0L;
        eVar.I = bundle != null ? bundle.getLong("NET_STATUS_RECEIVE_BYTES") : 0L;
        return eVar;
    }

    public final long c() {
        return f356156c;
    }
}

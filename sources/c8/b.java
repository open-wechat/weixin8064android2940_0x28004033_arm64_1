package c8;

import com.tencent.rtmp.TXLiveConstants;
import java.util.UUID;

/* loaded from: classes15.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final int f20486a;

    /* renamed from: b, reason: collision with root package name */
    public static final UUID f20487b;

    static {
        f20486a = j9.d0.f278579a < 23 ? TXLiveConstants.PUSH_EVT_ROOM_USERLIST : 6396;
        f20487b = new UUID(0L, 0L);
        new UUID(1186680826959645954L, -5988876978535335093L);
        new UUID(-1301668207276963122L, -6645017420763422227L);
        new UUID(-7348484286925749626L, -6083546864340672619L);
    }

    public static long a(long j16) {
        return (j16 == -9223372036854775807L || j16 == Long.MIN_VALUE) ? j16 : j16 * 1000;
    }

    public static long b(long j16) {
        return (j16 == -9223372036854775807L || j16 == Long.MIN_VALUE) ? j16 : j16 / 1000;
    }
}

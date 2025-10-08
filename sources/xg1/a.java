package xg1;

import com.tencent.mm.plugin.backup.roambackup.u;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f423373a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f423374b = new HashMap(20);

    public final synchronized long a(long j16) {
        long jLongValue;
        HashMap map = f423374b;
        Long l16 = (Long) map.get(Long.valueOf(j16));
        if (l16 == null) {
            jLongValue = u.f87310a.d().h(j16).f202525i;
            m2.j("AutoBackupPauseTimeCache", "[getRestartTime] restart time is " + jLongValue, null);
            map.put(Long.valueOf(j16), Long.valueOf(jLongValue));
        } else {
            jLongValue = l16.longValue();
        }
        return jLongValue;
    }

    public final synchronized void b(long j16, long j17) {
        f423374b.remove(Long.valueOf(j16));
        u.f87310a.d().m(j16, j17);
    }
}

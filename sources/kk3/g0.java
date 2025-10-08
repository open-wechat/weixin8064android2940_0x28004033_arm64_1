package kk3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import ki3.r2;

/* loaded from: classes3.dex */
public final class g0 implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f290932d = new HashMap();

    public final long a(String tag, String str) {
        kotlin.jvm.internal.o.g(tag, "tag");
        HashMap map = this.f290932d;
        if (map.get(tag) == null) {
            m2.e("MicroMsg.RecordTimeCalculatePlugin", tag.concat(" miss start mark!!!"), null);
            return -1L;
        }
        Long l16 = (Long) map.get(tag);
        if (l16 == null) {
            return -1L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - l16.longValue();
        StringBuilder sb6 = new StringBuilder();
        if (str != null) {
            tag = str;
        }
        sb6.append(tag);
        sb6.append(" cost time:");
        sb6.append(jCurrentTimeMillis);
        m2.j("MicroMsg.RecordTimeCalculatePlugin", sb6.toString(), null);
        return jCurrentTimeMillis;
    }

    @Override // ki3.r2
    public void release() {
        this.f290932d.clear();
    }
}

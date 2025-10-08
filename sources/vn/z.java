package vn;

import android.os.SystemClock;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.charset.Charset;
import java.util.UUID;

/* loaded from: classes8.dex */
public class z extends r0 {
    @Override // vn.r0
    public String b() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(w0.c());
        sb6.append('#');
        String strA = w0.f384956f.a();
        boolean z16 = x8.f182599a;
        if (strA == null) {
            strA = "";
        }
        sb6.append(strA);
        sb6.append('#');
        sb6.append(System.currentTimeMillis());
        sb6.append('#');
        sb6.append(SystemClock.elapsedRealtimeNanos());
        return UUID.nameUUIDFromBytes(sb6.toString().getBytes(Charset.forName(rv.f32703b))).toString();
    }

    @Override // vn.r0
    public void c() {
    }

    @Override // vn.r0
    public void d() {
        x0.a(1064, 8, 1, true);
    }
}

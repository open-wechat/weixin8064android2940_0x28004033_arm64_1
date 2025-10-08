package gm4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final Map f254583a = new ConcurrentHashMap();

    public d(a aVar) {
    }

    public void a(String str, String str2, long j16) {
        c cVar = (c) ((ConcurrentHashMap) this.f254583a).remove(z2.a(str + str2));
        if (cVar != null) {
            int i16 = cVar.f254581a - 1;
            cVar.f254581a = i16;
            long j17 = cVar.f254582b + j16;
            cVar.f254582b = j17;
            if (i16 == 0) {
                m2.j("MicroMsg.Wepkg.BatchUpdateReporter", "batch update size: %s", Long.valueOf(j17));
                td0.a.a().b(1, "", String.valueOf(cVar.f254582b), 0L);
            }
        }
    }
}

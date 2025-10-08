package ih4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final o f270117d = new o();

    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList(z.f270130a.j());
        m2.j("MicroMsg.WebCanvasStorageLogic", "init appId size = " + linkedList.size(), null);
        for (String str : linkedList) {
            z zVar = z.f270130a;
            kotlin.jvm.internal.o.d(str);
            z.a(zVar, new r6(z.f270131b + '/' + str), str, jCurrentTimeMillis);
            z.a(zVar, new r6(z.f270132c + '/' + str), str, jCurrentTimeMillis);
        }
    }
}

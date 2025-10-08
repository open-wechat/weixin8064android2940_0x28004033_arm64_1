package io1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q2;
import com.tencent.mm.vfs.r5;
import com.tencent.mm.vfs.x1;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public final class b1 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f271496d;

    public b1(String str) {
        this.f271496d = str;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        StringBuilder sb6 = new StringBuilder("getCollectFsFutureTask fsName = ");
        String str = this.f271496d;
        sb6.append(str);
        m2.j("MicroMsg.ReportStorageDetailedTask", sb6.toString(), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        q2 q2VarB = ((r5) a3.f199467a.a()).b(str);
        Iterable iterableO = q2VarB != null ? e8.o(q2VarB, "", false, null) : null;
        long j16 = 0;
        if (iterableO != null) {
            Iterator it = ((j65.b) iterableO).iterator();
            while (true) {
                j65.c cVar = (j65.c) it;
                if (!cVar.hasNext()) {
                    break;
                }
                j16 += ((x1) cVar.next()).f199920d;
            }
        }
        m2.j("MicroMsg.ReportStorageDetailedTask", "getCollectFsFutureTask fsName = " + str + ", duration = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        return Long.valueOf(j16);
    }
}

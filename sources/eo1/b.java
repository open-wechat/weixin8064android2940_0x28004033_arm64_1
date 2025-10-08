package eo1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public abstract class b {

    /* renamed from: a */
    public static final ThreadPoolExecutor f222456a = new ThreadPoolExecutor(0, 1, 1, TimeUnit.SECONDS, new LinkedBlockingDeque());

    public static void a(fo1.a aVar, a aVar2, c65.b bVar) {
        m2.j("MicroMsg.MsgFileMgr", "sumbit() item:%s", aVar);
        int iH = aVar.h();
        d eVar = iH != 1 ? iH != 2 ? iH != 3 ? iH != 4 ? null : new e(aVar, aVar2, bVar) : new n(aVar, aVar2, bVar) : new k(aVar, aVar2, bVar) : new h(aVar, aVar2, bVar);
        if (eVar == null) {
            m2.e("MicroMsg.MsgFileMgr", "downloadTask is null, return", null);
            if (aVar2 != null) {
                aVar2.c();
                return;
            }
            return;
        }
        if (eVar.e()) {
            if (eVar.d()) {
                return;
            }
            f222456a.submit(eVar);
        } else {
            m2.e("MicroMsg.MsgFileMgr", "downloadTask is invalid, return", null);
            if (aVar2 != null) {
                aVar2.b();
            }
        }
    }
}

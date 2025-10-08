package m54;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import jj0.g;
import kotlin.jvm.internal.o;
import oj0.h;

/* loaded from: classes10.dex */
public final class c extends g {
    @Override // jj0.g
    public void b(sj0.a url, h fileNameCreator, jj0.b callback) {
        o.g(url, "url");
        Object obj = url.f356742a;
        o.g(fileNameCreator, "fileNameCreator");
        o.g(callback, "callback");
        try {
            byte[] bArrT0 = x8.t0(((b) obj).f302732d);
            if (bArrT0 == null) {
                m2.e("MicroMsg.TextStatus.TextStatusLoader", "loadDataImp() data == null url = " + obj, null);
                callback.a();
                return;
            }
            m2.j("MicroMsg.TextStatus.TextStatusLoader", "loadDataImp() finished with: url = " + obj, null);
            callback.b(new rj0.d(bArrT0, "", new rj0.c(bArrT0)));
        } catch (Throwable th6) {
            m2.n("MicroMsg.TextStatus.TextStatusLoader", th6, "loadDataImp err", new Object[0]);
            callback.a();
        }
    }
}

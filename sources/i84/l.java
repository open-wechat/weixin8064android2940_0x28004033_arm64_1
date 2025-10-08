package i84;

import bv4.n0;
import com.tencent.mm.plugin.ting.media.TingMediaBrowserService1;
import com.tencent.unit_rc.WeakPtr;
import java.util.Iterator;
import pa0.r3;
import vj.c9;

/* loaded from: classes9.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f268353d;

    public l(m mVar) {
        this.f268353d = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c9 c9Var = (c9) n0.c(c9.class);
        WeakPtr weakPtr = this.f268353d.f268355e;
        Iterator it = ((r3) c9Var).f326065d.iterator();
        while (it.hasNext()) {
            ((TingMediaBrowserService1) ((g84.b) it.next())).G0(weakPtr);
        }
    }
}

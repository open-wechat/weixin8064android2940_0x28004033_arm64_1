package i84;

import bv4.n0;
import com.tencent.mm.plugin.ting.media.TingMediaBrowserService1;
import com.tencent.unit_rc.WeakPtr;
import gf5.gc0;
import java.util.Iterator;
import pa0.r3;
import vj.c9;

/* loaded from: classes9.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f268349d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gc0 f268350e;

    public j(m mVar, gc0 gc0Var) {
        this.f268349d = mVar;
        this.f268350e = gc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c9 c9Var = (c9) n0.c(c9.class);
        m mVar = this.f268349d;
        WeakPtr weakPtr = mVar.f268355e;
        g74.a bizType = mVar.f268354d;
        r3 r3Var = (r3) c9Var;
        r3Var.getClass();
        kotlin.jvm.internal.o.g(bizType, "bizType");
        gc0 playingInfo = this.f268350e;
        kotlin.jvm.internal.o.g(playingInfo, "playingInfo");
        Iterator it = r3Var.f326065d.iterator();
        while (it.hasNext()) {
            ((TingMediaBrowserService1) ((g84.b) it.next())).r0(weakPtr, bizType, playingInfo);
        }
    }
}

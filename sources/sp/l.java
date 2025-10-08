package sp;

import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.gif.u;

/* loaded from: classes10.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f357792d;

    /* renamed from: e */
    public final /* synthetic */ MMAnimateView f357793e;

    public l(m mVar, MMAnimateView mMAnimateView) {
        this.f357792d = mVar;
        this.f357793e = mMAnimateView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f357792d;
        u uVar = mVar.f357802i;
        if (uVar != null) {
            uVar.d();
        }
        u uVar2 = mVar.f357802i;
        if (uVar2 != null) {
            uVar2.P = new k(mVar, this.f357793e);
        }
    }
}

package sp;

import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.gif.u;

/* loaded from: classes10.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f357790d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMAnimateView f357791e;

    public k(m mVar, MMAnimateView mMAnimateView) {
        this.f357790d = mVar;
        this.f357791e = mMAnimateView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f357790d;
        u uVar = mVar.f357802i;
        if (uVar != null) {
            uVar.f133724d = false;
        }
        this.f357791e.animate().scaleX(1.0f).scaleY(1.0f).setDuration(200L).withEndAction(new j(mVar));
    }
}

package le;

import android.content.Context;
import com.tencent.mm.ui.nk;

/* loaded from: classes8.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f297900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f297901e;

    public l(m mVar, Context context) {
        this.f297900d = mVar;
        this.f297901e = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f297900d.f297916o = nk.f(this.f297901e);
    }
}

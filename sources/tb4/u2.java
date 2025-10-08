package tb4;

import android.content.res.Resources;
import com.tencent.mm.plugin.recordvideo.ui.WxCropOperationLayout;

/* loaded from: classes13.dex */
public final class u2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x2 f363331d;

    public u2(x2 x2Var) {
        this.f363331d = x2Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        WxCropOperationLayout.d(((y) this.f363331d.f363351d).f363365a.f363149g, 0, 0L, 2, null);
    }
}

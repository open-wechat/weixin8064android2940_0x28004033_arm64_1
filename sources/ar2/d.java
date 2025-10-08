package ar2;

import com.tencent.mm.view.MMPAGView;
import io.flutter.plugin.common.MethodChannel;
import oh5.l;
import ph5.b1;

/* loaded from: classes9.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f8806d;

    /* renamed from: e */
    public final /* synthetic */ MethodChannel f8807e;

    public d(e eVar, MethodChannel methodChannel) {
        this.f8806d = eVar;
        this.f8807e = methodChannel;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMPAGView mMPAGView = this.f8806d.f8809d;
        MethodChannel methodChannel = this.f8807e;
        if (mMPAGView != null) {
            if (methodChannel != null) {
                methodChannel.invokeMethod("platformViewEvent", b1.d(new l("event", "pagResourceLoadSuccess")));
            }
        } else if (methodChannel != null) {
            methodChannel.invokeMethod("platformViewEvent", b1.d(new l("event", "pagResourceLoadFail")));
        }
    }
}

package ar2;

import com.tencent.mm.view.MMPAGView;
import io.flutter.plugin.common.MethodChannel;
import oh5.l;
import ph5.b1;
import s65.v1;

/* loaded from: classes9.dex */
public final class c implements v1 {

    /* renamed from: d */
    public final /* synthetic */ MethodChannel f8805d;

    public c(MethodChannel methodChannel) {
        this.f8805d = methodChannel;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        MethodChannel methodChannel = this.f8805d;
        if (methodChannel != null) {
            methodChannel.invokeMethod("platformViewEvent", b1.d(new l("event", "pagAnimationCancel")));
        }
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        MethodChannel methodChannel = this.f8805d;
        if (methodChannel != null) {
            methodChannel.invokeMethod("platformViewEvent", b1.d(new l("event", "pagAnimationStart")));
        }
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        MethodChannel methodChannel = this.f8805d;
        if (methodChannel != null) {
            methodChannel.invokeMethod("platformViewEvent", b1.d(new l("event", "pagAnimationEnd")));
        }
    }

    @Override // s65.v1
    public void d(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
        MethodChannel methodChannel = this.f8805d;
        if (methodChannel != null) {
            methodChannel.invokeMethod("platformViewEvent", b1.d(new l("event", "pagAnimationRepeat")));
        }
    }
}

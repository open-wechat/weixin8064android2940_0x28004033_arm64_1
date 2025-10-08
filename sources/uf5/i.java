package uf5;

import android.view.View;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes12.dex */
public class i implements MethodChannel.Result {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f372739a;

    public i(a aVar) {
        this.f372739a = aVar;
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void error(String str, String str2, Object obj) {
        tf5.c.e("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "Invoked onBackPressed() error. s:%s s1:%s", str, str2);
        a aVar = this.f372739a;
        if (aVar.f372718c.getActivity() != null) {
            aVar.f372718c.getActivity().finish();
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void notImplemented() {
        tf5.c.e("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "Invoked onBackPressed() notImplemented.", new Object[0]);
        a aVar = this.f372739a;
        if (aVar.f372718c.getActivity() != null) {
            aVar.f372718c.getActivity().finish();
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void success(Object obj) {
        if (obj != null && (obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
            tf5.c.e("WxaRouter.WxaFlutterActivityAndFragmentDelegate", "Invoked onBackPressed() back press comsumed .", new Object[0]);
            return;
        }
        a aVar = this.f372739a;
        if (aVar.f372718c.getActivity() != null) {
            l lVar = aVar.f372718c;
            if (lVar instanceof View) {
                return;
            }
            lVar.getActivity().finish();
        }
    }
}

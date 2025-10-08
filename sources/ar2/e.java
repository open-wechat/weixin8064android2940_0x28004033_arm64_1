package ar2;

import android.view.View;
import com.tencent.mm.view.MMPAGView;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class e implements PlatformView, MethodChannel.MethodCallHandler {

    /* renamed from: e, reason: collision with root package name */
    public static final Map f8808e = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final MMPAGView f8809d;

    /* JADX WARN: Removed duplicated region for block: B:48:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public e(android.content.Context r20, int r21, java.util.Map r22, io.flutter.plugin.common.MethodChannel r23) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ar2.e.<init>(android.content.Context, int, java.util.Map, io.flutter.plugin.common.MethodChannel):void");
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() {
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public View getView() {
        return this.f8809d;
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void onFlutterViewAttached(View p06) {
        o.g(p06, "p0");
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void onFlutterViewDetached() {
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void onInputConnectionLocked() {
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void onInputConnectionUnlocked() {
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str;
        o.g(methodCall, "methodCall");
        o.g(result, "result");
        if (!o.b(methodCall.method, "sendJSEvent") || (str = (String) methodCall.argument(oa.b.METHOD)) == null) {
            return;
        }
        int iHashCode = str.hashCode();
        MMPAGView mMPAGView = this.f8809d;
        if (iHashCode == -1443414873) {
            if (str.equals("pagSetRepeat")) {
                Map map = (Map) methodCall.argument("params");
                Object obj = map != null ? map.get("repeatCount") : null;
                if (mMPAGView != null) {
                    o.e(obj, "null cannot be cast to non-null type kotlin.Int");
                    mMPAGView.setRepeatCount(((Integer) obj).intValue());
                    return;
                }
                return;
            }
            return;
        }
        if (iHashCode == -804162326) {
            if (str.equals("pagPlay") && mMPAGView != null) {
                mMPAGView.g();
                return;
            }
            return;
        }
        if (iHashCode == -804064840 && str.equals("pagStop") && mMPAGView != null) {
            mMPAGView.n();
        }
    }
}

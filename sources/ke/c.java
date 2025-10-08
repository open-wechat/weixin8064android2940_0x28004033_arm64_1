package ke;

import com.tencent.skyline.SkylineLogic;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.systemchannels.AccessibilityChannel;

/* loaded from: classes12.dex */
public abstract class c implements x {
    public final void l(int i16) {
        FlutterEngine flutterEngine;
        AccessibilityChannel accessibilityChannel;
        if (h.f288618i || (flutterEngine = SkylineLogic.getFlutterEngine(i16)) == null || (accessibilityChannel = flutterEngine.getAccessibilityChannel()) == null) {
            return;
        }
        accessibilityChannel.onAndroidAccessibilityDisabled();
    }

    public final void m(w flutterView, d dVar) {
        kotlin.jvm.internal.o.g(flutterView, "flutterView");
        flutterView.setWxKeyboardAction(new a(dVar));
        flutterView.setOnCreateInputConnectionListener(new b(dVar));
    }
}

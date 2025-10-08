package ar2;

import android.content.Context;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class f extends PlatformViewFactory {

    /* renamed from: a, reason: collision with root package name */
    public final BinaryMessenger f8810a;

    /* renamed from: b, reason: collision with root package name */
    public MethodChannel f8811b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(BinaryMessenger messenger) {
        super(StandardMessageCodec.INSTANCE);
        o.g(messenger, "messenger");
        this.f8810a = messenger;
    }

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    public PlatformView create(Context context, int i16, Object obj) {
        Map map = (Map) obj;
        String str = String.format("wx_platformview_%d", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
        o.f(str, "format(...)");
        this.f8811b = new MethodChannel(this.f8810a, str);
        MethodChannel methodChannel = this.f8811b;
        if (methodChannel != null) {
            return new e(context, i16, map, methodChannel);
        }
        o.o("channel");
        throw null;
    }
}

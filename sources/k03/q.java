package k03;

import android.content.Context;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;
import io.flutter.view.TextureRegistry;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes11.dex */
public final class q extends PlatformViewFactory {

    /* renamed from: a, reason: collision with root package name */
    public final BinaryMessenger f285430a;

    /* renamed from: b, reason: collision with root package name */
    public final TextureRegistry f285431b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(BinaryMessenger messenger, TextureRegistry registry) {
        super(StandardMessageCodec.INSTANCE);
        kotlin.jvm.internal.o.g(messenger, "messenger");
        kotlin.jvm.internal.o.g(registry, "registry");
        this.f285430a = messenger;
        this.f285431b = registry;
    }

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    public PlatformView create(Context context, int i16, Object obj) {
        kotlin.jvm.internal.o.g(context, "context");
        Map map = (Map) obj;
        String str = String.format("wx_cameraview_%d", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return new p(context, i16, map, new MethodChannel(this.f285430a, str), this.f285431b);
    }
}

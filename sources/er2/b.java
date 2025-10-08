package er2;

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
public final class b extends PlatformViewFactory {

    /* renamed from: a, reason: collision with root package name */
    public final BinaryMessenger f223277a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(BinaryMessenger messenger) {
        super(StandardMessageCodec.INSTANCE);
        o.g(messenger, "messenger");
        this.f223277a = messenger;
    }

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    public PlatformView create(Context context, int i16, Object obj) {
        Map map = obj instanceof Map ? (Map) obj : null;
        String str = String.format("wx_platformview_%d", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
        o.f(str, "format(...)");
        return new a(context, i16, map, new MethodChannel(this.f223277a, str));
    }
}

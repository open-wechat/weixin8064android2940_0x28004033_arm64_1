package t03;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class g extends PlatformViewFactory {

    /* renamed from: a, reason: collision with root package name */
    public final BinaryMessenger f360105a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(BinaryMessenger messenger) {
        super(StandardMessageCodec.INSTANCE);
        o.g(messenger, "messenger");
        this.f360105a = messenger;
    }

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    public PlatformView create(Context context, int i16, Object obj) {
        o.g(context, "context");
        m2.j("MicroMsg.LiteAppWebviewViewFactory", "create platformview id: %d", Integer.valueOf(i16));
        String str = String.format("wx_liteapp_webview_%d", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
        o.f(str, "format(...)");
        return new f(context, i16, (Map) obj, new MethodChannel(this.f360105a, str));
    }
}

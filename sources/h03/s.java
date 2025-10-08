package h03;

import android.content.Context;
import com.tencent.mm.plugin.lite.map.LiteAppMapView;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes11.dex */
public final class s extends PlatformViewFactory {

    /* renamed from: a, reason: collision with root package name */
    public final BinaryMessenger f257262a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f257263b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(BinaryMessenger messenger, WeakReference activityPluginBinding) {
        super(StandardMessageCodec.INSTANCE);
        kotlin.jvm.internal.o.g(messenger, "messenger");
        kotlin.jvm.internal.o.g(activityPluginBinding, "activityPluginBinding");
        this.f257262a = messenger;
        this.f257263b = activityPluginBinding;
    }

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    public PlatformView create(Context context, int i16, Object obj) {
        kotlin.jvm.internal.o.g(context, "context");
        Map map = (Map) obj;
        m2.j("MicroMsg.LiteAppMapViewFactory", "create platformview id: %d", Integer.valueOf(i16));
        String str = String.format("wx_liteapp_map_%d", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return new LiteAppMapView(context, i16, map, new MethodChannel(this.f257262a, str), (ActivityPluginBinding) this.f257263b.get());
    }
}

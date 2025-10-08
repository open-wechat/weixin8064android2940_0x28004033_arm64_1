package j03;

import android.content.Context;
import com.tencent.mm.plugin.lite.media.album.LiteAppAlbumView;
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
public final class o extends PlatformViewFactory {

    /* renamed from: a, reason: collision with root package name */
    public final BinaryMessenger f275337a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f275338b;

    /* renamed from: c, reason: collision with root package name */
    public MethodChannel f275339c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(BinaryMessenger messenger, WeakReference bindingRef) {
        super(StandardMessageCodec.INSTANCE);
        kotlin.jvm.internal.o.g(messenger, "messenger");
        kotlin.jvm.internal.o.g(bindingRef, "bindingRef");
        this.f275337a = messenger;
        this.f275338b = bindingRef;
    }

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    public PlatformView create(Context context, int i16, Object obj) {
        kotlin.jvm.internal.o.g(context, "context");
        Map map = (Map) obj;
        String str = String.format("wx_album_%d", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        this.f275339c = new MethodChannel(this.f275337a, str);
        m2.j("MicroMsg.LiteAppAlbumViewFactory", "create", null);
        MethodChannel methodChannel = this.f275339c;
        if (methodChannel != null) {
            return new LiteAppAlbumView(context, i16, map, methodChannel, (ActivityPluginBinding) this.f275338b.get());
        }
        kotlin.jvm.internal.o.o("channel");
        throw null;
    }
}

package h92;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class a extends PlatformViewFactory {

    /* renamed from: a, reason: collision with root package name */
    public final BinaryMessenger f260151a;

    /* renamed from: b, reason: collision with root package name */
    public final String f260152b;

    /* renamed from: c, reason: collision with root package name */
    public MethodChannel f260153c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(BinaryMessenger messenger) {
        super(StandardMessageCodec.INSTANCE);
        o.g(messenger, "messenger");
        this.f260151a = messenger;
        this.f260152b = "NativeViewFactory";
    }

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    public PlatformView create(Context context, int i16, Object obj) {
        o.g(context, "context");
        Map map = (Map) obj;
        m2.j(this.f260152b, "on create platformview, create params = " + map, null);
        String str = String.format("wx_platformview_%d", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
        o.f(str, "format(...)");
        this.f260153c = new MethodChannel(this.f260151a, str);
        Object obj2 = map != null ? map.get("anchor") : null;
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        MethodChannel methodChannel = this.f260153c;
        if (methodChannel == null) {
            o.o("channel");
            throw null;
        }
        u52.a aVar = new u52.a(context, i16, map, methodChannel, str3);
        new WeakReference(aVar);
        return aVar;
    }
}

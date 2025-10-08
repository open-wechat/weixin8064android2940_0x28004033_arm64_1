package pq;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;

/* loaded from: classes11.dex */
public final class o extends PlatformViewFactory {

    /* renamed from: a, reason: collision with root package name */
    public final BinaryMessenger f329766a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(BinaryMessenger messenger) {
        super(StandardMessageCodec.INSTANCE);
        kotlin.jvm.internal.o.g(messenger, "messenger");
        this.f329766a = messenger;
    }

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    public PlatformView create(Context context, int i16, Object obj) {
        String str = "com.tencent.xin.flutter.nativeEmoticonBoard.methodChannel." + i16;
        MethodChannel methodChannel = new MethodChannel(this.f329766a, str);
        m2.j("MicroMsg.EmoticonBoardNativeViewFactory", "created method channel: " + str, null);
        return new k(context, i16, methodChannel);
    }
}

package v84;

import com.tencent.pigeon.ting.TingAddItemsToListNotify;
import di5.p;
import gf5.jx;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a implements FlutterPlugin, TingAddItemsToListNotify {

    /* renamed from: d, reason: collision with root package name */
    public final p f380239d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f380240e;

    public a(p callback) {
        o.g(callback, "callback");
        this.f380239d = callback;
    }

    @Override // com.tencent.pigeon.ting.TingAddItemsToListNotify
    public void onAddItemsSuccess() {
        if (this.f380240e) {
            return;
        }
        this.f380240e = true;
        this.f380239d.invoke(null, Boolean.FALSE);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p06) {
        o.g(p06, "p0");
        TingAddItemsToListNotify.Companion companion = TingAddItemsToListNotify.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingAddItemsToListNotify.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p06) {
        o.g(p06, "p0");
        TingAddItemsToListNotify.Companion companion = TingAddItemsToListNotify.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingAddItemsToListNotify.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        if (this.f380240e) {
            return;
        }
        this.f380240e = true;
        this.f380239d.invoke(null, Boolean.TRUE);
    }

    @Override // com.tencent.pigeon.ting.TingAddItemsToListNotify
    public void onPickListSuccess(byte[] albumData) {
        o.g(albumData, "albumData");
        if (this.f380240e) {
            return;
        }
        this.f380240e = true;
        this.f380239d.invoke(new jx().parseFrom(albumData), Boolean.FALSE);
    }
}

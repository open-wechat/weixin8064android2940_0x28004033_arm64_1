package n52;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.live_multiplatform.LiveHybridBlueGiftNativeApi;
import com.tencent.pigeon.live_multiplatform.LiveMultiplatformTaskID;
import di5.l;
import dz0.na;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class c implements FlutterPlugin, LiveHybridBlueGiftNativeApi {

    /* renamed from: g */
    public static boolean f308923g;

    /* renamed from: d */
    public final Context f308924d;

    /* renamed from: e */
    public final tb2.e f308925e;

    /* renamed from: f */
    public final String f308926f;

    public c(Context context, tb2.e buContext) {
        o.g(context, "context");
        o.g(buContext, "buContext");
        this.f308924d = context;
        this.f308925e = buContext;
        this.f308926f = "LiveBlueGiftFlutterPlugin";
    }

    @Override // com.tencent.pigeon.live_multiplatform.LiveHybridBlueGiftNativeApi
    public void fetchBlueGiftCreate(String orderID, LiveMultiplatformTaskID taskID, l callback) {
        o.g(orderID, "orderID");
        o.g(taskID, "taskID");
        o.g(callback, "callback");
        m2.j(this.f308926f, "[fetchBlueGiftCreate] orderID = ".concat(orderID), null);
        kotlinx.coroutines.l.d(this.f308925e.f363005i, null, null, new a(this, orderID, callback, null), 3, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        m2.j(this.f308926f, "onAttachedToEngine", null);
        LiveHybridBlueGiftNativeApi.Companion companion = LiveHybridBlueGiftNativeApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        LiveHybridBlueGiftNativeApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        m2.j(this.f308926f, "onDetachedFromEngine", null);
        LiveHybridBlueGiftNativeApi.Companion companion = LiveHybridBlueGiftNativeApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        LiveHybridBlueGiftNativeApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // com.tencent.pigeon.live_multiplatform.LiveHybridBlueGiftNativeApi
    public void rememberHaveSignedGiveBlueGiftUserAgreement(LiveMultiplatformTaskID taskID) {
        o.g(taskID, "taskID");
        f308923g = true;
    }

    @Override // com.tencent.pigeon.live_multiplatform.LiveHybridBlueGiftNativeApi
    public void sendBlueGift(String itemID, LiveMultiplatformTaskID taskID, l callback) {
        o.g(itemID, "itemID");
        o.g(taskID, "taskID");
        o.g(callback, "callback");
        m2.j(this.f308926f, "[sendBlueGift] itemID = ".concat(itemID), null);
        kotlinx.coroutines.l.d(this.f308925e.f363005i, null, null, new b(this, itemID, callback, null), 3, null);
    }

    @Override // com.tencent.pigeon.live_multiplatform.LiveHybridBlueGiftNativeApi
    public void showSendPrizesHistory(LiveMultiplatformTaskID taskID) {
        o.g(taskID, "taskID");
        m2.j(this.f308926f, "[showSendPrizesHistory] ", null);
        ((j0) ((na) n0.c(na.class))).jd(this.f308924d, null, true);
    }
}

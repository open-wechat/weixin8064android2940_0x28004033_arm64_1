package ji2;

import com.tencent.pigeon.finder.FinderNPSFlutterAPI;
import com.tencent.pigeon.finder.FinderNPSNativeAPI;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import java.lang.ref.WeakReference;
import java.util.List;
import wq4.uc2;
import wq4.wc2;

/* loaded from: classes2.dex */
public final class j implements FlutterPlugin, FinderNPSNativeAPI {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f280225d;

    /* renamed from: e, reason: collision with root package name */
    public FinderNPSFlutterAPI f280226e;

    public j(WeakReference delegate) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f280225d = delegate;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        FinderNPSNativeAPI.Companion companion = FinderNPSNativeAPI.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        FinderNPSNativeAPI.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f280226e = new FinderNPSFlutterAPI(binaryMessenger2, null, 2, null);
    }

    @Override // com.tencent.pigeon.finder.FinderNPSNativeAPI
    public void onClickNPS(byte[] questionBuffer, byte[] answerBuffer, String inputText, List mutliAnswerIDs) {
        kotlin.jvm.internal.o.g(questionBuffer, "questionBuffer");
        kotlin.jvm.internal.o.g(answerBuffer, "answerBuffer");
        kotlin.jvm.internal.o.g(inputText, "inputText");
        kotlin.jvm.internal.o.g(mutliAnswerIDs, "mutliAnswerIDs");
        com.tencent.mm.protobuf.f from = new wc2().parseFrom(questionBuffer);
        kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderNpsSurveyQuestion");
        wc2 wc2Var = (wc2) from;
        com.tencent.mm.protobuf.f from2 = new uc2().parseFrom(answerBuffer);
        kotlin.jvm.internal.o.e(from2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderNpsSurveyAnswer");
        uc2 uc2Var = (uc2) from2;
        k kVar = (k) this.f280225d.get();
        if (kVar != null) {
            kVar.n1(wc2Var, uc2Var, inputText, mutliAnswerIDs);
        }
    }

    @Override // com.tencent.pigeon.finder.FinderNPSNativeAPI
    public void onCloseNPS() {
        k kVar = (k) this.f280225d.get();
        if (kVar != null) {
            kVar.onCloseNPS();
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        FinderNPSNativeAPI.Companion companion = FinderNPSNativeAPI.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        FinderNPSNativeAPI.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.f280226e = null;
    }
}

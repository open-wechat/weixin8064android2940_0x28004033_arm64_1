package ra3;

import bv4.n0;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.pluginsdk.model.app.w0;
import com.tencent.pigeon.flutter_music_chat.FlutterSendMusicToChatAction;
import com.tencent.pigeon.flutter_music_chat.SendMusicRequest;
import com.tencent.pigeon.flutter_music_chat.SendMusicResponse;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import rn0.q;
import y50.i0;

/* loaded from: classes9.dex */
public final class o implements FlutterSendMusicToChatAction, FlutterPlugin {
    @Override // com.tencent.pigeon.flutter_music_chat.FlutterSendMusicToChatAction
    public SendMusicResponse getChatUserName() {
        qa3.f fVar = ((a60.h) ((i0) n0.c(i0.class))).f1367e;
        String str = fVar != null ? ((w0) fVar).f178881a : null;
        if (str == null) {
            str = "";
        }
        return new SendMusicResponse(str);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        FlutterSendMusicToChatAction.Companion companion = FlutterSendMusicToChatAction.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        FlutterSendMusicToChatAction.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        FlutterSendMusicToChatAction.Companion companion = FlutterSendMusicToChatAction.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        FlutterSendMusicToChatAction.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // com.tencent.pigeon.flutter_music_chat.FlutterSendMusicToChatAction
    public void sendMusicToChat(SendMusicRequest request) {
        kotlin.jvm.internal.o.g(request, "request");
        q qVar = new q();
        qVar.f347435i = 76;
        qVar.f347423f = request.getSongName();
        qVar.f347427g = request.getSinger();
        String webUrl = request.getWebUrl();
        if (webUrl == null) {
            webUrl = "";
        }
        qVar.f347439j = webUrl;
        qVar.f347443k = "";
        String dataUrl = request.getDataUrl();
        if (dataUrl == null) {
            dataUrl = "";
        }
        qVar.U = dataUrl;
        qVar.V = "";
        qVar.f347415d = request.getAppid();
        com.tencent.mm.pluginsdk.ui.tools.i0 i0Var = new com.tencent.mm.pluginsdk.ui.tools.i0();
        i0Var.f181228b = request.getCoverUrl();
        i0Var.f181229c = request.getLyric();
        i0Var.f181242p = request.getMid();
        i0Var.f181234h = request.getSinger();
        i0Var.f181232f = request.getCoverUrl();
        qVar.f(i0Var);
        qa3.f fVar = ((a60.h) ((i0) n0.c(i0.class))).f1367e;
        if (fVar != null) {
            t0.I(q.i(qVar), qVar.f347415d, qVar.G, ((w0) fVar).f178881a, "", null);
        }
    }
}

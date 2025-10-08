package pv;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.pigeon.biz.BizTransferApi;
import com.tencent.pigeon.biz.BizTransferRequest;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.LinkedList;
import java.util.Map;
import wq4.km3;
import wq4.us3;

/* loaded from: classes6.dex */
public final class i3 implements FlutterPlugin, BizTransferApi {
    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        BizTransferApi.Companion companion = BizTransferApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizTransferApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        BizTransferApi.Companion companion = BizTransferApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizTransferApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // com.tencent.pigeon.biz.BizTransferApi
    public void transfer(BizTransferRequest request, di5.l callback) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(callback, "callback");
        TransferRequestInfo transferRequestInfo = new TransferRequestInfo();
        transferRequestInfo.f88494d = 2;
        transferRequestInfo.f88496f = request.getScope();
        transferRequestInfo.f88495e = request.getH5Url();
        us3 us3Var = new us3();
        us3Var.f411925d = request.getCgiUrl();
        String reqBody = request.getReqBody();
        if (reqBody == null) {
            reqBody = "";
        }
        us3Var.f411926e = reqBody;
        us3Var.f411929h = (int) request.getMethod();
        Map<String, String> reqHeaders = request.getReqHeaders();
        if (reqHeaders != null) {
            for (String str : reqHeaders.keySet()) {
                if (str != null) {
                    String str2 = reqHeaders.get(str);
                    if (str2 == null) {
                        str2 = "";
                    }
                    LinkedList linkedList = transferRequestInfo.f88498h.f411928g;
                    km3 km3Var = new km3();
                    km3Var.f403255d = str;
                    km3Var.f403256e = str2;
                    linkedList.push(km3Var);
                }
            }
        }
        transferRequestInfo.f88498h = us3Var;
        ((vk1.m) ((sj1.y) rg0.j1.s(sj1.y.class))).c(transferRequestInfo, new h3(callback));
    }
}

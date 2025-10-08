package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/j9;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
final class j9 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, final com.tencent.mm.ipcinvoker.r rVar) {
        Bundle data = (Bundle) obj;
        kotlin.jvm.internal.o.g(data, "data");
        byte[] byteArray = data.getByteArray("KEY_REQUEST_DATA");
        s44.d1 d1Var = new s44.d1();
        d1Var.parseFrom(byteArray);
        ResultReceiver resultReceiver = new ResultReceiver() { // from class: com.tencent.mm.plugin.webview.ui.tools.newjsapi.JsApiPublishTextState$JsSetStatusTask$invoke$setStatusCallback$1
            {
                super(null);
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i16, Bundle bundle) {
                super.onReceiveResult(i16, bundle);
                Bundle bundle2 = new Bundle();
                bundle2.putInt("KEY_RESULT_CODE", i16);
                bundle2.putParcelable("KEY_RESULT_DATA", bundle);
                com.tencent.mm.ipcinvoker.r rVar2 = rVar;
                if (rVar2 != null) {
                    rVar2.a(bundle2);
                }
            }
        };
        ((StatusThirdShareFeatureService) ((ja0.g0) bv4.n0.c(ja0.g0.class))).sa(com.tencent.mm.sdk.platformtools.a3.f181960a, d1Var, resultReceiver);
    }
}

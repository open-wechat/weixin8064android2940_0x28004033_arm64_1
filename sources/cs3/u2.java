package cs3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes4.dex */
public final class u2 {

    /* renamed from: a, reason: collision with root package name */
    public static final u2 f205855a = new u2();

    public final void a(Context context, String userName, String weAppId, String sessionFrom, int i16, String sendMessageTitle, String sendMessagePath, String sendMessageImg, String uxInfo, String subBusinessUsername) {
        SnsMethodCalculate.markStartTimeMs("doEnterChattingOnMainThread", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ServiceChatHelper");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(weAppId, "weAppId");
        kotlin.jvm.internal.o.g(sessionFrom, "sessionFrom");
        kotlin.jvm.internal.o.g(sendMessageTitle, "sendMessageTitle");
        kotlin.jvm.internal.o.g(sendMessagePath, "sendMessagePath");
        kotlin.jvm.internal.o.g(sendMessageImg, "sendMessageImg");
        kotlin.jvm.internal.o.g(uxInfo, "uxInfo");
        kotlin.jvm.internal.o.g(subBusinessUsername, "subBusinessUsername");
        x3.h(new s2(context, userName, weAppId, sessionFrom, i16, sendMessageTitle, sendMessagePath, sendMessageImg, uxInfo, subBusinessUsername));
        SnsMethodCalculate.markEndTimeMs("doEnterChattingOnMainThread", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ServiceChatHelper");
    }
}

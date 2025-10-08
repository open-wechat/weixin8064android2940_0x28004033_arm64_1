package gw;

import android.content.Context;
import com.tencent.mm.feature.chatbot.IChatBotAgreement$AgreementInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import ph5.b1;
import ph5.d0;

/* loaded from: classes7.dex */
public final class l extends e {

    /* renamed from: c, reason: collision with root package name */
    public final String f256458c;

    /* renamed from: d, reason: collision with root package name */
    public final int f256459d;

    /* renamed from: e, reason: collision with root package name */
    public final String f256460e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f256461f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, List agreements, String chatbotUsername, int i16, String enterSessionId) {
        super(context);
        o.g(context, "context");
        o.g(agreements, "agreements");
        o.g(chatbotUsername, "chatbotUsername");
        o.g(enterSessionId, "enterSessionId");
        this.f256458c = chatbotUsername;
        this.f256459d = i16;
        this.f256460e = enterSessionId;
        int iC = b1.c(d0.q(agreements, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC < 16 ? 16 : iC);
        for (Object obj : agreements) {
            linkedHashMap.put(Integer.valueOf(((IChatBotAgreement$AgreementInfo) obj).f62168d), obj);
        }
        this.f256461f = linkedHashMap;
    }
}

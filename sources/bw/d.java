package bw;

import com.tencent.mm.feature.chatbot.IChatBotAgreement$AgreementInfo;
import java.util.Comparator;

/* loaded from: classes7.dex */
public final class d implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((IChatBotAgreement$AgreementInfo) obj2).f62168d), Integer.valueOf(((IChatBotAgreement$AgreementInfo) obj).f62168d));
    }
}

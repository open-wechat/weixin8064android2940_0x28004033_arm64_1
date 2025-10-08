package bw;

import android.os.Bundle;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lbw/u;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "(Ljava/lang/String;)V", "feature-chatbot_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class u implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f18540d;

    public u(String chatbotUsername) {
        kotlin.jvm.internal.o.g(chatbotUsername, "$chatbotUsername");
        this.f18540d = chatbotUsername;
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle data = (Bundle) obj;
        kotlin.jvm.internal.o.g(data, "data");
        String string = data.getString("chatbotUsername");
        kotlin.jvm.internal.o.d(string);
        d0.Ma(this.f18540d, string, data.getInt("cmd"));
    }
}

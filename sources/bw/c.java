package bw;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.feature.chatbot.IChatBotAgreement$AgreementInfo;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IChatBotAgreement$AgreementInfo f18452d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gw.m f18453e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f18454f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f18455g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Activity f18456h;

    public c(IChatBotAgreement$AgreementInfo iChatBotAgreement$AgreementInfo, gw.m mVar, g gVar, String str, Activity activity) {
        this.f18452d = iChatBotAgreement$AgreementInfo;
        this.f18453e = mVar;
        this.f18454f = gVar;
        this.f18455g = str;
        this.f18456h = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/chatbot/ChatBotAgreementService$attachAgreementEntriesToLayout$2$clickSpan$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        IChatBotAgreement$AgreementInfo agreement = this.f18452d;
        if (!agreement.f62173i) {
            this.f18453e.f256466h = false;
            view.invalidate();
            g gVar = this.f18454f;
            gVar.getClass();
            String username = this.f18455g;
            kotlin.jvm.internal.o.g(username, "username");
            kotlin.jvm.internal.o.g(agreement, "agreement");
            gVar.da(username, ph5.b0.c(agreement), true);
        }
        m1 m1Var = (m1) bv4.n0.c(m1.class);
        ((d0) m1Var).Ba(this.f18456h, agreement.f62170f);
        ie0.a.h(this, "com/tencent/mm/feature/chatbot/ChatBotAgreementService$attachAgreementEntriesToLayout$2$clickSpan$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

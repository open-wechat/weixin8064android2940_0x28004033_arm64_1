package gw;

import android.content.Context;
import android.view.View;
import bv4.n0;
import bw.d0;
import bw.m1;
import com.tencent.mm.R;
import com.tencent.mm.feature.chatbot.IChatBotAgreement$AgreementInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import lq1.v;

/* loaded from: classes7.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IChatBotAgreement$AgreementInfo f256454d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f256455e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m1 f256456f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f256457g;

    public k(IChatBotAgreement$AgreementInfo iChatBotAgreement$AgreementInfo, Context context, m1 m1Var, l lVar) {
        this.f256454d = iChatBotAgreement$AgreementInfo;
        this.f256455e = context;
        this.f256456f = m1Var;
        this.f256457g = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/chatbot/widget/PrivacyAgreementDialog$build$spanContent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        IChatBotAgreement$AgreementInfo iChatBotAgreement$AgreementInfo = this.f256454d;
        String string = iChatBotAgreement$AgreementInfo != null ? iChatBotAgreement$AgreementInfo.f62170f : null;
        Context context = this.f256455e;
        if (string == null) {
            string = context.getString(R.string.n5x);
            o.f(string, "getString(...)");
        }
        ((d0) this.f256456f).Ba(context, string);
        StringBuilder sb6 = new StringBuilder("reportPrivateClick ");
        l lVar = this.f256457g;
        String str = lVar.f256458c;
        sb6.append(str);
        sb6.append(", ");
        int i16 = lVar.f256459d;
        sb6.append(i16);
        sb6.append(", ");
        String str2 = lVar.f256460e;
        sb6.append(str2);
        m2.j("MicroMsg.PrivacyAgreementDialog", sb6.toString(), null);
        HashMap map = new HashMap();
        map.put("chat_name", str);
        map.put("enter_type", Integer.valueOf(i16));
        map.put("enter_sessionid", str2);
        map.put("view_id", "yuanbao_private_detail");
        ((kq1.a) ((v) n0.c(v.class))).lc("view_clk", map, 34004);
        ie0.a.h(this, "com/tencent/mm/feature/chatbot/widget/PrivacyAgreementDialog$build$spanContent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

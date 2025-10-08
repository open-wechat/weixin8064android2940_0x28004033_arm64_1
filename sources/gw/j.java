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
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IChatBotAgreement$AgreementInfo f256450d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f256451e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m1 f256452f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f256453g;

    public j(IChatBotAgreement$AgreementInfo iChatBotAgreement$AgreementInfo, Context context, m1 m1Var, l lVar) {
        this.f256450d = iChatBotAgreement$AgreementInfo;
        this.f256451e = context;
        this.f256452f = m1Var;
        this.f256453g = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/chatbot/widget/PrivacyAgreementDialog$build$spanContent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        IChatBotAgreement$AgreementInfo iChatBotAgreement$AgreementInfo = this.f256450d;
        String string = iChatBotAgreement$AgreementInfo != null ? iChatBotAgreement$AgreementInfo.f62170f : null;
        Context context = this.f256451e;
        if (string == null) {
            string = context.getString(R.string.f46812n62);
            o.f(string, "getString(...)");
        }
        ((d0) this.f256452f).Ba(context, string);
        StringBuilder sb6 = new StringBuilder("reportServiceClick ");
        l lVar = this.f256453g;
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
        map.put("view_id", "yuanbao_service_detail");
        ((kq1.a) ((v) n0.c(v.class))).lc("view_clk", map, 34004);
        ie0.a.h(this, "com/tencent/mm/feature/chatbot/widget/PrivacyAgreementDialog$build$spanContent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

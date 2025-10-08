package v24;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.subapp.ui.friend.FMessageConversationUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import nt0.b2;
import nt0.n8;
import tw4.e1;
import yv0.w;

/* loaded from: classes7.dex */
public class i implements gr.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dq4.r f377935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d3 f377936e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f377937f;

    public i(n nVar, dq4.r rVar, d3 d3Var) {
        this.f377937f = nVar;
        this.f377935d = rVar;
        this.f377936e = d3Var;
    }

    @Override // gr.e
    public void a(boolean z16, boolean z17, String str, String str2) {
        n nVar = this.f377937f;
        dq4.r rVar = this.f377935d;
        if (z16) {
            if (x8.K0(str)) {
                m2.s("MicroMsg.FMessageConversationUI", "addContact respUsername is empty", null);
                g0.INSTANCE.y(931, 21);
            }
            d3 d3VarN = ((o3) n8.b().r()).n(rVar.f215593a, true);
            if (((int) d3VarN.f61774x2) == 0) {
                boolean zK0 = x8.K0(str);
                d3 d3Var = this.f377936e;
                if (!zK0) {
                    d3Var.c2(str);
                }
                if (!((o3) n8.b().r()).h0(d3Var)) {
                    m2.e("MicroMsg.FMessageConversationUI", "canAddContact fail, insert fail", null);
                    return;
                }
                d3VarN = d3Var;
            }
            b2.k0(d3VarN);
            w.aa().m1(rVar.f215593a, 1);
            Context context = nVar.f377961o;
            e1.S(context, context.getString(R.string.f45980i8));
            String str3 = rVar.f215593a;
            if (nVar.f377961o instanceof FMessageConversationUI) {
                x3.i(new l(nVar, str3), 200L);
            }
        } else {
            if (!z17) {
                m2.e("MicroMsg.FMessageConversationUI", "canAddContact fail, username = " + rVar.f215593a, null);
                return;
            }
            w.aa().m1(rVar.f215593a, 2);
        }
        nVar.notifyDataSetChanged();
    }
}

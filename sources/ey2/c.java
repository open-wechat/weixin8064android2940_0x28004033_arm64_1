package ey2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardBackUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.c2;
import java.util.ArrayList;
import java.util.Collections;
import wq4.o45;
import wq4.p96;

/* loaded from: classes4.dex */
public class c implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a */
    public final /* synthetic */ ay2.k f224521a;

    /* renamed from: b */
    public final /* synthetic */ HoneyPayCardBackUI f224522b;

    public c(HoneyPayCardBackUI honeyPayCardBackUI, ay2.k kVar) {
        this.f224522b = honeyPayCardBackUI;
        this.f224521a = kVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Throwable {
        o45 o45Var = this.f224521a.f10324r;
        p96 p96Var = o45Var.f406271m;
        HoneyPayCardBackUI honeyPayCardBackUI = this.f224522b;
        honeyPayCardBackUI.f133802p = p96Var;
        honeyPayCardBackUI.f133796g.setImageDrawable(fv4.a.e(honeyPayCardBackUI.getResources(), R.raw.honey_pay_bank_logo, 0.0f));
        if (!x8.K0(o45Var.f406274p)) {
            honeyPayCardBackUI.f133796g.b(o45Var.f406274p, 0, 0, R.raw.honey_pay_bank_logo);
        }
        honeyPayCardBackUI.f133799m.setText(o45Var.f406272n);
        com.tencent.mm.wallet_core.ui.r1.v0(honeyPayCardBackUI.f133800n, o45Var.f406267f, 10);
        honeyPayCardBackUI.f133797h.setText(dy2.h.a(o45Var.f406268g));
        honeyPayCardBackUI.f133798i.setText(honeyPayCardBackUI.getString(R.string.fxa, c2.b() + dy2.h.a(o45Var.f406269h)));
        dy2.h.h(honeyPayCardBackUI, o45Var.f406270i, honeyPayCardBackUI.f133801o, 1, honeyPayCardBackUI.f133802p);
        View viewFindViewById = honeyPayCardBackUI.findViewById(R.id.h21);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardBackUI", "updateView", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayCardDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardBackUI", "updateView", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayCardDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}

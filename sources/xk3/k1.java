package xk3;

import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitSelectBankUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.q13;
import wq4.sc;

/* loaded from: classes4.dex */
public class k1 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a */
    public final /* synthetic */ vk3.g f424487a;

    /* renamed from: b */
    public final /* synthetic */ BankRemitSelectBankUI f424488b;

    public k1(BankRemitSelectBankUI bankRemitSelectBankUI, vk3.g gVar) {
        this.f424488b = bankRemitSelectBankUI;
        this.f424487a = gVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String str2;
        ArrayList arrayList = new ArrayList();
        q13 q13Var = this.f424487a.f383949s;
        LinkedList<sc> linkedList = q13Var.f407919g;
        LinkedList<sc> linkedList2 = q13Var.f407918f;
        wk3.b bVar = new wk3.b();
        if (linkedList != null && !linkedList.isEmpty()) {
            m2.j("MicroMsg.BankRemitSelectBankUI", "freq card count: %s", Integer.valueOf(linkedList2.size()));
            for (sc scVar : linkedList) {
                vw4.n nVar = new vw4.n();
                nVar.f387047a = "\u2606";
                nVar.f387048b = scVar;
                arrayList.add(nVar);
            }
        }
        if (linkedList2 != null && !linkedList2.isEmpty()) {
            m2.j("MicroMsg.BankRemitSelectBankUI", "card count: %s", Integer.valueOf(linkedList2.size()));
            Collections.sort(linkedList2, bVar);
            for (sc scVar2 : linkedList2) {
                if (!x8.K0(scVar2.f409781e)) {
                    if (x8.K0(scVar2.f409789p)) {
                        str2 = "" + wk3.a.b(scVar2.f409781e, '#', true);
                    } else {
                        m2.j("MicroMsg.BankRemitSelectBankUI", "use sort pingyin: %s", scVar2.f409789p);
                        str2 = "" + scVar2.f409789p.toUpperCase().charAt(0);
                    }
                    vw4.n nVar2 = new vw4.n();
                    nVar2.f387047a = str2;
                    nVar2.f387048b = scVar2;
                    arrayList.add(nVar2);
                }
            }
        }
        this.f424488b.f147229f.e(arrayList);
    }
}

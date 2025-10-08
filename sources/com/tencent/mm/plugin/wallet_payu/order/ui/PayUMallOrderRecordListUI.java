package com.tencent.mm.plugin.wallet_payu.order.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.minigame.r;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.order.ui.MallOrderRecordListUI;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import je0.c;
import ng4.a;
import ng4.b;
import ud3.m;
import ud3.o;
import wq4.du4;
import wq4.iv4;
import wq4.rv4;

/* loaded from: classes10.dex */
public class PayUMallOrderRecordListUI extends MallOrderRecordListUI {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f171238s = 0;

    @Override // com.tencent.mm.plugin.order.ui.MallOrderRecordListUI
    public void L6() {
        addSceneEndListener(r.CTRL_INDEX);
        addSceneEndListener(1544);
    }

    @Override // com.tencent.mm.plugin.order.ui.MallOrderRecordListUI
    public void M6(String str, String str2, int i16) {
        doSceneProgress(new b(str));
    }

    @Override // com.tencent.mm.plugin.order.ui.MallOrderRecordListUI
    public void N6() {
        doSceneProgress(new a(10, this.f144056n));
    }

    @Override // com.tencent.mm.plugin.order.ui.MallOrderRecordListUI
    public String O6(int i16) {
        Locale locale = Locale.ENGLISH;
        return r1.q(i16, new SimpleDateFormat("dd MMMM", locale), new SimpleDateFormat("dd MMMM yyyy", locale));
    }

    @Override // com.tencent.mm.plugin.order.ui.MallOrderRecordListUI
    public void R6() {
        removeSceneEndListener(r.CTRL_INDEX);
        removeSceneEndListener(1544);
    }

    @Override // com.tencent.mm.plugin.order.ui.MallOrderRecordListUI, com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof a) {
            a aVar = (a) n1Var;
            LinkedList linkedList = ((iv4) aVar.f311193e.f66621b.f66604a).f401908f;
            LinkedList linkedList2 = new LinkedList();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                rv4 rv4Var = (rv4) it.next();
                o oVar = new o();
                oVar.f372448q = rv4Var.f409342p;
                oVar.f372449r = rv4Var.f409343q;
                oVar.f372450s = rv4Var.f409344r;
                oVar.f372441g = rv4Var.f409336g;
                oVar.f372444m = rv4Var.f409339m;
                oVar.f372440f = rv4Var.f409335f;
                oVar.f372447p = "0";
                oVar.f372443i = rv4Var.f409338i;
                oVar.f372446o = rv4Var.f409341o;
                oVar.f372453v = 1;
                oVar.f372452u = rv4Var.f409346t;
                oVar.f372451t = rv4Var.f409345s;
                oVar.f372445n = rv4Var.f409340n;
                oVar.f372439e = rv4Var.f409334e;
                oVar.f372442h = rv4Var.f409337h;
                oVar.f372438d = rv4Var.f409333d;
                linkedList2.add(oVar);
            }
            Q6(linkedList2);
            int size = ((ArrayList) this.f144053h).size();
            this.f144055m = size;
            com.tencent.mm.modelbase.o oVar2 = aVar.f311193e;
            this.f144054i = ((iv4) oVar2.f66621b.f66604a).f401906d > size;
            this.f144052g.notifyDataSetChanged();
            int i18 = ((iv4) oVar2.f66621b.f66604a).f401906d;
            this.f144050e.post(new og4.a(this));
            this.f144059q = false;
        } else if (n1Var instanceof m) {
            f fVar = ((m) n1Var).f372436e.f66620a.f66594a;
            if (((du4) fVar).f397641d == 2) {
                List list = this.f144053h;
                if (list != null) {
                    ((ArrayList) list).clear();
                }
                this.f144055m = 0;
                this.f144054i = false;
                this.f144051f.b();
            } else {
                String str2 = ((du4) fVar).f397642e;
                if (!x8.K0(str2)) {
                    Iterator it5 = ((ArrayList) this.f144053h).iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        o oVar3 = (o) it5.next();
                        if (str2.equals(oVar3.f372438d)) {
                            ((ArrayList) this.f144053h).remove(oVar3);
                            this.f144055m = ((ArrayList) this.f144053h).size();
                            break;
                        }
                    }
                }
            }
            this.f144050e.post(new og4.b(this));
        }
        if (this.f144055m > 0 || ((ArrayList) this.f144053h).size() != 0) {
            showOptionMenu(true);
            View viewFindViewById = findViewById(R.id.dfu);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet_payu/order/ui/PayUMallOrderRecordListUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet_payu/order/ui/PayUMallOrderRecordListUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            showOptionMenu(false);
            View viewFindViewById2 = findViewById(R.id.dfu);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_payu/order/ui/PayUMallOrderRecordListUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/wallet_payu/order/ui/PayUMallOrderRecordListUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return true;
    }
}

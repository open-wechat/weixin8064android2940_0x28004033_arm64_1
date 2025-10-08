package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import wq4.b50;
import wq4.em3;

/* loaded from: classes10.dex */
public class cl implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f138150a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138151b;

    public cl(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, String str) {
        this.f138151b = luckyMoneyPickEnvelopeUI;
        this.f138150a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "do confirm errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = this.f138151b;
        Dialog dialog = luckyMoneyPickEnvelopeUI.C;
        if (dialog != null) {
            dialog.dismiss();
        }
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            com.tencent.mm.wallet_core.ui.r1.M(luckyMoneyPickEnvelopeUI.getContext(), fVar.f66522c);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "retcode: %s", Integer.valueOf(((b50) fVar.f66523d).f395312d));
        b50 b50Var = (b50) fVar.f66523d;
        if (b50Var.f395312d != 0) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(b50Var.f395313e)) {
                return null;
            }
            com.tencent.mm.wallet_core.ui.r1.O(luckyMoneyPickEnvelopeUI.getContext(), ((b50) fVar.f66523d).f395313e);
            return null;
        }
        List list = luckyMoneyPickEnvelopeUI.f137874u;
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        boolean z16 = false;
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            em emVar = (em) it.next();
            if (emVar.f138238b.f398298f.equals(this.f138150a)) {
                arrayList.remove(emVar);
                break;
            }
            i16++;
        }
        if (((ArrayList) list).isEmpty()) {
            View view = luckyMoneyPickEnvelopeUI.f137873t;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$17", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$17", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = luckyMoneyPickEnvelopeUI.f137861i;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$17", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$17", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = luckyMoneyPickEnvelopeUI.f137866p;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$17", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$17", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "doDeleteShowSource: %s", Integer.valueOf(i16));
        if (i16 <= 0) {
            return null;
        }
        if (i16 != ((ArrayList) list).size()) {
            luckyMoneyPickEnvelopeUI.f137865o.notifyItemRemoved(i16);
            luckyMoneyPickEnvelopeUI.f137872s.notifyItemRemoved(i16);
            em emVar2 = (em) ((ArrayList) list).get(i16);
            em3 em3Var = emVar2.f138238b;
            if (em3Var.f398301i != 1 && em3Var.f398305p != 1 && !luckyMoneyPickEnvelopeUI.W6(em3Var.f398298f)) {
                z16 = true;
            }
            emVar2.f138237a = z16;
            if (z16) {
                luckyMoneyPickEnvelopeUI.f137876w = i16;
            } else {
                luckyMoneyPickEnvelopeUI.f137876w = -1;
            }
            luckyMoneyPickEnvelopeUI.d7(i16, z16);
            luckyMoneyPickEnvelopeUI.h7();
            return null;
        }
        luckyMoneyPickEnvelopeUI.f137865o.notifyItemRemoved(i16);
        luckyMoneyPickEnvelopeUI.f137872s.notifyItemRemoved(i16);
        luckyMoneyPickEnvelopeUI.f137876w = -1;
        if (((ArrayList) list).size() == 1) {
            LuckyMoneyEnvelopeTouchRecyclerView luckyMoneyEnvelopeTouchRecyclerView = luckyMoneyPickEnvelopeUI.f137863m;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(luckyMoneyEnvelopeTouchRecyclerView, arrayList5.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$17", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "Undefined", "scrollToPosition", "(I)V");
            luckyMoneyEnvelopeTouchRecyclerView.Z0(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(luckyMoneyEnvelopeTouchRecyclerView, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$17", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "Undefined", "scrollToPosition", "(I)V");
            ((em) ((ArrayList) list).get(0)).f138237a = true;
            luckyMoneyPickEnvelopeUI.f137876w = 0;
            luckyMoneyPickEnvelopeUI.d7(0, true);
        } else {
            LuckyMoneyEnvelopeTouchRecyclerView luckyMoneyEnvelopeTouchRecyclerView2 = luckyMoneyPickEnvelopeUI.f137863m;
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList6.add(Integer.valueOf(i16 - 1));
            Collections.reverse(arrayList6);
            ie0.a.d(luckyMoneyEnvelopeTouchRecyclerView2, arrayList6.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$17", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "Undefined", "scrollToPosition", "(I)V");
            luckyMoneyEnvelopeTouchRecyclerView2.Z0(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(luckyMoneyEnvelopeTouchRecyclerView2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$17", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "Undefined", "scrollToPosition", "(I)V");
        }
        luckyMoneyPickEnvelopeUI.f137863m.postDelayed(new bl(this), 100L);
        return null;
    }
}

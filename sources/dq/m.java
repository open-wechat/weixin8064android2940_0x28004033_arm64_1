package dq;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f215370d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f215371e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, q qVar) {
        super(0);
        this.f215370d = oVar;
        this.f215371e = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        o oVar = this.f215370d;
        com.tencent.mm.view.manager.h hVar = (com.tencent.mm.view.manager.h) oVar.f215376b;
        final com.tencent.mm.view.manager.d dVar = hVar.f200311d;
        q qVar = this.f215371e;
        dVar.f200293s = qVar;
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "onUpdateData: group size %s", Integer.valueOf(qVar.f215385a.size()));
        if (((q) dVar.f200293s).f215385a.size() > 0) {
            t0 t0Var = (t0) ((q) dVar.f200293s).f215385a.get(0);
            if (t0Var instanceof c1) {
                c1 c1Var = (c1) t0Var;
                dVar.f200299y = c1Var;
                dVar.N.f271878e = c1Var.f215318e.f215312d;
            } else {
                dVar.f200299y = null;
            }
            if (((q) dVar.f200293s).f215387c.size() != 1 || dVar.f200299y == null) {
                dVar.f200288n.setVisibility(0);
            } else {
                dVar.f200288n.setVisibility(8);
            }
        }
        ArrayList data = ((q) dVar.f200293s).f215387c;
        gq.e1 e1Var = dVar.f200290p;
        e1Var.getClass();
        kotlin.jvm.internal.o.g(data, "data");
        ArrayList arrayList = e1Var.f255192e;
        arrayList.clear();
        arrayList.addAll(data);
        if (e1Var.f255195h != null) {
            Iterator it = arrayList.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (kotlin.jvm.internal.o.b(((y0) it.next()).f215414a.c(), e1Var.f255195h)) {
                    break;
                }
                i16++;
            }
            if (i16 < 0) {
                i16 = 0;
            }
            e1Var.w(i16);
        }
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyTabAdapter", "update %s, %s", Integer.valueOf(arrayList.size()), Integer.valueOf(data.size()));
        ArrayList models = ((q) dVar.f200293s).f215385a;
        gq.w wVar = dVar.f200281g;
        wVar.getClass();
        kotlin.jvm.internal.o.g(models, "models");
        ArrayList arrayList2 = wVar.f255281m;
        arrayList2.clear();
        arrayList2.addAll(models);
        dVar.P.f271902j = dVar.f200291q.f215348l ? 1 : 0;
        int i17 = dVar.f200278d;
        int i18 = 0;
        while (true) {
            if (i18 < ((q) dVar.f200293s).f215386b.size()) {
                if (((r) ((q) dVar.f200293s).f215386b.get(i18)).a(dVar.f200277c)) {
                    if (x8.K0(dVar.f200274J)) {
                        i17 = i18;
                        break;
                    }
                    i17 = i18;
                }
                if (!x8.K0(dVar.f200274J) && ((r) ((q) dVar.f200293s).f215386b.get(i18)).a(dVar.f200274J)) {
                    break;
                }
                i18++;
            } else {
                break;
            }
        }
        i18 = -1;
        if (!x8.K0(dVar.f200274J) && i18 != -1) {
            dVar.f200277c = dVar.f200274J;
            i17 = i18;
        }
        if (hVar.f200310c) {
            RecyclerView recyclerView = dVar.f200280f;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(Integer.valueOf(i17));
            Collections.reverse(arrayList3);
            ie0.a.d(recyclerView, arrayList3.toArray(), "com/tencent/mm/view/manager/SmileyPanelManager$2", "onUpdateData", "(Lcom/tencent/mm/emoji/model/panel/IEmojiPanelData;)V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/view/manager/SmileyPanelManager$2", "onUpdateData", "(Lcom/tencent/mm/emoji/model/panel/IEmojiPanelData;)V", "Undefined", "scrollToPosition", "(I)V");
            dVar.i(i17, false);
            if (i17 < ((q) dVar.f200293s).f215385a.size()) {
                ((t0) ((q) dVar.f200293s).f215385a.get(i17)).e();
                hVar.f200310c = false;
            }
        } else if (!dVar.f200283i.f264325j && dVar.f200293s != null) {
            RecyclerView recyclerView2 = dVar.f200280f;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(Integer.valueOf(i17));
            Collections.reverse(arrayList4);
            ie0.a.d(recyclerView2, arrayList4.toArray(), "com/tencent/mm/view/manager/SmileyPanelManager", "checkTabSelected", "(I)V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView2.Z0(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(recyclerView2, "com/tencent/mm/view/manager/SmileyPanelManager", "checkTabSelected", "(I)V", "Undefined", "scrollToPosition", "(I)V");
            if (i17 >= 0 && i17 < ((q) dVar.f200293s).f215386b.size()) {
                final int i19 = ((q) dVar.f200293s).f215388d + i17;
                if (dVar.f200288n != null) {
                    e1Var.w(i19);
                    dVar.f200288n.post(new Runnable() { // from class: com.tencent.mm.view.manager.d$$a
                        @Override // java.lang.Runnable
                        public final void run() {
                            RecyclerView recyclerView3 = dVar.f200288n;
                            ArrayList arrayList5 = new ArrayList();
                            ThreadLocal threadLocal3 = je0.c.f279565a;
                            arrayList5.add(Integer.valueOf(i19));
                            Collections.reverse(arrayList5);
                            ie0.a.d(recyclerView3, arrayList5.toArray(), "com/tencent/mm/view/manager/SmileyPanelManager", "lambda$checkTabSelected$1", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
                            recyclerView3.b1(((Integer) arrayList5.get(0)).intValue());
                            ie0.a.f(recyclerView3, "com/tencent/mm/view/manager/SmileyPanelManager", "lambda$checkTabSelected$1", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
                        }
                    });
                }
                dVar.k(i17);
            }
        }
        androidx.recyclerview.widget.c0 c0Var = oVar.f215379e;
        if (c0Var != null) {
            c0Var.a(new k(oVar));
        }
        androidx.recyclerview.widget.c0 c0Var2 = oVar.f215380f;
        if (c0Var2 != null) {
            c0Var2.a(new l(oVar));
        }
        m2.j("MicroMsg.EmojiPanelData", "updateData: end", null);
        oVar.f215381g = false;
        if (oVar.f215382h) {
            oVar.f215382h = false;
            oVar.b();
        }
        return oh5.f0.f319900a;
    }
}

package n10;

import androidx.recyclerview.widget.LinearLayoutManager;
import c75.r;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m10.h;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ g f308106d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar) {
        super(1);
        this.f308106d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        e15.a state = (e15.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof f15.d)) {
            List list = state.f217733f;
            boolean z16 = ((ArrayList) list).size() > 1;
            g gVar = this.f308106d;
            oj.p0(gVar.I3().l().getPaint());
            gVar.I3().l().setText(!z16 ? gVar.getContext().getString(R.string.nu6) : gVar.getContext().getString(R.string.nu9));
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            ArrayList arrayList3 = (ArrayList) list;
            Iterator it = arrayList3.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                arrayList2.add(new m10.a((String) next, !(i16 == arrayList3.size() - 1)));
                i16 = i17;
            }
            arrayList.addAll(arrayList2);
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.feature.forward.uic.ForwardMsgPreviewHeaderUIC$preViewPreViewDialogBuilderItemConverts$1
                @Override // c75.s
                public r getItemConvert(int type) {
                    return new h();
                }
            }, arrayList, false);
            gVar.I3().b().setLayoutManager(new LinearLayoutManager(gVar.getContext(), 1, false));
            gVar.I3().b().setAdapter(wxRecyclerAdapter);
            gVar.I3().c().getViewTreeObserver().addOnGlobalLayoutListener(new c(gVar));
        }
        return oh5.f0.f319900a;
    }
}

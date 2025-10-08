package e45;

import android.content.Intent;
import androidx.recyclerview.widget.LinearLayoutManager;
import c75.r;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m10.h;

/* loaded from: classes3.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i1 f218520d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(i1 i1Var) {
        super(1);
        this.f218520d = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        e15.a state = (e15.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        List list = state.f217733f;
        i1 i1Var = this.f218520d;
        if (dVar != null && (dVar instanceof f15.d)) {
            ((ArrayList) list).size();
            oj.p0(i1Var.I3().l().getPaint());
            i1Var.I3().l().setText(i1Var.getContext().getString(R.string.ob3));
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
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.ui.transmit.uic.VoIPMsgPreviewHeaderUIC$preViewPreViewDialogBuilderItemConverts$1
                @Override // c75.s
                public r getItemConvert(int type) {
                    return new h();
                }
            }, arrayList, false);
            i1Var.I3().b().setLayoutManager(new LinearLayoutManager(i1Var.getContext(), 1, false));
            i1Var.I3().b().setAdapter(wxRecyclerAdapter);
            i1Var.I3().d().setVisibility(8);
            i1Var.I3().a().setText(i1Var.getContext().getString(R.string.naa));
            i1Var.I3().a().setIcon(R.raw.icon_filled_voice_call);
            i1Var.I3().c().getViewTreeObserver().addOnGlobalLayoutListener(new e1(i1Var));
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof f15.c)) {
            Intent intent = new Intent();
            intent.putExtra("Select_Conv_User", x8.c1(list, ","));
            i1Var.getActivity().setResult(-1, intent);
            i1Var.getActivity().finish();
        }
        return oh5.f0.f319900a;
    }
}

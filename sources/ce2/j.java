package ce2;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.i35;

/* loaded from: classes.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f23203d;

    public j(t tVar) {
        this.f23203d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC$initLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f23203d;
        if (((Boolean) ((oh5.n) tVar.f23216d).getValue()).booleanValue()) {
            boolean z16 = false;
            tVar.f23235z = new o3(tVar.getActivity(), 0, 2);
            View viewInflate = View.inflate(tVar.getActivity(), R.layout.f44996au1, null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.ir5);
            textView.setText(tVar.getString(R.string.d9o));
            oj.o0(textView.getPaint(), 0.8f);
            View viewFindViewById = viewInflate.findViewById(R.id.f42120ir2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new p(tVar));
            }
            o3 o3Var = tVar.f23235z;
            if (o3Var != null) {
                o3Var.r(viewInflate);
            }
            RecyclerView recyclerView = new RecyclerView(tVar.getActivity(), null);
            recyclerView.setHasFixedSize(true);
            recyclerView.setLayoutManager(new LinearLayoutManager(tVar.getActivity(), 1, false));
            e eVar = new e();
            LinkedList linkedList = new LinkedList();
            b bVar = new b(tVar.getString(R.string.d8r), tVar.getString(R.string.d8s), 1, false);
            b bVar2 = new b(tVar.getString(R.string.d8t), tVar.getString(R.string.d8w), 2, false);
            i35 i35Var = (i35) tVar.C.getCustom(3);
            if (i35Var != null && i35Var.getInteger(0) == 1) {
                bVar.f23187d = true;
            }
            i35 i35Var2 = (i35) tVar.C.getCustom(3);
            if (i35Var2 != null && i35Var2.getInteger(0) == 2) {
                bVar2.f23187d = true;
            }
            linkedList.add(bVar);
            linkedList.add(bVar2);
            eVar.f23197d = linkedList;
            eVar.f23198e = new q(tVar);
            recyclerView.setAdapter(eVar);
            o3 o3Var2 = tVar.f23235z;
            if (o3Var2 != null) {
                o3Var2.j(recyclerView);
            }
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = nk.c(a3.f181960a);
            }
            o3 o3Var3 = tVar.f23235z;
            if (o3Var3 != null) {
                o3Var3.A();
            }
            Activity context = tVar.getContext();
            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (mMActivity != null && j45.t.b(mMActivity)) {
                z16 = true;
            }
            if (z16) {
                o3 o3Var4 = tVar.f23235z;
                if (o3Var4 != null) {
                    o3Var4.t(nk.b(tVar.getContext()).y);
                }
                o3 o3Var5 = tVar.f23235z;
                if (o3Var5 != null && (i16 = nk.b(tVar.getContext()).y) != 0) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) o3Var5.f198538g.getLayoutParams();
                    layoutParams2.width = i16;
                    o3Var5.f198538g.setLayoutParams(layoutParams2);
                    o3Var5.f198538g.invalidate();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC$initLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

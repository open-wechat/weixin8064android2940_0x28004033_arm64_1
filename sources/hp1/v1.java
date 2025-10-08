package hp1;

import android.graphics.Typeface;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import wq4.ws;

/* loaded from: classes10.dex */
public class v1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f264109a;

    public v1(CollectMainUI collectMainUI) {
        this.f264109a = collectMainUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        CollectMainUI collectMainUI = this.f264109a;
        if (collectMainUI.isFinishing() || collectMainUI.isDestroyed()) {
            return null;
        }
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            collectMainUI.M1 = (ws) fVar.f66523d;
            com.tencent.mm.ui.widget.dialog.o3 o3Var = collectMainUI.J1;
            if (o3Var == null || !o3Var.h()) {
                com.tencent.mm.ui.widget.dialog.o3 o3Var2 = new com.tencent.mm.ui.widget.dialog.o3(collectMainUI, 1, 3, false);
                collectMainUI.J1 = o3Var2;
                o3Var2.f198538g.setFocusable(false);
                com.tencent.mm.ui.widget.dialog.o3 o3Var3 = collectMainUI.J1;
                ws wsVar = collectMainUI.M1;
                o3Var3.m(wsVar.f413669g.f413131d, wsVar.f413670h.f413131d);
                TextView textView = new TextView(collectMainUI);
                textView.setPadding(is4.a.b(collectMainUI, 24), is4.a.b(collectMainUI, 40), is4.a.b(collectMainUI, 24), is4.a.b(collectMainUI, 24));
                textView.setTextSize(1, is4.a.q(collectMainUI.getContext()) * 17.0f);
                textView.setTypeface(Typeface.DEFAULT_BOLD);
                textView.setTextColor(collectMainUI.getResources().getColor(R.color.FG_0));
                textView.setText(collectMainUI.M1.f413666d);
                collectMainUI.J1.s(textView);
                RecyclerView recyclerView = new RecyclerView(collectMainUI, null);
                if (collectMainUI.L1 == null) {
                    ep1.y yVar = new ep1.y(collectMainUI, collectMainUI.M1.f413668f);
                    collectMainUI.L1 = yVar;
                    yVar.f222913e = collectMainUI.M1.f413667e;
                    yVar.f222916h = collectMainUI;
                }
                recyclerView.setFocusable(false);
                recyclerView.setAdapter(collectMainUI.L1);
                recyclerView.setLayoutManager(new LinearLayoutManager(collectMainUI));
                recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                collectMainUI.J1.j(recyclerView);
                collectMainUI.L1.f222915g = new q0(collectMainUI);
                s0 s0Var = new s0(collectMainUI);
                u0 u0Var = new u0(collectMainUI);
                collectMainUI.J1.b(false);
                com.tencent.mm.ui.widget.dialog.o3 o3Var4 = collectMainUI.J1;
                o3Var4.D = s0Var;
                o3Var4.E = u0Var;
                o3Var4.A();
                collectMainUI.S1 = collectMainUI.J1.f198538g.getMeasuredHeight();
            }
        }
        return Boolean.TRUE;
    }
}

package fo1;

import android.view.View;
import android.widget.TextView;
import aw0.b3;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import gb0.i1;
import hb0.v0;
import java.util.ArrayList;
import java.util.Collections;
import p53.t0;

/* loaded from: classes13.dex */
public class h extends e {

    /* renamed from: f, reason: collision with root package name */
    public String f232286f;

    /* renamed from: g, reason: collision with root package name */
    public String f232287g;

    @Override // fo1.a
    public int h() {
        return 3;
    }

    @Override // fo1.a
    public void k(View view, a aVar) {
        go1.d.d(((com.tencent.mm.plugin.choosemsgfile.logic.ui.a) this.f232273a).f90142d.getContext(), view, aVar);
    }

    @Override // fo1.e
    public String m() {
        if (this.f232287g == null) {
            t0 t0Var = (t0) n0.c(t0.class);
            i8 i8Var = this.f232274b;
            this.f232287g = ((y40.b) t0Var).lb(i8Var, i8Var.I0(), false);
        }
        return this.f232287g;
    }

    @Override // fo1.e, fo1.a
    /* renamed from: n */
    public void j(o oVar, int i16, a aVar) {
        super.j(oVar, i16, aVar);
        View view = oVar.f232308i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGridVideo", "onBindViewHolder", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;ILcom/tencent/mm/plugin/choosemsgfile/logic/model/MsgItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGridVideo", "onBindViewHolder", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;ILcom/tencent/mm/plugin/choosemsgfile/logic/model/MsgItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = oVar.f232309m;
        textView.setVisibility(0);
        if (this.f232286f == null) {
            v0 v0Var = (v0) n0.c(v0.class);
            String strI0 = this.f232274b.I0();
            ((i1) v0Var).getClass();
            this.f232286f = x8.u(b3.g(strI0).f9976m);
        }
        String str = this.f232286f;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
    }
}

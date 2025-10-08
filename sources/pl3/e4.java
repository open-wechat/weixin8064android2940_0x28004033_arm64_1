package pl3;

import android.view.View;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class e4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f328188d;

    /* renamed from: e */
    public final /* synthetic */ i8 f328189e;

    /* renamed from: f */
    public final /* synthetic */ aw0.t2 f328190f;

    /* renamed from: g */
    public final /* synthetic */ j4 f328191g;

    public e4(String str, i8 i8Var, aw0.t2 t2Var, j4 j4Var) {
        this.f328188d = str;
        this.f328189e = i8Var;
        this.f328190f = t2Var;
        this.f328191g = j4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/uic/RepairerVideoMsgDebugUIC$refreshUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (w6.h(this.f328188d)) {
            v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
            v40.a[] aVarArr = v40.a.f378199d;
            i8 i8Var = this.f328189e;
            ((u40.u) wVar).aa(i8Var, 5);
            hb0.o0 o0Var = (hb0.o0) bv4.n0.c(hb0.o0.class);
            String strD = this.f328190f.d();
            ((gb0.g1) o0Var).getClass();
            aw0.t2 t2VarG = aw0.b3.g(strD);
            if (t2VarG != null) {
                t2VarG.p(0);
                t2VarG.f9968e = 0;
                t2VarG.U = 272;
                aw0.m2.ya().A(t2VarG);
            }
            this.f328191g.O3(i8Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/uic/RepairerVideoMsgDebugUIC$refreshUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

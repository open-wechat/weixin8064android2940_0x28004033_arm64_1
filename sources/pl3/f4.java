package pl3;

import android.view.View;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f328198d;

    /* renamed from: e */
    public final /* synthetic */ i8 f328199e;

    /* renamed from: f */
    public final /* synthetic */ aw0.t2 f328200f;

    /* renamed from: g */
    public final /* synthetic */ j4 f328201g;

    public f4(String str, i8 i8Var, aw0.t2 t2Var, j4 j4Var) {
        this.f328198d = str;
        this.f328199e = i8Var;
        this.f328200f = t2Var;
        this.f328201g = j4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/uic/RepairerVideoMsgDebugUIC$refreshUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (w6.h(this.f328198d)) {
            v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
            v40.a[] aVarArr = v40.a.f378199d;
            i8 i8Var = this.f328199e;
            ((u40.u) wVar).aa(i8Var, 2);
            hb0.o0 o0Var = (hb0.o0) bv4.n0.c(hb0.o0.class);
            String str = this.f328200f.S;
            ((gb0.g1) o0Var).getClass();
            aw0.t2 t2VarG = aw0.b3.g(str);
            if (t2VarG != null) {
                t2VarG.p(0);
                t2VarG.f9968e = 0;
                t2VarG.U = 272;
                aw0.m2.ya().A(t2VarG);
            }
            this.f328201g.O3(i8Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/uic/RepairerVideoMsgDebugUIC$refreshUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

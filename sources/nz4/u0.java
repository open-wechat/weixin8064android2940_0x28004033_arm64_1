package nz4;

import android.view.View;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class u0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f315761d;

    public u0(j1 j1Var) {
        this.f315761d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/uic/file/FilePageLogicUIC$FileReceiveStateHandler$handlePauseSend$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        jy4.e eVarI3 = this.f315761d.I3();
        i8 i8Var = eVarI3 != null ? eVarI3.f284733e : null;
        if (i8Var != null) {
            String strX1 = i8Var.X1();
            if (strX1 == null) {
                strX1 = "";
            }
            rn0.q qVarU = rn0.q.u(strX1);
            kotlin.jvm.internal.o.f(qVarU, "parse(...)");
            com.tencent.mm.pluginsdk.model.app.t0.A(i8Var, qVarU.f347423f);
            ep4.i iVar = ep4.i.f223020a;
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/uic/file/FilePageLogicUIC$FileReceiveStateHandler$handlePauseSend$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

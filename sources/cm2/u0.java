package cm2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import fk2.f3;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class u0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ fm2.i f25227d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f25228e;

    public u0(fm2.i iVar, c75.s0 s0Var) {
        this.f25227d = iVar;
        this.f25228e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jz jzVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentLevel2Convert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        fm2.i iVar = this.f25227d;
        String strR0 = iVar.f231789d.R0();
        c75.s0 s0Var = this.f25228e;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.Ye(strR0, context);
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        if (context2 instanceof MMFragmentActivity) {
            jzVar = (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class);
        } else {
            jzVar = null;
        }
        if (jzVar != null) {
            ((f3) bv4.n0.c(f3.class)).ya(1, iVar.f231789d.field_feedId, jzVar.J3(), 2, iVar.f231789d.R0());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentLevel2Convert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

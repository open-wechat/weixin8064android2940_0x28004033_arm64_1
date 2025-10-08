package cm2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.uniComments.q3;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.mj;

/* loaded from: classes2.dex */
public final class g0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ fm2.i f25161d;

    /* renamed from: e */
    public final /* synthetic */ n0 f25162e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f25163f;

    public g0(fm2.i iVar, n0 n0Var, c75.s0 s0Var) {
        this.f25161d = iVar;
        this.f25162e = n0Var;
        this.f25163f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        oh5.f0 f0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentConvert$onBindViewHolder$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fm2.i iVar = this.f25161d;
        mj bizInfo = iVar.f231789d.getBizInfo();
        c75.s0 s0Var = this.f25163f;
        if (bizInfo != null) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String string = bizInfo.getString(0);
            if (string == null) {
                string = "";
            }
            sf2.g0.a(iVar, context, string, ((q3) this.f25162e.f25192e).f122596i);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            String strR0 = iVar.f231789d.R0();
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            sf2.g0.c(iVar, strR0, context2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentConvert$onBindViewHolder$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

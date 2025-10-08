package uw0;

import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q0 f376403d;

    /* renamed from: e */
    public final /* synthetic */ y0 f376404e;

    /* renamed from: f */
    public final /* synthetic */ int f376405f;

    /* renamed from: g */
    public final /* synthetic */ h3 f376406g;

    public x0(q0 q0Var, y0 y0Var, int i16, h3 h3Var) {
        this.f376403d = q0Var;
        this.f376404e = y0Var;
        this.f376405f = i16;
        this.f376406g = h3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$ItemAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q0 q0Var = this.f376403d;
        ((z0) q0Var).f376414e = !((z0) q0Var).f376414e;
        y0 y0Var = this.f376404e;
        int i16 = this.f376405f;
        y0Var.v(i16, ((z0) q0Var).f376414e, true, (s0) this.f376406g, (q0) y0Var.f376409d.get(i16));
        ie0.a.h(this, "com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$ItemAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

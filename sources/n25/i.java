package n25;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import pp2.f5;
import wq4.po0;
import wq4.wm2;
import wq4.z04;

/* loaded from: classes7.dex */
public final class i implements yw0.n {

    /* renamed from: a */
    public hl.h0 f308460a;

    /* renamed from: b */
    public final ij0.i f308461b;

    /* renamed from: c */
    public ux4.a f308462c;

    public i() {
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        this.f308461b = fVar.a();
    }

    @Override // yw0.n
    public View a(Context context) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        hl.h0 h0Var = this.f308460a;
        View view = h0Var != null ? h0Var.f262654a : null;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e8r, (ViewGroup) null);
        this.f308460a = new hl.h0(viewInflate);
        c(null, this.f308462c);
        return viewInflate;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) throws Resources.NotFoundException {
        ux4.a aVar = (ux4.a) pVar;
        ux4.a aVar2 = this.f308462c;
        this.f308462c = aVar;
        c(aVar2, aVar);
    }

    public final void c(ux4.a aVar, ux4.a aVar2) throws Resources.NotFoundException {
        String string;
        String string2;
        hl.h0 h0Var = this.f308460a;
        String strK = aVar2 != null ? aVar2.k() : null;
        if (aVar2 == null || h0Var == null || strK == null) {
            return;
        }
        View view = h0Var.f262654a;
        Context context = view.getContext();
        rn0.q qVarU = rn0.q.u(strK);
        if (qVarU != null) {
            pp2.e eVar = (pp2.e) qVarU.x(pp2.e.class);
            wm2 wm2Var = eVar != null ? eVar.f329422b : null;
            if (wm2Var != null) {
                po0 po0Var = (po0) wm2Var.getCustom(6);
                ij0.i iVar = this.f308461b;
                string = "";
                if (po0Var != null) {
                    f5 f5Var = (f5) bv4.n0.c(f5.class);
                    po0 po0Var2 = (po0) wm2Var.getCustom(6);
                    kotlin.jvm.internal.o.d(po0Var2);
                    String strTa = ((w6) f5Var).Ta(po0Var2);
                    String string3 = a3.f181960a.getText(R.string.cmu).toString();
                    po0 po0Var3 = (po0) wm2Var.getCustom(6);
                    kotlin.jvm.internal.o.d(po0Var3);
                    if (!TextUtils.isEmpty(po0Var3.getString(5))) {
                        po0 po0Var4 = (po0) wm2Var.getCustom(6);
                        kotlin.jvm.internal.o.d(po0Var4);
                        String string4 = po0Var4.getString(5);
                        string3 = string4 != null ? string4 : "";
                    }
                    if (h0Var.f262658e == null) {
                        h0Var.f262658e = (TextView) view.findViewById(R.id.syn);
                    }
                    h0Var.f262658e.setText(string3);
                    if (wm2Var.getString(2) != null) {
                        fj0.a aVar3 = fj0.e.f229622b;
                        String string5 = wm2Var.getString(2);
                        kotlin.jvm.internal.o.d(string5);
                        ImageView imageViewB = h0Var.b();
                        kotlin.jvm.internal.o.f(imageViewB, "getFinderTopicIcon(...)");
                        aVar3.c(string5, imageViewB, iVar);
                    } else {
                        h0Var.b().setVisibility(4);
                    }
                    view.setOnClickListener(new g(this, context, aVar2, wm2Var));
                    string = strTa;
                } else {
                    if (wm2Var.getInteger(1) == 18) {
                        string = wm2Var.getString(0);
                        TextView textViewA = h0Var.a();
                        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
                        textViewA.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
                        z04 z04Var = (z04) wm2Var.getCustom(8);
                        if (z04Var != null && z04Var.getInteger(1) == 1) {
                            string2 = context.getResources().getString(R.string.m9u);
                            kotlin.jvm.internal.o.d(string2);
                        } else {
                            string2 = context.getResources().getString(R.string.m9v);
                            kotlin.jvm.internal.o.d(string2);
                        }
                        if (h0Var.f262658e == null) {
                            h0Var.f262658e = (TextView) view.findViewById(R.id.syn);
                        }
                        h0Var.f262658e.setText(string2);
                        h0Var.b().setVisibility(0);
                        if (x8.K0(wm2Var.getString(2))) {
                            l4.Na().T(h0Var.b(), -1, R.drawable.aqs, context.hashCode());
                        } else {
                            fj0.a aVar4 = fj0.e.f229622b;
                            String string6 = wm2Var.getString(2);
                            kotlin.jvm.internal.o.d(string6);
                            ImageView imageViewB2 = h0Var.b();
                            kotlin.jvm.internal.o.f(imageViewB2, "getFinderTopicIcon(...)");
                            aVar4.c(string6, imageViewB2, iVar);
                        }
                        view.setOnClickListener(new h(this, context, aVar2, wm2Var));
                    }
                }
                TextView textViewA2 = h0Var.a();
                ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
                textViewA2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
                if (h0Var.f262656c == null) {
                    h0Var.f262656c = (TextView) view.findViewById(R.id.t5t);
                }
                h0Var.f262656c.setText(wm2Var.getString(3));
            }
        }
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308462c;
    }
}

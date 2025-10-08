package com.tencent.mm.plugin.finder.account.component;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import oe2.o1;
import oe2.p1;
import oe2.w;
import wq4.b84;
import x90.x;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f95992d;

    public a(c cVar) {
        this.f95992d = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b84 b84Var;
        String string;
        b84 b84Var2;
        b84 b84Var3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/account/component/FinderAccCompleteTipsUIC$initAccCompleteTips$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c cVar = this.f95992d;
        v1 v1Var = cVar.f95994d;
        if (v1Var == null) {
            kotlin.jvm.internal.o.o("bottomSheet");
            throw null;
        }
        q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(cVar.getContext()), false, 2, null);
        ImageView imageView = (ImageView) v1Var.f198618f.findViewById(R.id.e7n);
        if (!x8.K0((bVarT == null || (b84Var3 = (b84) bVarT.D0().getCustom(27)) == null) ? null : b84Var3.getString(2))) {
            p1 p1Var = p1.f319052a;
            fj0.d dVarL = p1Var.l();
            w wVar = new w((bVarT == null || (b84Var2 = (b84) bVarT.D0().getCustom(27)) == null) ? null : b84Var2.getString(2), null, 2, null);
            kotlin.jvm.internal.o.d(imageView);
            dVarL.c(wVar, imageView, p1Var.h(o1.f319033o));
        }
        oj.p0(((TextView) v1Var.f198618f.findViewById(R.id.e7p)).getPaint());
        String str = bVarT != null ? bVarT.field_nickname : null;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (str.length() > 0) {
            TextView textView = (TextView) v1Var.f198618f.findViewById(R.id.e7v);
            x xVar = (x) n0.c(x.class);
            Context context = textView.getContext();
            ((w90.e) xVar).getClass();
            textView.setText(a0.i(context, str));
            oj.p0(textView.getPaint());
        }
        if (bVarT != null && (b84Var = (b84) bVarT.D0().getCustom(27)) != null && (string = b84Var.getString(0)) != null) {
            str2 = string;
        }
        ((TextView) v1Var.f198618f.findViewById(R.id.e7r)).setText(cVar.getContext().getResources().getString(R.string.chc, str2));
        ((TextView) v1Var.f198618f.findViewById(R.id.f40987e81)).setText(cVar.getContext().getResources().getString(R.string.f_6, str2));
        v1 v1Var2 = cVar.f95994d;
        if (v1Var2 == null) {
            kotlin.jvm.internal.o.o("bottomSheet");
            throw null;
        }
        v1Var2.q();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/account/component/FinderAccCompleteTipsUIC$initAccCompleteTips$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

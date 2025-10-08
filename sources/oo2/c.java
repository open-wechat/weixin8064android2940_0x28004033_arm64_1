package oo2;

import android.content.Context;
import android.widget.TextView;
import b32.s1;
import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.f1;

/* loaded from: classes2.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderObject f321178d;

    /* renamed from: e */
    public final /* synthetic */ s1 f321179e;

    /* renamed from: f */
    public final /* synthetic */ f f321180f;

    public c(FinderObject finderObject, s1 s1Var, f fVar) {
        this.f321178d = finderObject;
        this.f321179e = s1Var;
        this.f321180f = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strG0;
        FinderObject finderObject = this.f321178d;
        f1 f1VarB = j42.b0.b(finderObject);
        if (f1VarB == null || (strG0 = f1VarB.getString(0)) == null) {
            s1 s1Var = this.f321179e;
            strG0 = s1Var != null ? s1Var.G0() : finderObject.getNickname();
        }
        f fVar = this.f321180f;
        TextView textView = fVar.f321189b;
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        Context context = fVar.f321189b.getContext();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strG0));
    }
}

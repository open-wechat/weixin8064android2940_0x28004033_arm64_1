package n25;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.widget.TingCategoryView;
import com.tencent.mm.storage.i8;
import gf5.jx;
import hl.s0;

/* loaded from: classes7.dex */
public final class p0 implements yw0.n {

    /* renamed from: a */
    public s0 f308505a;

    /* renamed from: b */
    public lz4.b f308506b;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        s0 s0Var = this.f308505a;
        View view = s0Var != null ? s0Var.f262917a : null;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e90, (ViewGroup) null);
        this.f308505a = new s0(viewInflate);
        c(null, this.f308506b);
        return viewInflate;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        lz4.b bVar = (lz4.b) pVar;
        lz4.b bVar2 = this.f308506b;
        this.f308506b = bVar;
        c(bVar2, bVar);
    }

    public final void c(lz4.b bVar, lz4.b bVar2) {
        qn4.c cVarK;
        bn4.b bVarM;
        s0 s0Var = this.f308505a;
        if (bVar2 == null || s0Var == null || (cVarK = bVar2.k()) == null || (bVarM = cVarK.m()) == null) {
            return;
        }
        View view = s0Var.f262917a;
        Context context = view.getContext();
        sn0.f0 f0Var = sn0.g0.U0;
        int i16 = bVar2.f25376d;
        i8 i8VarN = f0Var.n(bVar2.getString(i16 + 1), bVar2.getLong(i16 + 0));
        jn4.h hVar = (jn4.h) bVarM.getCustom(bVarM.f17155e + 44);
        jx jxVarU = x74.d.u(hVar != null ? hVar.m() : null);
        if (s0Var.f262918b == null) {
            s0Var.f262918b = (TingCategoryView) view.findViewById(R.id.br3);
        }
        s0Var.f262918b.setContainerBackgroundColor(context.getResources().getColor(R.color.BW_100));
        if (s0Var.f262918b == null) {
            s0Var.f262918b = (TingCategoryView) view.findViewById(R.id.br3);
        }
        TingCategoryView tingCategoryView = s0Var.f262918b;
        String string = bVarM.getString(bVarM.f437858d + 2);
        if (string == null) {
            string = "";
        }
        String strI0 = i8VarN != null ? i8VarN.I0() : null;
        tingCategoryView.g(x74.d.a(context, string, jxVarU, strI0 != null ? strI0 : ""));
        view.setOnClickListener(new o0(bVar2, i8VarN, jxVarU, bVarM));
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308506b;
    }
}

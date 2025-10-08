package ko1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.app.l7;
import com.tencent.mm.app.n7;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingChooseConvUI;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.j7;
import com.tencent.mm.storage.k7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class q2 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanChattingChooseConvUI f292378d;

    public q2(CleanChattingChooseConvUI cleanChattingChooseConvUI) {
        this.f292378d = cleanChattingChooseConvUI;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        List list = this.f292378d.f90326e;
        if (list != null) {
            return list.size();
        }
        kotlin.jvm.internal.o.o("data");
        throw null;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        String strC;
        r2 holder = (r2) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        CleanChattingChooseConvUI cleanChattingChooseConvUI = this.f292378d;
        List list = cleanChattingChooseConvUI.f90326e;
        if (list == null) {
            kotlin.jvm.internal.o.o("data");
            throw null;
        }
        oh5.l lVar = (oh5.l) ((ArrayList) list).get(i16);
        holder.itemView.setTag(lVar);
        String str = (String) lVar.f319907d;
        long jLongValue = ((Number) lVar.f319908e).longValue();
        View view = holder.f292408h;
        int i17 = i16 == 0 ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingChooseConvUI$Adapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingChooseConvUI$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingChooseConvUI$Adapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingChooseConvUI$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(holder.f292404d, str);
        if (com.tencent.mm.storage.d3.E4(str)) {
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            strC = nt0.x1.d(str, str);
        } else {
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            strC = nt0.x1.c(str);
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        TextView textView = holder.f292405e;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(cleanChattingChooseConvUI, strC, textSize));
        i8 i8VarN = sn0.g0.U0.n(str, jLongValue);
        TextView textView2 = holder.f292407g;
        TextView textView3 = holder.f292406f;
        if (i8VarN == null) {
            textView3.setText("");
            textView2.setText("");
            return;
        }
        ((ur.p0) ((k7) bv4.n0.c(k7.class))).getClass();
        n7 n7Var = n7.f50963f;
        if (n7Var.f50971d == null) {
            n7Var.f50971d = new l7(n7Var);
        }
        j7 j7Var = n7Var.f50971d;
        int iJ0 = i8VarN.J0();
        String strJ = i8VarN.j();
        int type = i8VarN.getType();
        ((l7) j7Var).getClass();
        textView3.setText(ql.a0.l(iJ0, str, strJ, type, cleanChattingChooseConvUI));
        textView2.setText(qp4.m1.f(cleanChattingChooseConvUI, i8VarN.getCreateTime(), true));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.b0n, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new r2(this.f292378d, viewInflate);
    }
}

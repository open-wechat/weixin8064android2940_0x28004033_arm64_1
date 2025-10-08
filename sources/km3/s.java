package km3;

import android.content.Context;
import android.text.SpannableString;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.d3;
import java.util.List;
import nt0.x1;
import o10.d0;
import p53.u0;
import q10.t;
import rt.z;
import x90.x;

/* loaded from: classes.dex */
public final class s extends c75.r {
    @Override // c75.r
    public int e() {
        return is4.a.D(a3.f181960a) ? R.layout.ck7 : R.layout.ck6;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        p item = (p) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        Context context = holder.itemView.getContext();
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.a_4);
        CheckBox checkBox = (CheckBox) holder.itemView.findViewById(R.id.mie);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.odf);
        TextView textView2 = (TextView) holder.itemView.findViewById(R.id.cut);
        d3 d3Var = item.f291510e;
        String strH1 = d3Var.h1();
        kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
        if (strH1.length() > 0) {
            ((w) ((z) n0.c(z.class))).ma(imageView, d3Var.h1(), 0.1f);
        } else {
            imageView.setImageResource(R.drawable.bhm);
        }
        checkBox.setVisibility(8);
        u0 u0Var = (u0) n0.c(u0.class);
        String strH12 = d3Var.h1();
        ((o53.a) u0Var).getClass();
        SpannableString spannableStringIa = ((w90.e) ((x) n0.c(x.class))).Ia(context, x1.c(strH12), is4.a.h(context, R.dimen.f36708ia));
        fs2.i iVar = new fs2.i();
        iVar.f233066a = spannableStringIa;
        iVar.f233067b = item.f291512g;
        iVar.f233068c = false;
        iVar.f233069d = false;
        iVar.f233073h = textView2.getPaint();
        CharSequence charSequence = es2.q.d(iVar).f233078a;
        ((d0) ((t) n0.c(t.class))).getClass();
        e3.a(charSequence, textView);
        ((d0) ((t) n0.c(t.class))).getClass();
        e3.a(null, textView2);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}

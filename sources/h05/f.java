package h05;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import bw.g1;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.lk;
import ia0.f1;
import ja0.k0;
import java.util.List;
import nt0.kc;

/* loaded from: classes.dex */
public final class f extends c75.r {
    @Override // c75.r
    public View c(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        return LayoutInflater.from(recyclerView.getContext()).inflate(R.layout.f44085de, (ViewGroup) recyclerView, false);
    }

    @Override // c75.r
    public s0 d(RecyclerView recyclerView, View convertView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(convertView, "convertView");
        return new e(this, convertView);
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        g item = (g) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        long jC = kc.c();
        e eVar = (e) holder;
        boolean z17 = item.f257301i;
        RelativeLayout relativeLayout = eVar.f257292s;
        if (z17) {
            relativeLayout.setBackground(null);
        } else {
            relativeLayout.setBackground(lk.d(eVar.f20431e, R.attr.f35164gp));
        }
        boolean z18 = item.f257299g;
        TextView textView = eVar.f257287n;
        RelativeLayout relativeLayout2 = eVar.f257293t;
        if (z18) {
            relativeLayout2.setVisibility(0);
            textView.setText(item.f257300h);
            textView.setVisibility(0);
        } else {
            relativeLayout2.setVisibility(8);
            textView.setVisibility(8);
        }
        rt.z zVar = (rt.z) n0.c(rt.z.class);
        d3 d3Var = item.f257296d;
        ((com.tencent.mm.feature.avatar.w) zVar).aa(eVar.f257290q, d3Var.h1());
        boolean zD4 = d3.d4(d3Var.h1());
        TextView textView2 = eVar.f257291r;
        if (zD4) {
            textView2.setText(item.f257305p);
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        CharSequence charSequence = item.f257303n;
        TextView textView3 = eVar.f257288o;
        textView3.setText(charSequence);
        CharSequence charSequence2 = item.f257304o;
        boolean zJ0 = x8.J0(charSequence2);
        TextView textView4 = eVar.f257289p;
        if (zJ0) {
            textView4.setVisibility(8);
        } else {
            textView4.setText(charSequence2);
            textView4.setVisibility(0);
        }
        boolean zGa = ((bw.j) ((g1) n0.c(g1.class))).ga(d3Var.h1());
        ImageView imageView = eVar.f257295v;
        if (zGa) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        ((f1) ((k0) n0.c(k0.class))).Pa(textView3, d3Var.h1(), s44.c.CONTACT_LIST, s44.d.OUTLINED);
        m2.j("MicroMsg.Mvvm.AddressItemConvert", "onBindViewHolder " + (kc.c() - jC), null);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}

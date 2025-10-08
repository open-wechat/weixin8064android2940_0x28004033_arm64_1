package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.List;
import wq4.al2;
import wq4.e54;

/* loaded from: classes2.dex */
public final class zq extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.b6c;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String username;
        sf2.d5 item = (sf2.d5) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.n(R.id.jyi);
        TextView textView = (TextView) holder.n(R.id.jzj);
        TextView textView2 = (TextView) holder.n(R.id.jxz);
        e54 e54Var = item.f355312f;
        String str = e54Var.f397938h;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            imageView.setImageResource(R.drawable.c3z);
        } else {
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarE = p1Var.e();
            oe2.z3 z3Var = new oe2.z3(str, f40.f119622f);
            kotlin.jvm.internal.o.d(imageView);
            dVarE.c(z3Var, imageView, p1Var.h(oe2.o1.f319025d));
        }
        String str3 = e54Var.f397935e;
        if (str3 == null) {
            str3 = "";
        }
        textView.setText(str3);
        String str4 = e54Var.I;
        if (str4 == null) {
            str4 = "";
        }
        textView2.setText(str4);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.profile.uic.n2 n2Var = (com.tencent.mm.plugin.finder.profile.uic.n2) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.profile.uic.n2.class);
        if (n2Var != null && (username = n2Var.getUsername()) != null) {
            str2 = username;
        }
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        lq1.a.h(itemView, "profile_first_page_album");
        View itemView2 = holder.itemView;
        kotlin.jvm.internal.o.f(itemView2, "itemView");
        lq1.a.a(itemView2, new yq(al2VarJ3, item, str2, holder));
        View itemView3 = holder.itemView;
        kotlin.jvm.internal.o.f(itemView3, "itemView");
        lq1.a.k(itemView3, 40, 25496);
    }
}

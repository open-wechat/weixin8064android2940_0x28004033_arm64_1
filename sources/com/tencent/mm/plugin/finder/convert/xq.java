package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.m10;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.List;
import wq4.al2;

/* loaded from: classes2.dex */
public final class xq extends c75.r {
    @Override // c75.r
    public View c(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        int i16 = jp2.y.f281769m;
        Context context = recyclerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jp2.y yVar = new jp2.y(context, jp2.r.f281760d, null);
        float fB = is4.a.b(context, 1);
        yVar.setCornerRadius(new m10(fB, fB, fB, fB));
        return yVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.e6r;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        kj2.c item = (kj2.c) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View view = holder.itemView;
        jp2.y yVar = view instanceof jp2.y ? (jp2.y) view : null;
        if (yVar == null) {
            return;
        }
        gf5.m4 m4Var = new gf5.m4();
        byte[] bArr = item.f290581d.f181696a;
        if (bArr == null) {
            m4Var = null;
        } else {
            try {
                m4Var.parseFrom(bArr);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        if (m4Var == null) {
            return;
        }
        yVar.setOnClickListener(new vq(m4Var));
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        lq1.a.h(itemView, "prodcut_card");
        View itemView2 = holder.itemView;
        kotlin.jvm.internal.o.f(itemView2, "itemView");
        lq1.a.a(itemView2, new wq(al2VarJ3, m4Var));
        View itemView3 = holder.itemView;
        kotlin.jvm.internal.o.f(itemView3, "itemView");
        lq1.a.k(itemView3, 40, 25496);
        yVar.d(m4Var, (is4.a.B(context) - is4.a.a(context, 48.0f)) / 2);
    }
}

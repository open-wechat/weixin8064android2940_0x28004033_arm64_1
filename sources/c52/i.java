package c52;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import d05.z;
import java.util.LinkedList;
import lq1.v;
import ph5.c1;
import wq4.dl4;

/* loaded from: classes2.dex */
public final class i extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f19640d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public long f19641e;

    /* renamed from: f, reason: collision with root package name */
    public di5.l f19642f;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f19640d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        j holder = (j) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f19640d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        dl4 dl4Var = (dl4) obj;
        ((TextView) holder.itemView.findViewById(R.id.f43463o45)).setText(dl4Var.getString(1));
        kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
        aVar.pe(holder.itemView, "notinterest_reason");
        oh5.l[] lVarArr = new oh5.l[5];
        ((mz.m) ((nz.r) n0.c(nz.r.class))).getClass();
        lVarArr[0] = new oh5.l("finder_context_id", fx1.b.c());
        ((mz.m) ((nz.r) n0.c(nz.r.class))).getClass();
        lVarArr[1] = new oh5.l("finder_tab_context_id", fx1.b.d());
        Context context = holder.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        lVarArr[2] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
        lVarArr[3] = new oh5.l("feed_id", ah0.v.t(this.f19641e));
        lVarArr[4] = new oh5.l("if_new_plan", "1");
        aVar.hc("view_exp", holder.itemView, c1.j(lVarArr), 25496);
        holder.itemView.setOnClickListener(new h(dl4Var, holder, this));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.dhs, (ViewGroup) null);
        kotlin.jvm.internal.o.d(viewInflate);
        return new j(viewInflate);
    }
}

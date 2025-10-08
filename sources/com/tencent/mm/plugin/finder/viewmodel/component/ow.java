package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;
import wq4.al2;

/* loaded from: classes8.dex */
public final class ow extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qy f127326d;

    public ow(qy qyVar) {
        this.f127326d = qyVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f127326d.F3().size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        t21.c cVar;
        pw holder = (pw) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        qy qyVar = this.f127326d;
        qw qwVar = (qw) ph5.n0.Y(qyVar.F3(), i16);
        if (qwVar != null) {
            t21.h hVar = qwVar.f127536a;
            holder.f127449d.setText((hVar == null || (cVar = hVar.f360317a) == null) ? null : cVar.f360309g);
            holder.f127450e.setVisibility(8);
            holder.itemView.setOnClickListener(new nw(qyVar, qwVar));
            Activity context = qyVar.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.pe(holder.itemView, "projection_choice");
            aVar.ae(holder.itemView, 40, 25496);
            View view = holder.itemView;
            oh5.l[] lVarArr = new oh5.l[2];
            lVarArr[0] = new oh5.l("feed_id", ah0.v.t(qyVar.f127557y));
            lVarArr[1] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
            aVar.Xd(view, ph5.c1.j(lVarArr));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup view, int i16) {
        kotlin.jvm.internal.o.g(view, "view");
        View viewInflate = View.inflate(view.getContext(), R.layout.b7t, null);
        viewInflate.setBackground(view.getContext().getResources().getDrawable(R.drawable.a1f));
        return new pw(this.f127326d, viewInflate);
    }
}

package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.g05;

/* loaded from: classes2.dex */
public final class xm extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final int f99262e;

    /* renamed from: f, reason: collision with root package name */
    public final int f99263f;

    /* renamed from: g, reason: collision with root package name */
    public final ViewOutlineProvider f99264g;

    public xm(boolean z16, ql2.b itemViewConfig, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        kotlin.jvm.internal.o.g((i18 & 2) != 0 ? new ql2.b() : itemViewConfig, "itemViewConfig");
        this.f99262e = i16;
        this.f99263f = i17;
        this.f99264g = new wm();
    }

    @Override // c75.r
    public int e() {
        return R.layout.aif;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        kf2.g item = (kf2.g) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View viewN = holder.n(R.id.e0c);
        TextView textView = (TextView) holder.n(R.id.o_w);
        TextView textView2 = (TextView) holder.n(R.id.ote);
        ViewGroup.LayoutParams layoutParams = viewN.getLayoutParams();
        int i18 = this.f99262e;
        layoutParams.width = i18;
        layoutParams.height = this.f99263f;
        viewN.setLayoutParams(layoutParams);
        Context context = holder.f20431e;
        boolean z17 = item.f289109e;
        String string = z17 ? context.getString(R.string.en9) : context.getString(R.string.en_);
        kotlin.jvm.internal.o.d(string);
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        layoutParams2.width = i18;
        textView.setLayoutParams(layoutParams2);
        textView.setText(context.getString(R.string.emy, string, String.valueOf(item.f289108d)));
        long j16 = item.f289112h;
        if (j16 != 0) {
            ViewGroup.LayoutParams layoutParams3 = textView2.getLayoutParams();
            layoutParams3.width = i18;
            textView2.setLayoutParams(layoutParams3);
            textView2.setText(context.getString(R.string.m8j, com.tencent.mm.plugin.finder.assist.w2.k(context, j16 * 1000)));
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        if (z17) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(holder.itemView, "remaining_live_playback");
        } else {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(holder.itemView, "remaining_video");
        }
        View viewN2 = holder.n(R.id.ckl);
        kotlin.jvm.internal.o.f(viewN2, "getView(...)");
        View viewN3 = holder.n(R.id.ckm);
        kotlin.jvm.internal.o.f(viewN3, "getView(...)");
        ArrayList<ImageView> arrayListD = ph5.c0.d(viewN2, viewN3);
        for (ImageView imageView : arrayListD) {
            imageView.setOutlineProvider(this.f99264g);
            imageView.setClipToOutline(true);
        }
        arrayListD.add(0, holder.n(R.id.ckk));
        LinkedList linkedList = item.f289111g;
        if (linkedList != null) {
            int i19 = 0;
            for (Object obj : linkedList) {
                int i26 = i19 + 1;
                if (i19 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                g05 g05Var = (g05) obj;
                oe2.z3 z3Var = new oe2.z3(g05Var.f399552d + "?token=" + g05Var.f399553e, f40.f119622f);
                oe2.p1 p1Var = oe2.p1.f319052a;
                fj0.d dVarE = p1Var.e();
                Object obj2 = arrayListD.get(i19);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                dVarE.c(z3Var, (ImageView) obj2, p1Var.h(oe2.o1.C));
                i19 = i26;
            }
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(holder.itemView, 40, 25496);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        View view = holder.itemView;
        oh5.l[] lVarArr = new oh5.l[6];
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ff2.b bVar = (ff2.b) zVar.a((AppCompatActivity) context).e(ff2.b.class);
        lVarArr[0] = new oh5.l("member_inlet_source", Integer.valueOf(bVar != null ? bVar.f228662d : 0));
        fz fzVar = jz.f126821y1;
        jz jzVarF = fzVar.f(context);
        lVarArr[1] = new oh5.l("comment_scene", jzVarF != null ? Integer.valueOf(jzVarF.f126830m) : null);
        lVarArr[2] = new oh5.l("finder_username", item.f289110f);
        jz jzVarF2 = fzVar.f(context);
        lVarArr[3] = new oh5.l("finder_tab_context_id", jzVarF2 != null ? jzVarF2.f126836q : null);
        jz jzVarF3 = fzVar.f(context);
        lVarArr[4] = new oh5.l("finder_context_id", jzVarF3 != null ? jzVarF3.f126832o : null);
        jz jzVarF4 = fzVar.f(context);
        lVarArr[5] = new oh5.l("behaviour_session_id", jzVarF4 != null ? jzVarF4.f126833p : null);
        ((kq1.a) vVar).Xd(view, ph5.c1.j(lVarArr));
    }
}

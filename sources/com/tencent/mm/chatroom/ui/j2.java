package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j2 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final ArrayList f61309d;

    /* renamed from: e */
    public final com.tencent.mm.storage.e2 f61310e;

    /* renamed from: f */
    public final k2 f61311f;

    public j2(ArrayList memberList, com.tencent.mm.storage.e2 e2Var, k2 k2Var) {
        kotlin.jvm.internal.o.g(memberList, "memberList");
        this.f61309d = memberList;
        this.f61310e = e2Var;
        this.f61311f = k2Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f61309d.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.CharSequence] */
    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        SpannableString spannableStringJ;
        n2 viewHolder = (n2) h3Var;
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        Object obj = this.f61309d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) obj;
        String strH1 = d3Var.h1();
        com.tencent.mm.storage.e2 e2Var = viewHolder.f61400e;
        TextView textView = viewHolder.f61403h;
        if (textView == null) {
            spannableStringJ = null;
        } else {
            com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(strH1 == null ? "" : strH1, true);
            if (d3VarN == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RoomFollowMemberAdapter", "ct == null", null);
                spannableStringJ = null;
            } else {
                String strF0 = !com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.F0()) ? d3VarN.F0() : e2Var != null ? e2Var.I0(strH1) : null;
                if (com.tencent.mm.sdk.platformtools.x8.K0(strF0)) {
                    strF0 = d3VarN.F0();
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(strF0)) {
                    strF0 = d3VarN.k2();
                }
                ((n60.k) ((o60.z) bv4.n0.c(o60.z.class))).getClass();
                ?? A = vx0.c.a(d3VarN, strF0);
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                String str = A != 0 ? A : "";
                float textSize = textView.getTextSize();
                ((w90.e) xVar).getClass();
                spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(viewHolder.f61399d, str, textSize);
            }
        }
        textView.setText(spannableStringJ);
        rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
        String strH12 = d3Var.h1();
        ImageView imageView = viewHolder.f61402g;
        ((com.tencent.mm.feature.avatar.w) zVar).aa(imageView, strH12);
        TextView textView2 = viewHolder.f61404i;
        if (textView2 != null) {
            oj.p0(textView2.getPaint());
            if (nt0.w1.s().equals(e2Var != null ? e2Var.field_roomowner : null)) {
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(8);
            }
            textView2.setOnClickListener(new l2(viewHolder, d3Var));
        }
        if (imageView != null) {
            imageView.setOnClickListener(new m2(viewHolder, d3Var));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        kotlin.jvm.internal.o.g(viewGroup, "viewGroup");
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        View viewInflate = ad.b(viewGroup.getContext()).inflate(R.layout.h7, viewGroup, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new n2(context, this.f61310e, viewInflate, this.f61311f);
    }
}

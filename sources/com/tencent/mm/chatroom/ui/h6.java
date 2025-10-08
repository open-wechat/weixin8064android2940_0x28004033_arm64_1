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
public class h6 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f61274d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.storage.e2 f61275e;

    /* renamed from: f, reason: collision with root package name */
    public final i6 f61276f;

    public h6(ArrayList memberList, com.tencent.mm.storage.e2 e2Var, i6 i6Var) {
        kotlin.jvm.internal.o.g(memberList, "memberList");
        this.f61274d = memberList;
        this.f61275e = e2Var;
        this.f61276f = i6Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f61274d.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.CharSequence] */
    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        l6 viewHolder = (l6) h3Var;
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        Object obj = this.f61274d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) obj;
        TextView textView = viewHolder.f61364h;
        textView.setVisibility(0);
        String strH1 = d3Var.h1();
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(strH1 == null ? "" : strH1, true);
        String strI0 = null;
        SpannableString spannableStringJ = null;
        if (d3VarN == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RoomFollowMemberAdapter", "ct == null", null);
        } else {
            if (com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.F0())) {
                com.tencent.mm.storage.e2 e2Var = viewHolder.f61361e;
                if (e2Var != null) {
                    strI0 = e2Var.I0(strH1);
                }
            } else {
                strI0 = d3VarN.F0();
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
                strI0 = d3VarN.F0();
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
                strI0 = d3VarN.k2();
            }
            ((n60.k) ((o60.z) bv4.n0.c(o60.z.class))).getClass();
            ?? A = vx0.c.a(d3VarN, strI0);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str = A != 0 ? A : "";
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(viewHolder.f61360d, str, textSize);
        }
        textView.setText(spannableStringJ);
        rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
        String strH12 = d3Var.h1();
        ImageView imageView = viewHolder.f61363g;
        ((com.tencent.mm.feature.avatar.w) zVar).aa(imageView, strH12);
        TextView textView2 = viewHolder.f61365i;
        if (textView2 != null) {
            oj.p0(textView2.getPaint());
            textView2.setOnClickListener(new j6(viewHolder, d3Var));
        }
        if (imageView != null) {
            imageView.setOnClickListener(new k6(viewHolder, d3Var));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    /* renamed from: v */
    public l6 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        kotlin.jvm.internal.o.g(viewGroup, "viewGroup");
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        View viewInflate = ad.b(viewGroup.getContext()).inflate(R.layout.f44508sf, viewGroup, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new l6(context, this.f61275e, viewInflate, this.f61276f);
    }
}

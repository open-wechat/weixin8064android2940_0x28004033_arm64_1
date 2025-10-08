package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.List;
import wq4.jq1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class v50 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final md2.n4 f113390d;

    /* renamed from: e, reason: collision with root package name */
    public final List f113391e;

    /* renamed from: f, reason: collision with root package name */
    public final int f113392f;

    /* renamed from: g, reason: collision with root package name */
    public di5.l f113393g;

    public v50(md2.n4 uiMode) {
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        this.f113390d = uiMode;
        this.f113391e = new ArrayList();
        this.f113392f = 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f113391e).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((q50) ((ArrayList) this.f113391e).get(i16)).f112894a;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) {
        jq1 jq1Var;
        FinderContact finderContact;
        String username;
        FinderContact finderContact2;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (!(holder instanceof u50) || (jq1Var = ((q50) ((ArrayList) this.f113391e).get(i16)).f112895b) == null) {
            return;
        }
        u50 u50Var = (u50) holder;
        u50Var.f113283e.setText(String.valueOf(i16));
        String str = jq1Var.f402622h;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        u50Var.f113286h.setText(str);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        th1 th1Var = jq1Var.f402618d;
        String nickname = (th1Var == null || (finderContact2 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact2.getNickname();
        TextView textView = u50Var.f113284f;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, nickname, textSize));
        int i17 = jq1Var.f402619e;
        u50Var.f113285g.setText(i17 == 1 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.nnp, jq1Var.f402621g, Integer.valueOf(i17)) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.nno, jq1Var.f402621g, Integer.valueOf(i17)));
        View view = u50Var.itemView;
        v50 v50Var = u50Var.f113288m;
        view.setOnClickListener(new s50(v50Var, jq1Var));
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.N2;
        lf0.g gVar = new lf0.g();
        gVar.h("type", "1");
        th1 th1Var2 = jq1Var.f402618d;
        if (th1Var2 != null && (finderContact = (FinderContact) th1Var2.getCustom(0)) != null && (username = finderContact.getUsername()) != null) {
            str2 = username;
        }
        gVar.h("rank_username", str2);
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
        u50Var.itemView.post(new t50(jq1Var, u50Var, v50Var));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 0) {
            View viewInflate = com.tencent.mm.ui.ad.b(parent.getContext()).inflate(R.layout.e5x, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new r50(this, viewInflate);
        }
        View viewInflate2 = com.tencent.mm.ui.ad.b(parent.getContext()).inflate(R.layout.e5v, parent, false);
        kotlin.jvm.internal.o.d(viewInflate2);
        return new u50(this, viewInflate2);
    }
}

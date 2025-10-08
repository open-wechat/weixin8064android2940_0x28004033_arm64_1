package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class l6 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f61360d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.storage.e2 f61361e;

    /* renamed from: f, reason: collision with root package name */
    public final i6 f61362f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f61363g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f61364h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f61365i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(Context context, com.tencent.mm.storage.e2 e2Var, View itemView, i6 i6Var) {
        super(itemView);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f61360d = context;
        this.f61361e = e2Var;
        this.f61362f = i6Var;
        this.f61363g = (ImageView) itemView.findViewById(R.id.m7e);
        this.f61364h = (TextView) itemView.findViewById(R.id.cem);
        this.f61365i = (TextView) itemView.findViewById(R.id.q_b);
    }

    public static final String h(l6 l6Var, com.tencent.mm.storage.d3 d3Var) {
        String strI0;
        l6Var.getClass();
        kotlin.jvm.internal.o.d(d3Var);
        if (com.tencent.mm.sdk.platformtools.x8.K0(d3Var.F0())) {
            com.tencent.mm.storage.e2 e2Var = l6Var.f61361e;
            strI0 = e2Var != null ? e2Var.I0(d3Var.h1()) : null;
            if (strI0 == null) {
                strI0 = "";
            }
        } else {
            strI0 = d3Var.F0();
            kotlin.jvm.internal.o.d(strI0);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
            strI0 = d3Var.k2();
            kotlin.jvm.internal.o.f(strI0, "getDisplayNick(...)");
        }
        if (d3Var.u2()) {
            return strI0;
        }
        com.tencent.mm.storage.v9 v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(d3Var.h1());
        if (v9VarG0 == null || com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_conRemark)) {
            return strI0;
        }
        String str = v9VarG0.field_conRemark;
        kotlin.jvm.internal.o.f(str, "getConRemark(...)");
        return str;
    }
}

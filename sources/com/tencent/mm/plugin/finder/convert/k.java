package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.List;

/* loaded from: classes.dex */
public final class k extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.aef;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String nickname;
        sf2.i0 item = (sf2.i0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        FinderContact finderContact = item.f355403d;
        boolean zL3 = com.tencent.mm.storage.d3.L3(finderContact.getUsername());
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (zL3) {
            fj0.d dVarA = p1Var.a();
            oe2.w wVar = new oe2.w(finderContact.getHeadUrl(), null, 2, null);
            View viewN = holder.n(R.id.e_n);
            kotlin.jvm.internal.o.f(viewN, "getView(...)");
            dVarA.c(wVar, (ImageView) viewN, p1Var.h(oe2.o1.f319029h));
        } else {
            String headUrl = finderContact.getHeadUrl();
            if (headUrl == null || headUrl.length() == 0) {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa((ImageView) holder.n(R.id.e_n), finderContact.getUsername());
            } else {
                fj0.d dVarL = p1Var.l();
                oe2.w wVar2 = new oe2.w(finderContact.getHeadUrl(), null, 2, null);
                View viewN2 = holder.n(R.id.e_n);
                kotlin.jvm.internal.o.f(viewN2, "getView(...)");
                dVarL.c(wVar2, (ImageView) viewN2, p1Var.h(oe2.o1.f319033o));
            }
        }
        String nickname2 = finderContact.getNickname();
        if (nickname2 == null || nickname2.length() == 0) {
            String username = finderContact.getUsername();
            nickname = "";
            if (!com.tencent.mm.sdk.platformtools.x8.K0(username)) {
                bv4.m mVarC = bv4.n0.c(dz0.pa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                nickname = dz0.pa.q4((dz0.pa) mVarC, username == null ? "" : username, "", false, 4, null);
            }
        } else {
            nickname = finderContact.getNickname();
        }
        TextView textView = (TextView) holder.n(R.id.e_o);
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(holder.f20431e, nickname));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}

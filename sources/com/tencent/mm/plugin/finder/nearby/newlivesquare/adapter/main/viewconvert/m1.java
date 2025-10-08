package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import wq4.q04;

/* loaded from: classes2.dex */
public final class m1 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.c6s;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String string;
        ug2.p item = (ug2.p) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        q04 q04Var = item.getFeedObject().isLiveFeed() ? (q04) ph5.n0.X(item.getFeedObject().getLiveMediaList()) : (q04) ph5.n0.X(item.getFeedObject().getMediaList());
        string = "";
        if (q04Var != null) {
            String string2 = q04Var.getString(16);
            boolean z17 = x8.f182599a;
            if (string2 == null) {
                string2 = "";
            }
            String string3 = q04Var.getString(20);
            if (string3 == null) {
                string3 = "";
            }
            String strConcat = string2.concat(string3);
            if (x8.K0(strConcat)) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(q04Var.getString(1));
                String string4 = q04Var.getString(19);
                sb6.append(string4 != null ? string4 : "");
                string = sb6.toString();
            } else {
                string = strConcat;
            }
        }
        TextView textView = (TextView) holder.n(R.id.hmn);
        if (textView != null) {
            textView.setText(item.getFeedObject().getNickName());
        }
        ImageView imageView = (ImageView) holder.n(R.id.hkh);
        if (imageView != null) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.e().c(new oe2.z3(string, f40.f119621e), imageView, p1Var.h(oe2.o1.f319037s));
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}

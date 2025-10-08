package com.tencent.mm.voipmp.support.history;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.pluginsdk.ui.u;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import di5.p;
import java.util.List;
import kotlin.jvm.internal.o;
import nt0.x1;
import p53.u0;
import rt.z;

/* loaded from: classes3.dex */
public final class c extends r {
    public c(p onClickTalker) {
        o.g(onClickTalker, "onClickTalker");
    }

    @Override // c75.r
    public int e() {
        return R.layout.ddn;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        b item = (b) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        WeImageView weImageView = (WeImageView) holder.n(R.id.q1p);
        ((w) ((z) n0.c(z.class))).getClass();
        String str = item.f200411d;
        u.b(weImageView, str, 0.1f, true);
        ((o53.a) ((u0) n0.c(u0.class))).getClass();
        ((TextView) holder.n(R.id.q1q)).setText(x1.c(str));
        TextView textView = (TextView) holder.n(R.id.pxg);
        String str2 = item.f200412e;
        textView.setVisibility((str2 == null || o.b(str2, "")) ? 8 : 0);
        ((o53.a) ((u0) n0.c(u0.class))).getClass();
        ((TextView) holder.n(R.id.pxg)).setText(holder.f20431e.getString(R.string.f48161lf3, x1.c(str2)));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}

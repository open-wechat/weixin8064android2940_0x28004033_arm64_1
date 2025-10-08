package com.tencent.mm.plugin.exdevice.ui;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.List;
import wq4.dv2;

/* loaded from: classes7.dex */
public final class t2 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ExdeviceFollowsUI f94131e;

    public t2(ExdeviceFollowsUI exdeviceFollowsUI) {
        this.f94131e = exdeviceFollowsUI;
    }

    @Override // c75.r
    public int e() {
        return R.layout.a9r;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        r2 item = (r2) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
        ImageView imageView = (ImageView) holder.n(R.id.djg);
        dv2 dv2Var = item.f94094e;
        ((com.tencent.mm.feature.avatar.w) zVar).aa(imageView, dv2Var.f397674e);
        TextView textView = (TextView) holder.n(R.id.djh);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String str = dv2Var.f397674e;
        ((o53.a) u0Var).getClass();
        String strC = nt0.x1.c(str);
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        ExdeviceFollowsUI exdeviceFollowsUI = this.f94131e;
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(exdeviceFollowsUI, strC, textSize));
        int i18 = dv2Var.f397675f;
        ((TextView) holder.n(R.id.dic)).setText(String.valueOf(i18));
        if (i18 >= 10000) {
            ((TextView) holder.n(R.id.dic)).setTextColor(is4.a.d(exdeviceFollowsUI, R.color.f35769ld));
        } else {
            ((TextView) holder.n(R.id.dic)).setTextColor(is4.a.d(exdeviceFollowsUI, R.color.f35768lc));
        }
        holder.itemView.setOnClickListener(new s2(exdeviceFollowsUI, item));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}

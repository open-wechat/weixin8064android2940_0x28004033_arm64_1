package com.tencent.mm.plugin.textstatus.convert.album;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.c2;
import com.tencent.mm.plugin.textstatus.ui.e3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import e64.n1;
import e64.u0;
import ja0.k0;
import java.util.List;
import kotlin.jvm.internal.o;
import s44.f1;
import s44.n0;
import s44.p0;

/* loaded from: classes10.dex */
public final class a extends r {

    /* renamed from: e, reason: collision with root package name */
    public final View.OnLongClickListener f163309e;

    public a(View.OnLongClickListener longClickListener) {
        o.g(longClickListener, "longClickListener");
        this.f163309e = longClickListener;
    }

    @Override // c75.r
    public int e() {
        return R.layout.cyk;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        u54.a item = (u54.a) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        m2.j("MicroMsg.TextStatus.AlbumItemConvert", "onBindViewHolder", null);
        Object obj = holder.f20434h;
        o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.api.IStatusCardView");
        n0 n0Var = (n0) obj;
        n0Var.getView().setTag(R.id.ipp, item);
        n0Var.getView().setOnLongClickListener(this.f163309e);
        n0Var.getView().setTag(R.id.nwq, Integer.valueOf(i16));
        View view = n0Var.getView();
        n1 n1Var = item.f370156d;
        view.setTag(R.id.nwo, n1Var);
        if (n0Var instanceof p0) {
            u0 u0Var = new u0();
            u0Var.f219353d = n1Var.f219252g + n1Var.f219254i;
            String strA = tf1.a.a();
            o.f(strA, "username(...)");
            ((p0) n0Var).j(strA, item.f370157e, u0Var);
        }
        String str = item.f370158f;
        boolean z17 = true;
        if (str == null || wk5.n0.K(str)) {
            ((TextView) holder.n(R.id.oqw)).setVisibility(8);
        } else {
            TextView textView = (TextView) holder.n(R.id.oqw);
            textView.setVisibility(0);
            textView.setText(item.f370158f);
        }
        String str2 = item.f370159g;
        if (str2 != null && !wk5.n0.K(str2)) {
            z17 = false;
        }
        if (z17) {
            ((TextView) holder.n(R.id.oo6)).setVisibility(8);
            return;
        }
        TextView textView2 = (TextView) holder.n(R.id.oo6);
        textView2.setVisibility(0);
        textView2.setText(item.f370159g);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
        m2.j("MicroMsg.TextStatus.AlbumItemConvert", "onCreateViewHolder", null);
        View view = holder.itemView;
        o.e(view, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) view;
        f1 f1Var = new f1();
        f1Var.i(true);
        f1Var.r(true);
        f1Var.f351824e = true;
        f1Var.f351826g = 6;
        f1Var.f351823d = (f1Var.f351823d & (-4097)) | 2048;
        k0 k0Var = (k0) bv4.n0.c(k0.class);
        Context context = recyclerView.getContext();
        ((ia0.f1) k0Var).getClass();
        o.g(context, "context");
        e3 c2Var = f1Var.k(TPMediaCodecProfileLevel.HEVCMainTierLevel62) ? new c2(context, f1Var) : new e3(context, f1Var);
        View view2 = c2Var.f163929m;
        linearLayout.addView(view2);
        holder.f20434h = c2Var;
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).width = -1;
    }
}

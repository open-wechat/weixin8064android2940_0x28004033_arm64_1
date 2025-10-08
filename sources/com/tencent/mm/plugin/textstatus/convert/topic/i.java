package com.tencent.mm.plugin.textstatus.convert.topic;

import android.content.Context;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.textstatus.RepairerConfigTextStatusProfileShowDebugInfo;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;
import nt0.x1;
import p53.u0;
import v55.c1;

/* loaded from: classes10.dex */
public final class i extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public di5.l f163390e;

    @Override // c75.r
    public int e() {
        return R.layout.d06;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        LinearLayout linearLayout;
        d item = (d) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        String str = item.f163361e;
        boolean z17 = false;
        if (kotlin.jvm.internal.o.b(str, "arrow@name")) {
            ((LinearLayout) holder.itemView.findViewById(R.id.ii7)).setVisibility(8);
            WeImageView weImageView = (WeImageView) holder.itemView.findViewById(R.id.hk9);
            weImageView.setVisibility(0);
            weImageView.setOnClickListener(new f(this, item));
            return;
        }
        ((o53.a) ((u0) bv4.n0.c(u0.class))).getClass();
        String strC = x1.c(str);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.ooa);
        if (textView != null) {
            textView.setText(strC);
        }
        TextView textView2 = (TextView) holder.itemView.findViewById(R.id.ooa);
        if (textView2 != null) {
            b64.f fVar = item.f163363g;
            if (fVar != null && !fVar.P0()) {
                z17 = true;
            }
            Context context = holder.f20431e;
            if (z17) {
                textView2.setTextColor(context.getResources().getColor(R.color.f35557fa));
            } else {
                textView2.setTextColor(context.getResources().getColor(R.color.FG_2));
            }
        }
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.hke);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, str);
        imageView.setTag("status_avatar_" + str);
        ((LinearLayout) holder.itemView.findViewById(R.id.ii7)).setOnClickListener(new g(holder, item, imageView));
        if (1 == c1.f378898a.g(new RepairerConfigTextStatusProfileShowDebugInfo())) {
            if ((vs4.c.a() || v9.f182561c) && (linearLayout = (LinearLayout) holder.itemView.findViewById(R.id.ii7)) != null) {
                linearLayout.setOnLongClickListener(new h(item, holder));
            }
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}

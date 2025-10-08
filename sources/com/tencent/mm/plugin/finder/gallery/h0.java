package com.tencent.mm.plugin.finder.gallery;

import android.content.Context;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import java.util.List;

/* loaded from: classes2.dex */
public final class h0 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f105536e;

    public h0(boolean z16) {
        this.f105536e = z16;
    }

    @Override // c75.r
    public int e() {
        return R.layout.ajm;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        j0 item = (j0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.ohd);
        Context context = holder.f20431e;
        i0 i0Var = item.f105552d;
        if (textView != null) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str = i0Var.f105550b;
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str));
        }
        boolean z17 = item.f105553e;
        boolean z18 = this.f105536e;
        if (z17) {
            if (z18) {
                if (textView != null) {
                    textView.setTextColor(context.getResources().getColor(R.color.f35393an));
                }
            } else if (textView != null) {
                textView.setTextColor(context.getResources().getColor(R.color.FG_0));
            }
            oj.o0(textView.getPaint(), 0.8f);
        } else {
            if (z18) {
                if (textView != null) {
                    textView.setTextColor(context.getResources().getColor(R.color.BW_100_Alpha_0_5));
                }
            } else if (textView != null) {
                textView.setTextColor(context.getResources().getColor(R.color.FG_1));
            }
            oj.o0(textView.getPaint(), 0.1f);
        }
        m2.j("Finder.FinderAlbumFilterConvert", "item hash:" + item.hashCode() + ", topic:" + i0Var.f105550b + ", selected:" + item.f105553e, null);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = (TextView) holder.n(R.id.ohd);
        if (textView != null) {
            textView.setTextSize(1, 14.0f);
        }
    }
}

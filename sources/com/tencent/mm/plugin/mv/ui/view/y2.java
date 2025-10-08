package com.tencent.mm.plugin.mv.ui.view;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.List;

/* loaded from: classes3.dex */
public final class y2 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicMvLyricView f143173e;

    public y2(MusicMvLyricView musicMvLyricView) {
        this.f143173e = musicMvLyricView;
    }

    @Override // c75.r
    public int e() {
        return R.layout.c4z;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        w2 item = (w2) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.j7p);
        v2 v2Var = item.f143161d;
        if (textView != null) {
            textView.setText(v2Var.f143150e);
        }
        TextView textView2 = (TextView) holder.n(R.id.j7p);
        if (textView2 != null) {
            textView2.setContentDescription(v2Var.f143150e);
        }
        View viewN = holder.n(R.id.by8);
        MusicMvLyricView musicMvLyricView = this.f143173e;
        viewN.setOnClickListener(new x2(musicMvLyricView));
        oj.n0(((TextView) holder.n(R.id.j7p)).getPaint());
        if (v2Var.f143151f) {
            TextView textView3 = (TextView) holder.n(R.id.j7p);
            if (textView3 != null) {
                textView3.setTextColor(musicMvLyricView.getContext().getResources().getColor(R.color.f35393an));
                return;
            }
            return;
        }
        TextView textView4 = (TextView) holder.n(R.id.j7p);
        if (textView4 != null) {
            textView4.setTextColor(musicMvLyricView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}

package com.tencent.mm.plugin.finder.convert;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderEnhanceActionEvent;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class yf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ag f99321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderEnhanceActionEvent f99322e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf(ag agVar, FinderEnhanceActionEvent finderEnhanceActionEvent) {
        super(0);
        this.f99321d = agVar;
        this.f99322e = finderEnhanceActionEvent;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView;
        RecyclerView recyclerView = this.f99321d.C;
        androidx.recyclerview.widget.c2 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        FinderEnhanceActionEvent finderEnhanceActionEvent = this.f99322e;
        c75.s0 s0Var = wxRecyclerAdapter != null ? (c75.s0) c75.n0.V(wxRecyclerAdapter, finderEnhanceActionEvent.f51619g.f212587a, false, 2, null) : null;
        if (s0Var != null) {
            Object obj = s0Var.f20435i;
            kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
            int i16 = ag.X;
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.f119109l5).getValue()).p()).intValue() == 1 && (textView = (TextView) s0Var.n(R.id.o2w)) != null) {
                int i17 = finderEnhanceActionEvent.f51619g.f212588b;
                if (i17 == -100) {
                    textView.setText("disable");
                    textView.setBackgroundResource(R.drawable.b5s);
                } else if (i17 == 4) {
                    textView.setText("preload...");
                } else if (i17 == 6) {
                    StringBuilder sb6 = new StringBuilder(FlattProperty.PROC_ALL);
                    dl.db dbVar = finderEnhanceActionEvent.f51619g;
                    sb6.append(dbVar.f212589c);
                    sb6.append("ms\ncgi");
                    sb6.append(dbVar.f212590d);
                    sb6.append("ms\npld");
                    sb6.append(dbVar.f212591e);
                    sb6.append("ms\ncnt");
                    sb6.append(dbVar.f212592f);
                    textView.setText(sb6.toString());
                } else if (i17 == -3 || i17 == -2 || i17 == -1) {
                    textView.setText(String.valueOf(i17));
                    textView.setBackgroundResource(R.drawable.b5t);
                } else if (i17 == 1) {
                    textView.setBackgroundResource(R.drawable.b5r);
                    textView.animate().cancel();
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    textView.animate().setDuration(500L).setListener(null).alpha(1.0f).start();
                    textView.setText("...");
                } else if (i17 == 2) {
                    textView.setText("cgi...");
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

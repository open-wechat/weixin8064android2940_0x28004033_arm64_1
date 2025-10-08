package com.tencent.mm.plugin.finder.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class lk extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final SettingFragment f121795e;

    public lk(SettingFragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f121795e = fragment;
    }

    @Override // c75.r
    public int e() {
        return R.layout.afz;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r1, c75.c r2, int r3, int r4, boolean r5, java.util.List r6) {
        /*
            r0 = this;
            o32.g r2 = (o32.g) r2
            java.lang.String r3 = "holder"
            kotlin.jvm.internal.o.g(r1, r3)
            java.lang.String r3 = "item"
            kotlin.jvm.internal.o.g(r2, r3)
            java.util.List r3 = r2.i()
            r4 = 2131310421(0x7f093755, float:1.8239154E38)
            android.view.View r4 = r1.n(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            kotlin.jvm.internal.o.d(r4)
            com.tencent.mm.ui.sj.a(r4)
            java.lang.String r5 = r2.f316324d
            r4.setText(r5)
            r4 = 2131322491(0x7f09667b, float:1.8263634E38)
            android.view.View r1 = r1.n(r4)
            android.widget.TextView r1 = (android.widget.TextView) r1
            boolean r4 = r2 instanceof q32.a
            if (r4 == 0) goto L43
            int r3 = r2.f316325e
            r4 = 1
            if (r3 != r4) goto L39
            java.lang.String r2 = "TRUE"
            goto L65
        L39:
            if (r3 != 0) goto L3e
            java.lang.String r2 = "FALSE"
            goto L65
        L3e:
            java.lang.String r2 = r2.n()
            goto L65
        L43:
            boolean r4 = r2 instanceof o32.h
            if (r4 != 0) goto L63
            int r4 = r2.f316325e
            if (r4 >= 0) goto L50
            java.lang.String r2 = r2.n()
            goto L65
        L50:
            if (r4 < 0) goto L63
            java.util.LinkedList r3 = (java.util.LinkedList) r3
            int r5 = r3.size()
            if (r4 >= r5) goto L63
            int r2 = r2.f316325e
            java.lang.Object r2 = r3.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            goto L65
        L63:
            java.lang.String r2 = ""
        L65:
            r1.setText(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.lk.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        holder.itemView.setOnClickListener(new gk(holder, this));
        holder.itemView.setOnLongClickListener(new ik(holder, this));
    }
}

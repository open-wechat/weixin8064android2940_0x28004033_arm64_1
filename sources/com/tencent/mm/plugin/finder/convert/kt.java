package com.tencent.mm.plugin.finder.convert;

import android.view.animation.AlphaAnimation;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes3.dex */
public final class kt extends c75.r {
    static {
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        fVar.f270473g = R.raw.finder_filled_activity;
        a20 a20Var = a20.f118939a;
        fVar.f270472f = a20Var.M0();
        fVar.f270471e = a20Var.N0();
        fVar.f270476j = new AlphaAnimation(0.0f, 1.0f);
        fVar.a();
    }

    @Override // c75.r
    public int e() {
        return R.layout.b8m;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00de  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r9, c75.c r10, int r11, int r12, boolean r13, java.util.List r14) throws android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            sf2.w r10 = (sf2.w) r10
            java.lang.String r11 = "holder"
            kotlin.jvm.internal.o.g(r9, r11)
            java.lang.String r11 = "item"
            kotlin.jvm.internal.o.g(r10, r11)
            r11 = 2131318325(0x7f095635, float:1.8255185E38)
            android.view.View r11 = r9.n(r11)
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            r12 = 2131318327(0x7f095637, float:1.8255189E38)
            android.view.View r12 = r9.n(r12)
            android.widget.ImageView r12 = (android.widget.ImageView) r12
            r13 = 2131318329(0x7f095639, float:1.8255193E38)
            android.view.View r13 = r9.n(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r14 = 2131318328(0x7f095638, float:1.825519E38)
            android.view.View r14 = r9.n(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            wq4.sw0 r10 = r10.f355634d
            r0 = 5
            java.lang.String r1 = r10.getString(r0)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L44
            int r1 = r1.length()
            if (r1 != 0) goto L42
            goto L44
        L42:
            r1 = r3
            goto L45
        L44:
            r1 = r2
        L45:
            r4 = 8
            if (r1 == 0) goto L50
            r12.setVisibility(r3)
            r11.setVisibility(r4)
            goto L77
        L50:
            oe2.p1 r1 = oe2.p1.f319052a
            fj0.d r5 = r1.e()
            oe2.z3 r6 = new oe2.z3
            java.lang.String r0 = r10.getString(r0)
            if (r0 != 0) goto L60
            java.lang.String r0 = ""
        L60:
            com.tencent.mm.plugin.finder.storage.f40 r7 = com.tencent.mm.plugin.finder.storage.f40.f119621e
            r6.<init>(r0, r7)
            kotlin.jvm.internal.o.d(r11)
            oe2.o1 r0 = oe2.o1.f319025d
            ij0.i r0 = r1.h(r0)
            r5.c(r6, r11, r0)
            r11.setVisibility(r3)
            r12.setVisibility(r4)
        L77:
            r11 = 17
            long r11 = r10.getLong(r11)
            boolean r11 = j42.v.c(r11)
            r12 = 2
            if (r11 == 0) goto Lad
            android.content.Context r11 = r9.f20431e
            android.content.res.Resources r11 = r11.getResources()
            java.lang.Object[] r0 = new java.lang.Object[r12]
            com.tencent.mm.protobuf.f r1 = r10.getCustom(r2)
            com.tencent.mm.protocal.protobuf.FinderContact r1 = (com.tencent.mm.protocal.protobuf.FinderContact) r1
            if (r1 == 0) goto L99
            java.lang.String r1 = r1.getNickname()
            goto L9a
        L99:
            r1 = 0
        L9a:
            r0[r3] = r1
            java.lang.String r1 = r10.getString(r12)
            r0[r2] = r1
            r1 = 2131761617(0x7f1019d1, float:1.9154288E38)
            java.lang.String r11 = r11.getString(r1, r0)
            r13.setText(r11)
            goto Lb4
        Lad:
            java.lang.String r11 = r10.getString(r12)
            r13.setText(r11)
        Lb4:
            r11 = 7
            int r11 = r10.getInteger(r11)
            java.lang.String r11 = com.tencent.mm.plugin.finder.assist.w2.g(r12, r11)
            r13 = 18
            com.tencent.mm.protobuf.f r10 = r10.getCustom(r13)
            wq4.xw0 r10 = (wq4.xw0) r10
            if (r10 == 0) goto Lde
            java.lang.String r10 = r10.getString(r12)
            if (r10 == 0) goto Lde
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r11)
            r12.append(r10)
            java.lang.String r10 = r12.toString()
            if (r10 != 0) goto Lf4
        Lde:
            android.view.View r9 = r9.itemView
            android.content.res.Resources r9 = r9.getResources()
            r10 = 2131761612(0x7f1019cc, float:1.9154278E38)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            java.lang.String r10 = r9.getString(r10, r11)
            java.lang.String r9 = "getString(...)"
            kotlin.jvm.internal.o.f(r10, r9)
        Lf4:
            r14.setText(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.kt.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}

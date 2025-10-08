package qd2;

import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class q extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.alt;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r4, c75.c r5, int r6, int r7, boolean r8, java.util.List r9) {
        /*
            r3 = this;
            qd2.p r5 = (qd2.p) r5
            java.lang.String r6 = "holder"
            kotlin.jvm.internal.o.g(r4, r6)
            java.lang.String r6 = "item"
            kotlin.jvm.internal.o.g(r5, r6)
            r6 = 2131320827(0x7f095ffb, float:1.826026E38)
            android.view.View r4 = r4.n(r6)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r6 = 0
            if (r9 == 0) goto L1d
            java.lang.Object r7 = ph5.n0.X(r9)
            goto L1e
        L1d:
            r7 = r6
        L1e:
            boolean r8 = r7 instanceof java.lang.String
            r9 = 1
            r0 = 0
            if (r8 == 0) goto L35
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            int r8 = r7.length()
            if (r8 != 0) goto L2e
            r8 = r9
            goto L2f
        L2e:
            r8 = r0
        L2f:
            if (r8 != 0) goto L35
            r4.setText(r7)
            goto L74
        L35:
            wq4.gk1 r5 = r5.f335614g
            if (r5 == 0) goto L71
            com.tencent.mm.protobuf.f r7 = r5.getCustom(r0)
            wq4.tx2 r7 = (wq4.tx2) r7
            if (r7 == 0) goto L71
            java.util.LinkedList r7 = r7.getList(r0)
            if (r7 == 0) goto L71
            java.util.Iterator r7 = r7.iterator()
        L4b:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L68
            java.lang.Object r8 = r7.next()
            r1 = r8
            wq4.qs3 r1 = (wq4.qs3) r1
            int r1 = r1.getInteger(r9)
            int r2 = r5.getInteger(r9)
            if (r1 != r2) goto L64
            r1 = r9
            goto L65
        L64:
            r1 = r0
        L65:
            if (r1 == 0) goto L4b
            goto L69
        L68:
            r8 = r6
        L69:
            wq4.qs3 r8 = (wq4.qs3) r8
            if (r8 == 0) goto L71
            java.lang.String r6 = r8.getString(r0)
        L71:
            r4.setText(r6)
        L74:
            r5 = 1065353216(0x3f800000, float:1.0)
            r4.setAlpha(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qd2.q.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}

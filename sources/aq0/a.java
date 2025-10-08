package aq0;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class a extends ro0.c {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f8682d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f8683e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f8682d = (TextView) this.itemView.findViewById(R.id.rwv);
        this.f8683e = (TextView) this.itemView.findViewById(R.id.rwu);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    @Override // ro0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(java.lang.Object r12, int r13) {
        /*
            r11 = this;
            dq0.a r12 = (dq0.a) r12
            java.lang.String r13 = "data"
            kotlin.jvm.internal.o.g(r12, r13)
            wq4.m95 r12 = r12.f215418a
            r13 = 0
            java.lang.String r0 = r12.getString(r13)
            android.widget.TextView r1 = r11.f8682d
            r1.setText(r0)
            android.widget.TextView r0 = r11.f8683e
            java.lang.String r1 = "tvTipView"
            kotlin.jvm.internal.o.f(r0, r1)
            r1 = 1
            java.lang.String r2 = r12.getString(r1)
            if (r2 == 0) goto L2f
            int r2 = r2.length()
            if (r2 <= 0) goto L2a
            r2 = r1
            goto L2b
        L2a:
            r2 = r13
        L2b:
            if (r2 != r1) goto L2f
            r2 = r1
            goto L30
        L2f:
            r2 = r13
        L30:
            if (r2 == 0) goto L34
            r2 = r13
            goto L36
        L34:
            r2 = 8
        L36:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.ThreadLocal r3 = je0.c.f279565a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r10.add(r2)
            java.util.Collections.reverse(r10)
            java.lang.Object[] r3 = r10.toArray()
            java.lang.String r4 = "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/RecommendTitleAdapter$Holder"
            java.lang.String r5 = "bind"
            java.lang.String r6 = "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/RecommendTitleItem;I)V"
            java.lang.String r7 = "android/view/View_EXEC_"
            java.lang.String r8 = "setVisibility"
            java.lang.String r9 = "(I)V"
            r2 = r0
            ie0.a.d(r2, r3, r4, r5, r6, r7, r8, r9)
            java.lang.Object r13 = r10.get(r13)
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            r0.setVisibility(r13)
            java.lang.String r3 = "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/RecommendTitleAdapter$Holder"
            java.lang.String r4 = "bind"
            java.lang.String r5 = "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/RecommendTitleItem;I)V"
            java.lang.String r6 = "android/view/View_EXEC_"
            java.lang.String r7 = "setVisibility"
            java.lang.String r8 = "(I)V"
            ie0.a.f(r2, r3, r4, r5, r6, r7, r8)
            java.lang.String r12 = r12.getString(r1)
            r0.setText(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: aq0.a.h(java.lang.Object, int):void");
    }
}

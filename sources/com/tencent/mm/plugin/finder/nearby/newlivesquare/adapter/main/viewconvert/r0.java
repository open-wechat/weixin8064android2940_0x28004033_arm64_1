package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;

/* loaded from: classes2.dex */
public final class r0 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.dv1;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00a2  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r2, c75.c r3, int r4, int r5, boolean r6, java.util.List r7) {
        /*
            r1 = this;
            ug2.m r3 = (ug2.m) r3
            java.lang.String r4 = "holder"
            kotlin.jvm.internal.o.g(r2, r4)
            java.lang.String r4 = "item"
            kotlin.jvm.internal.o.g(r3, r4)
            r4 = 2131310198(0x7f093676, float:1.8238701E38)
            android.view.View r4 = r2.n(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r5 = 0
            r6 = 0
            r7 = 1
            if (r4 == 0) goto L56
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r3.getFeedObject()
            wq4.mj r0 = r0.getBizInfo()
            if (r0 == 0) goto L37
            java.lang.String r0 = r0.getString(r7)
            if (r0 == 0) goto L37
            int r0 = r0.length()
            if (r0 <= 0) goto L32
            r0 = r7
            goto L33
        L32:
            r0 = r6
        L33:
            if (r0 != r7) goto L37
            r0 = r7
            goto L38
        L37:
            r0 = r6
        L38:
            if (r0 == 0) goto L4b
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r3.getFeedObject()
            wq4.mj r0 = r0.getBizInfo()
            if (r0 == 0) goto L49
            java.lang.String r0 = r0.getString(r7)
            goto L53
        L49:
            r0 = r5
            goto L53
        L4b:
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r3.getFeedObject()
            android.text.SpannableString r0 = r0.getNickNameSpan()
        L53:
            r4.setText(r0)
        L56:
            r4 = 2131310197(0x7f093675, float:1.82387E38)
            android.view.View r2 = r2.n(r4)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto Lb7
            com.tencent.mm.plugin.finder.storage.FinderItem r4 = r3.getFeedObject()
            wq4.mj r4 = r4.getBizInfo()
            r0 = 2
            if (r4 == 0) goto L7e
            java.lang.String r4 = r4.getString(r0)
            if (r4 == 0) goto L7e
            int r4 = r4.length()
            if (r4 <= 0) goto L7a
            r4 = r7
            goto L7b
        L7a:
            r4 = r6
        L7b:
            if (r4 != r7) goto L7e
            r6 = r7
        L7e:
            if (r6 == 0) goto L8f
            com.tencent.mm.plugin.finder.storage.FinderItem r3 = r3.getFeedObject()
            wq4.mj r3 = r3.getBizInfo()
            if (r3 == 0) goto La2
            java.lang.String r3 = r3.getString(r0)
            goto La3
        L8f:
            com.tencent.mm.plugin.finder.storage.FinderItem r3 = r3.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderObject r3 = r3.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderContact r3 = r3.getContact()
            if (r3 == 0) goto La2
            java.lang.String r3 = r3.getHeadUrl()
            goto La3
        La2:
            r3 = r5
        La3:
            oe2.p1 r4 = oe2.p1.f319052a
            fj0.d r6 = r4.a()
            oe2.w r7 = new oe2.w
            r7.<init>(r3, r5, r0, r5)
            oe2.o1 r3 = oe2.o1.f319030i
            ij0.i r3 = r4.h(r3)
            r6.c(r7, r2, r3)
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.r0.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = (TextView) holder.n(R.id.rqu);
        if (textView != null) {
            sj.a(textView);
        }
    }
}

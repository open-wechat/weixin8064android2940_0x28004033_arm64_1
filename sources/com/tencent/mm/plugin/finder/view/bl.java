package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class bl extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f123886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f123887e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f123888f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerView f123889g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl(TextView textView, Context context, ArrayList arrayList, WxRecyclerView wxRecyclerView) {
        super(1);
        this.f123886d = textView;
        this.f123887e = context;
        this.f123888f = arrayList;
        this.f123889g = wxRecyclerView;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            int r0 = com.tencent.mm.plugin.finder.view.xl.f125344b
            r1 = 1
            r2 = 0
            android.content.Context r3 = r7.f123887e
            android.widget.TextView r4 = r7.f123886d
            if (r0 == r8) goto L47
            r0 = 3
            if (r8 != r0) goto L2c
            k12.b r0 = k12.b.f285577e
            r5 = 0
            q12.b r0 = k12.a.v2(r0, r2, r1, r5)
            if (r0 == 0) goto L27
            int r0 = r0.field_spamStatus
            if (r0 != r1) goto L22
            r0 = r1
            goto L23
        L22:
            r0 = r2
        L23:
            if (r0 != r1) goto L27
            r0 = r1
            goto L28
        L27:
            r0 = r2
        L28:
            if (r0 == 0) goto L2c
            r0 = r1
            goto L2d
        L2c:
            r0 = r2
        L2d:
            if (r0 != 0) goto L47
            r0 = 2131102590(0x7f060b7e, float:1.7817622E38)
            int r0 = r3.getColor(r0)
            r4.setTextColor(r0)
            r0 = 2131232953(0x7f0808b9, float:1.808203E38)
            android.graphics.drawable.Drawable r0 = r3.getDrawable(r0)
            r4.setBackground(r0)
            r4.setEnabled(r1)
            goto L5e
        L47:
            r0 = 2131099676(0x7f06001c, float:1.7811712E38)
            int r0 = r3.getColor(r0)
            r4.setTextColor(r0)
            r0 = 2131232834(0x7f080842, float:1.8081788E38)
            android.graphics.drawable.Drawable r0 = r3.getDrawable(r0)
            r4.setBackground(r0)
            r4.setEnabled(r2)
        L5e:
            java.util.ArrayList r0 = r7.f123888f
            java.util.Iterator r0 = r0.iterator()
            r3 = r2
        L65:
            boolean r4 = r0.hasNext()
            r5 = -1
            if (r4 == 0) goto L81
            java.lang.Object r4 = r0.next()
            com.tencent.mm.plugin.finder.view.wk r4 = (com.tencent.mm.plugin.finder.view.wk) r4
            int r4 = r4.f125275e
            int r6 = com.tencent.mm.plugin.finder.view.xl.f125345c
            if (r4 != r6) goto L7a
            r4 = r1
            goto L7b
        L7a:
            r4 = r2
        L7b:
            if (r4 == 0) goto L7e
            goto L82
        L7e:
            int r3 = r3 + 1
            goto L65
        L81:
            r3 = r5
        L82:
            if (r3 == r5) goto L97
            int r0 = com.tencent.mm.plugin.finder.view.xl.f125345c
            if (r8 == r0) goto L97
            com.tencent.mm.view.recyclerview.WxRecyclerView r0 = r7.f123889g
            androidx.recyclerview.widget.c2 r0 = r0.getAdapter()
            if (r0 == 0) goto L97
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.notifyItemChanged(r3, r1)
        L97:
            com.tencent.mm.plugin.finder.view.xl.f125345c = r8
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.bl.invoke(java.lang.Object):java.lang.Object");
    }
}

package uw0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes13.dex */
public final class g0 extends f {

    /* renamed from: m, reason: collision with root package name */
    public final Context f376316m;

    /* renamed from: n, reason: collision with root package name */
    public final d f376317n;

    public g0(Context context, d listener) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f376316m = context;
        this.f376317n = listener;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f376306d.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getItemViewType(int r3) {
        /*
            r2 = this;
            if (r3 < 0) goto L11
            java.util.ArrayList r0 = r2.f376306d
            int r1 = r0.size()
            if (r3 >= r1) goto L11
            java.lang.Object r3 = r0.get(r3)
            uw0.a r3 = (uw0.a) r3
            goto L12
        L11:
            r3 = 0
        L12:
            if (r3 == 0) goto L19
            int r3 = r3.h()
            goto L1b
        L19:
            int r3 = r2.f376308f
        L1b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: uw0.g0.getItemViewType(int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r13, int r14) {
        /*
            r12 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.o.g(r13, r0)
            if (r14 < 0) goto L16
            java.util.ArrayList r0 = r12.f376306d
            int r1 = r0.size()
            if (r14 >= r1) goto L16
            java.lang.Object r0 = r0.get(r14)
            uw0.a r0 = (uw0.a) r0
            goto L17
        L16:
            r0 = 0
        L17:
            if (r0 != 0) goto L1a
            return
        L1a:
            java.lang.String r1 = r0.toString()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "Mp.SubscribeMsgListAdapter"
            java.lang.String r3 = "onBindViewHolder item: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
            boolean r1 = r13 instanceof uw0.d0
            java.lang.Object r0 = r0.f376289d
            if (r1 == 0) goto Ld4
            boolean r1 = r0 instanceof com.tencent.mm.msgsubscription.SubscribeMsgTmpItem
            if (r1 == 0) goto Ld4
            uw0.d0 r13 = (uw0.d0) r13
            com.tencent.mm.msgsubscription.SubscribeMsgTmpItem r0 = (com.tencent.mm.msgsubscription.SubscribeMsgTmpItem) r0
            android.view.View r9 = r13.f376303f
            r10 = 0
            if (r14 != 0) goto L3f
            r1 = 8
            goto L40
        L3f:
            r1 = r10
        L40:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.lang.ThreadLocal r2 = je0.c.f279565a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r11.add(r1)
            java.util.Collections.reverse(r11)
            java.lang.Object[] r2 = r11.toArray()
            java.lang.String r3 = "com/tencent/mm/msgsubscription/ui/SubscribeMsgListAdapter"
            java.lang.String r4 = "filling"
            java.lang.String r5 = "(Lcom/tencent/mm/msgsubscription/ui/SubscribeMsgListAdapter$SubscribeMsgListItemViewHolder;Lcom/tencent/mm/msgsubscription/SubscribeMsgTmpItem;I)V"
            java.lang.String r6 = "android/view/View_EXEC_"
            java.lang.String r7 = "setVisibility"
            java.lang.String r8 = "(I)V"
            r1 = r9
            ie0.a.d(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r1 = r11.get(r10)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r9.setVisibility(r1)
            java.lang.String r2 = "com/tencent/mm/msgsubscription/ui/SubscribeMsgListAdapter"
            java.lang.String r3 = "filling"
            java.lang.String r4 = "(Lcom/tencent/mm/msgsubscription/ui/SubscribeMsgListAdapter$SubscribeMsgListItemViewHolder;Lcom/tencent/mm/msgsubscription/SubscribeMsgTmpItem;I)V"
            java.lang.String r5 = "android/view/View_EXEC_"
            java.lang.String r6 = "setVisibility"
            java.lang.String r7 = "(I)V"
            r1 = r9
            ie0.a.f(r1, r2, r3, r4, r5, r6, r7)
            java.lang.String r1 = r0.f67682e
            android.widget.TextView r2 = r13.f376301d
            r2.setText(r1)
            uw0.d r1 = r12.f376317n
            boolean r1 = r1.b(r0)
            android.content.Context r2 = r12.f376316m
            if (r1 == 0) goto Lbd
            boolean r1 = r0.f67694t
            if (r1 == 0) goto La5
            boolean r1 = r0.f67695u
            if (r1 == 0) goto La5
            r1 = 2131757453(0x7f10098d, float:1.9145842E38)
            java.lang.String r1 = r2.getString(r1)
            goto Lc4
        La5:
            boolean r1 = r0.f67697w
            if (r1 == 0) goto Lb5
            boolean r1 = r0.f67698x
            if (r1 == 0) goto Lb5
            r1 = 2131757441(0x7f100981, float:1.9145818E38)
            java.lang.String r1 = r2.getString(r1)
            goto Lc4
        Lb5:
            r1 = 2131757452(0x7f10098c, float:1.914584E38)
            java.lang.String r1 = r2.getString(r1)
            goto Lc4
        Lbd:
            r1 = 2131757454(0x7f10098e, float:1.9145844E38)
            java.lang.String r1 = r2.getString(r1)
        Lc4:
            android.widget.TextView r2 = r13.f376302e
            r2.setText(r1)
            android.view.View r13 = r13.itemView
            uw0.f0 r1 = new uw0.f0
            r1.<init>(r12, r0, r14)
            r13.setOnClickListener(r1)
            goto Le5
        Ld4:
            boolean r14 = r13 instanceof uw0.e0
            if (r14 == 0) goto Le5
            boolean r14 = r0 instanceof java.lang.String
            if (r14 == 0) goto Le5
            uw0.e0 r13 = (uw0.e0) r13
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            android.widget.TextView r13 = r13.f376305d
            r13.setText(r0)
        Le5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uw0.g0.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        int i17 = this.f376307e;
        Context context = this.f376316m;
        if (i16 == i17) {
            View viewInflate = ad.b(context).inflate(R.layout.cxa, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new d0(viewInflate);
        }
        if (i16 == this.f376308f) {
            View viewInflate2 = ad.b(context).inflate(R.layout.eco, parent, false);
            kotlin.jvm.internal.o.d(viewInflate2);
            return new e0(viewInflate2);
        }
        View viewInflate3 = ad.b(context).inflate(R.layout.eco, parent, false);
        kotlin.jvm.internal.o.d(viewInflate3);
        return new e0(viewInflate3);
    }
}

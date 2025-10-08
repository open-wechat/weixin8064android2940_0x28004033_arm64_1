package ap2;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes6.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f8531d;

    /* renamed from: e */
    public final /* synthetic */ w f8532e;

    /* renamed from: f */
    public final /* synthetic */ ConstraintLayout f8533f;

    /* renamed from: g */
    public final /* synthetic */ TextView f8534g;

    public i(int i16, w wVar, ConstraintLayout constraintLayout, TextView textView) {
        this.f8531d = i16;
        this.f8532e = wVar;
        this.f8533f = constraintLayout;
        this.f8534g = textView;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r21) {
        /*
            r20 = this;
            r6 = r20
            java.lang.String r0 = "com/tencent/mm/plugin/finder/vote/adapter/FinderLiveAnchorVoteAdapter$VoteAddViewHolder$_onBindViewHolder$1"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = r21
            r4.add(r5)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r20
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            ap2.w r0 = r6.f8532e
            java.util.List r1 = r0.f8566e
            int r1 = r1.size()
            r2 = 1
            int r1 = r1 - r2
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.lang.String r4 = "onClick"
            java.lang.String r5 = "android/view/View$OnClickListener"
            java.lang.String r7 = "com/tencent/mm/plugin/finder/vote/adapter/FinderLiveAnchorVoteAdapter$VoteAddViewHolder$_onBindViewHolder$1"
            int r8 = r6.f8531d
            if (r8 != r1) goto Ld0
            java.util.List r1 = r0.f8566e
            java.lang.Object r1 = r1.get(r8)
            ap2.r r1 = (ap2.r) r1
            r9 = 2
            r1.f8558c = r9
            java.util.List r1 = r0.f8566e
            java.lang.Object r1 = r1.get(r8)
            ap2.r r1 = (ap2.r) r1
            r1.getClass()
            java.lang.String r9 = ""
            r1.f8556a = r9
            r0.f8574p = r8
            r0.notifyItemChanged(r8)
            int r1 = r0.f8567f
            android.widget.TextView r10 = r6.f8534g
            androidx.constraintlayout.widget.ConstraintLayout r11 = r6.f8533f
            if (r8 >= r1) goto Lc8
            java.util.List r1 = r0.f8566e
            java.lang.String r8 = "access$getDataList$p(...)"
            kotlin.jvm.internal.o.f(r1, r8)
            boolean r8 = r1.isEmpty()
            if (r8 == 0) goto L6e
        L6c:
            r1 = 0
            goto L88
        L6e:
            java.util.Iterator r1 = r1.iterator()
        L72:
            boolean r8 = r1.hasNext()
            if (r8 == 0) goto L6c
            java.lang.Object r8 = r1.next()
            ap2.r r8 = (ap2.r) r8
            int r8 = r8.f8558c
            if (r8 != r2) goto L84
            r8 = r2
            goto L85
        L84:
            r8 = 0
        L85:
            if (r8 == 0) goto L72
            r1 = r2
        L88:
            if (r1 == 0) goto L8e
            ie0.a.h(r6, r7, r5, r4, r3)
            return
        L8e:
            java.util.List r1 = r0.f8566e
            ap2.r r8 = new ap2.r
            ap2.s r15 = new ap2.s
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 7
            r19 = 0
            r13 = r15
            r12 = r15
            r15 = r16
            r16 = r17
            r17 = r18
            r18 = r19
            r13.<init>(r14, r15, r16, r17, r18)
            r8.<init>(r9, r12, r2)
            r1.add(r8)
            int r1 = r0.getItemCount()
            r0.notifyItemInserted(r1)
            int r1 = r0.getItemCount()
            r0.notifyItemChanged(r1)
            r0 = 0
            r11.setVisibility(r0)
            r0 = 8
            r10.setVisibility(r0)
            goto Ld0
        Lc8:
            r0 = 0
            r1 = 4
            r11.setVisibility(r1)
            r10.setVisibility(r0)
        Ld0:
            ie0.a.h(r6, r7, r5, r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ap2.i.onClick(android.view.View):void");
    }
}

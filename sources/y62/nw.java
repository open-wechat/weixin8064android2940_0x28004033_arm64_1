package y62;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.ye4;

/* loaded from: classes3.dex */
public final class nw implements g62.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rw f431375d;

    public nw(rw rwVar) {
        this.f431375d = rwVar;
    }

    @Override // g62.h
    public void f() {
        wq4.h7 h7Var;
        rw rwVar = this.f431375d;
        ViewGroup viewGroup = (ViewGroup) rwVar.F3(R.id.r6v);
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        TextView textViewQ3 = rwVar.Q3();
        if (textViewQ3 != null) {
            textViewQ3.setTextSize(2, 10.0f);
        }
        ye4 ye4Var = (ye4) ((zd2.c6) rwVar.business(zd2.c6.class)).f443663t1.getValue();
        rwVar.S3((ye4Var == null || (h7Var = (wq4.h7) ye4Var.getCustom(3)) == null) ? null : h7Var.getString(0), 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // g62.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object l(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof y62.lw
            if (r0 == 0) goto L13
            r0 = r7
            y62.lw r0 = (y62.lw) r0
            int r1 = r0.f431218g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f431218g = r1
            goto L18
        L13:
            y62.lw r0 = new y62.lw
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f431216e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f431218g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            java.lang.Object r0 = r0.f431215d
            y62.nw r0 = (y62.nw) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L40
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.f431215d = r6
            r0.f431218g = r4
            if (r3 != r1) goto L3f
            return r1
        L3f:
            r0 = r6
        L40:
            y62.rw r7 = r0.f431375d
            com.tencent.mm.view.MMPAGView r0 = r7.O3()
            r1 = 0
            if (r0 == 0) goto L4e
            android.graphics.Bitmap r0 = r0.getBitmap()
            goto L4f
        L4e:
            r0 = r1
        L4f:
            r2 = 2131301741(0x7f09156d, float:1.8221548E38)
            android.view.View r4 = r7.findViewById(r2)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r5 = 0
            if (r4 == 0) goto L61
            r4.setVisibility(r5)
            r4.setImageBitmap(r0)
        L61:
            com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout r4 = r7.P3()
            if (r4 == 0) goto L7b
            android.view.ViewGroup r4 = r4.getTargetLayout()
            if (r4 == 0) goto L7b
            android.view.View r2 = r4.findViewById(r2)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L7b
            r2.setVisibility(r5)
            r2.setImageBitmap(r0)
        L7b:
            com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout r0 = r7.P3()
            if (r0 == 0) goto L91
            android.view.ViewGroup r0 = r0.getTargetLayout()
            if (r0 == 0) goto L91
            r2 = 2131320053(0x7f095cf5, float:1.825869E38)
            android.view.View r0 = r0.findViewById(r2)
            android.widget.TextView r0 = (android.widget.TextView) r0
            goto L92
        L91:
            r0 = r1
        L92:
            if (r0 != 0) goto L95
            goto La2
        L95:
            android.widget.TextView r7 = r7.Q3()
            if (r7 == 0) goto L9f
            java.lang.CharSequence r1 = r7.getText()
        L9f:
            r0.setText(r1)
        La2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.nw.l(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // g62.h
    public void o(Bundle bundle) {
        rw rwVar = this.f431375d;
        ld2.u.p(rwVar, null, null, new mw(rwVar, null), 3, null);
    }
}

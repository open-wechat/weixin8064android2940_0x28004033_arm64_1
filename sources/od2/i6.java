package od2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class i6 implements com.tencent.mm.ui.contact.item.c {

    /* renamed from: a */
    public final /* synthetic */ j6 f318268a;

    public i6(j6 j6Var) {
        this.f318268a = j6Var;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup parent, View view) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.avn, parent, false);
        h6 h6Var = this.f318268a.F;
        kotlin.jvm.internal.o.e(h6Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.adapter.FinderLiveMultiChatRoomDataItem.FinderLiveMultiChatRoomViewHolder");
        View viewFindViewById = viewInflate.findViewById(R.id.fbp);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        h6Var.f318222a = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.fbt);
        kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        h6Var.f318223b = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.fbq);
        kotlin.jvm.internal.o.e(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById3;
        h6Var.f318224c = textView;
        textView.setVisibility(8);
        View viewFindViewById4 = viewInflate.findViewById(R.id.fbs);
        kotlin.jvm.internal.o.e(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        h6Var.f318225d = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.fbr);
        kotlin.jvm.internal.o.e(viewFindViewById5, "null cannot be cast to non-null type android.widget.CheckBox");
        h6Var.f318226e = (CheckBox) viewFindViewById5;
        viewInflate.setTag(h6Var);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View v16, com.tencent.mm.ui.contact.item.d data) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(data, "data");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0035  */
    @Override // com.tencent.mm.ui.contact.item.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.content.Context r6, com.tencent.mm.ui.contact.item.b r7, com.tencent.mm.ui.contact.item.d r8, boolean r9, boolean r10) throws android.content.res.Resources.NotFoundException {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.o.g(r8, r0)
            od2.h6 r7 = (od2.h6) r7
            od2.j6 r8 = (od2.j6) r8
            java.lang.String r0 = r8.f193896y
            if (r0 == 0) goto L35
            kotlin.jvm.internal.o.d(r0)
            int r0 = r0.length()
            if (r0 <= 0) goto L35
            java.lang.Class<rt.z> r0 = rt.z.class
            bv4.m r0 = bv4.n0.c(r0)
            rt.z r0 = (rt.z) r0
            android.widget.ImageView r1 = r7.f318222a
            java.lang.String r2 = r8.f193896y
            r3 = 1036831949(0x3dcccccd, float:0.1)
            com.tencent.mm.feature.avatar.w r0 = (com.tencent.mm.feature.avatar.w) r0
            r0.ma(r1, r2, r3)
            goto L40
        L35:
            android.widget.ImageView r0 = r7.f318222a
            kotlin.jvm.internal.o.d(r0)
            r1 = 2131232145(0x7f080591, float:1.808039E38)
            r0.setImageResource(r1)
        L40:
            java.lang.Class<q10.t> r0 = q10.t.class
            bv4.m r1 = bv4.n0.c(r0)
            q10.t r1 = (q10.t) r1
            java.lang.CharSequence r2 = r8.f193895x
            android.widget.TextView r3 = r7.f318223b
            o10.d0 r1 = (o10.d0) r1
            r1.getClass()
            com.tencent.mm.plugin.fts.ui.e3.a(r2, r3)
            java.lang.String r1 = r8.f193896y
            boolean r1 = nt0.b2.P(r1)
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L7c
            android.content.res.Resources r6 = r6.getResources()
            r1 = 2131691836(0x7f0f093c, float:1.9012755E38)
            android.graphics.drawable.Drawable r6 = r6.getDrawable(r1)
            int r1 = r6.getIntrinsicWidth()
            int r4 = r6.getIntrinsicHeight()
            r6.setBounds(r2, r2, r1, r4)
            android.widget.TextView r1 = r7.f318223b
            if (r1 == 0) goto L83
            r1.setCompoundDrawablesWithIntrinsicBounds(r3, r3, r6, r3)
            goto L83
        L7c:
            android.widget.TextView r6 = r7.f318223b
            if (r6 == 0) goto L83
            r6.setCompoundDrawablesWithIntrinsicBounds(r3, r3, r3, r3)
        L83:
            bv4.m r6 = bv4.n0.c(r0)
            q10.t r6 = (q10.t) r6
            java.lang.CharSequence r1 = r8.C
            android.widget.TextView r3 = r7.f318224c
            o10.d0 r6 = (o10.d0) r6
            r6.getClass()
            com.tencent.mm.plugin.fts.ui.e3.a(r1, r3)
            bv4.m r6 = bv4.n0.c(r0)
            q10.t r6 = (q10.t) r6
            java.lang.CharSequence r8 = r8.B
            android.widget.TextView r0 = r7.f318225d
            o10.d0 r6 = (o10.d0) r6
            r6.getClass()
            com.tencent.mm.plugin.fts.ui.e3.a(r8, r0)
            od2.j6 r6 = r5.f318268a
            boolean r6 = r6.f193914e
            if (r6 == 0) goto Lda
            r6 = 1
            if (r9 == 0) goto Lc1
            android.widget.CheckBox r8 = r7.f318226e
            if (r8 != 0) goto Lb5
            goto Lb8
        Lb5:
            r8.setChecked(r6)
        Lb8:
            android.widget.CheckBox r6 = r7.f318226e
            if (r6 != 0) goto Lbd
            goto Ld1
        Lbd:
            r6.setEnabled(r2)
            goto Ld1
        Lc1:
            android.widget.CheckBox r8 = r7.f318226e
            if (r8 != 0) goto Lc6
            goto Lc9
        Lc6:
            r8.setChecked(r10)
        Lc9:
            android.widget.CheckBox r8 = r7.f318226e
            if (r8 != 0) goto Lce
            goto Ld1
        Lce:
            r8.setEnabled(r6)
        Ld1:
            android.widget.CheckBox r6 = r7.f318226e
            if (r6 != 0) goto Ld6
            goto Le4
        Ld6:
            r6.setVisibility(r2)
            goto Le4
        Lda:
            android.widget.CheckBox r6 = r7.f318226e
            if (r6 != 0) goto Ldf
            goto Le4
        Ldf:
            r7 = 8
            r6.setVisibility(r7)
        Le4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: od2.i6.c(android.content.Context, com.tencent.mm.ui.contact.item.b, com.tencent.mm.ui.contact.item.d, boolean, boolean):void");
    }
}

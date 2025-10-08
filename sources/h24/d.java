package h24;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class d extends e {

    /* renamed from: d */
    public final TextView f258535d;

    /* renamed from: e */
    public final TextView f258536e;

    /* renamed from: f */
    public final RecyclerView f258537f;

    /* renamed from: g */
    public final k f258538g;

    /* renamed from: h */
    public final GridLayoutManager f258539h;

    /* renamed from: i */
    public final /* synthetic */ f f258540i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, View view) {
        super(fVar, view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f258540i = fVar;
        View viewFindViewById = view.findViewById(R.id.rf);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f258535d = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.re);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f258536e = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.rc);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f258537f = (RecyclerView) viewFindViewById3;
        this.f258538g = new k();
        this.f258539h = new GridLayoutManager(view.getContext(), 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    @Override // h24.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(int r15) {
        /*
            r14 = this;
            h24.f r0 = r14.f258540i
            java.util.ArrayList r1 = r0.f258545h
            java.lang.Object r1 = r1.get(r15)
            java.lang.String r2 = "get(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            h24.h r1 = (h24.h) r1
            r2 = 1
            if (r15 <= 0) goto L2e
            java.util.ArrayList r3 = r0.f258545h
            int r15 = r15 - r2
            java.lang.Object r3 = r3.get(r15)
            h24.h r3 = (h24.h) r3
            java.lang.String r3 = r3.f258551a
            java.lang.String r4 = r0.f258542e
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.D0(r3, r4)
            if (r3 != 0) goto L2e
            java.util.ArrayList r3 = r0.f258545h
            java.lang.Object r15 = r3.get(r15)
            h24.h r15 = (h24.h) r15
            goto L2f
        L2e:
            r15 = 0
        L2f:
            r0.getClass()
            android.widget.TextView r3 = r14.f258536e
            r4 = 0
            r3.setVisibility(r4)
            java.lang.String r11 = r1.f258551a
            java.lang.String r6 = ":"
            r7 = 0
            r8 = 0
            r9 = 6
            r10 = 0
            r5 = r11
            int r5 = wk5.n0.I(r5, r6, r7, r8, r9, r10)
            java.util.List r1 = r1.f258552b
            r6 = -1
            r12 = 8
            android.widget.TextView r13 = r14.f258535d
            if (r5 == r6) goto Lad
            java.lang.String r5 = ":"
            java.lang.String[] r6 = new java.lang.String[]{r5}
            r7 = 0
            r8 = 0
            r9 = 6
            r10 = 0
            r5 = r11
            java.util.List r5 = wk5.n0.b0(r5, r6, r7, r8, r9, r10)
            int r6 = r5.size()
            r7 = 2
            if (r6 != r7) goto Lb3
            java.lang.Object r2 = r5.get(r2)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3.setText(r2)
            if (r15 == 0) goto L83
            java.util.List r15 = r15.f258552b
            boolean r2 = r15.isEmpty()
            if (r2 == 0) goto L78
            goto L83
        L78:
            java.lang.Object r15 = r15.get(r4)
            e24.h r15 = (e24.h) r15
            e24.j r15 = r15.f218047p
            int r15 = r15.L
            goto L84
        L83:
            r15 = r4
        L84:
            java.lang.Object r2 = r1.get(r4)
            e24.h r2 = (e24.h) r2
            e24.j r2 = r2.f218047p
            int r2 = r2.L
            java.lang.Object r3 = r5.get(r4)
            java.lang.String r3 = (java.lang.String) r3
            int r15 = r15 / 10000
            int r2 = r2 / 10000
            if (r15 != 0) goto L9e
            int r5 = r0.f258546i
            if (r2 != r5) goto La2
        L9e:
            if (r15 == 0) goto La9
            if (r2 == r15) goto La9
        La2:
            r13.setVisibility(r4)
            r13.setText(r3)
            goto Lb3
        La9:
            r13.setVisibility(r12)
            goto Lb3
        Lad:
            r3.setText(r11)
            r13.setVisibility(r12)
        Lb3:
            androidx.recyclerview.widget.GridLayoutManager r15 = r14.f258539h
            androidx.recyclerview.widget.RecyclerView r2 = r14.f258537f
            r2.setLayoutManager(r15)
            h24.k r15 = r14.f258538g
            r2.setAdapter(r15)
            di5.l r0 = r0.f258549o
            r15.f258559e = r0
            java.lang.String r0 = "datas"
            kotlin.jvm.internal.o.g(r1, r0)
            java.util.ArrayList r0 = r15.f258558d
            r0.clear()
            r0.addAll(r1)
            r15.notifyDataSetChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h24.d.h(int):void");
    }
}

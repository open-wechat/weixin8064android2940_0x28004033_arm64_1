package od2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.EllipsizeTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.kr1;

/* loaded from: classes3.dex */
public final class f3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final ArrayList f318115d = new ArrayList();

    /* renamed from: e */
    public final ArrayList f318116e = new ArrayList();

    /* renamed from: f */
    public di5.a f318117f;

    /* renamed from: g */
    public di5.l f318118g;

    /* renamed from: h */
    public di5.l f318119h;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318116e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        z2 holder = (z2) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        ArrayList arrayList = this.f318116e;
        h0Var.f292782d = ((e3) arrayList.get(i16)).f318100a;
        EllipsizeTextView ellipsizeTextView = holder.f318748e;
        ellipsizeTextView.setVisibility(0);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String string = ((kr1) h0Var.f292782d).getString(1);
        ((w90.e) xVar).getClass();
        ellipsizeTextView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarB = p1Var.l().b(new oe2.w(((kr1) h0Var.f292782d).getString(4), null, 2, null), p1Var.h(oe2.o1.f319033o));
        b3 b3Var = new b3(holder);
        cVarB.getClass();
        cVarB.f247285d = b3Var;
        cVarB.f();
        holder.f318749f.setChecked(((e3) arrayList.get(i16)).f318101b);
        holder.f318750g.setOnClickListener(new c3(this, h0Var));
        holder.itemView.setOnClickListener(new d3(this, i16, holder));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.aua, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new z2(this, viewInflate);
    }

    public final List v() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f318116e;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((e3) next).f318101b) {
                arrayList3.add(next);
            }
        }
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            String string = ((e3) it5.next()).f318100a.getString(0);
            if (string != null) {
                arrayList.add(string);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w(java.lang.String r10) {
        /*
            r9 = this;
            java.lang.String r0 = "matchStr"
            kotlin.jvm.internal.o.g(r10, r0)
            java.util.ArrayList r0 = r9.f318116e
            r0.clear()
            int r1 = r10.length()
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L14
            r1 = r2
            goto L15
        L14:
            r1 = r3
        L15:
            java.util.ArrayList r4 = r9.f318115d
            if (r1 == 0) goto L1d
            r0.addAll(r4)
            goto L5f
        L1d:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r4 = r4.iterator()
        L26:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L5c
            java.lang.Object r5 = r4.next()
            r6 = r5
            od2.e3 r6 = (od2.e3) r6
            wq4.kr1 r6 = r6.f318100a
            java.lang.String r6 = r6.getString(r2)
            if (r6 == 0) goto L55
            java.util.Locale r7 = java.util.Locale.ROOT
            java.lang.String r6 = r6.toLowerCase(r7)
            java.lang.String r8 = "toLowerCase(...)"
            kotlin.jvm.internal.o.f(r6, r8)
            java.lang.String r7 = r10.toLowerCase(r7)
            kotlin.jvm.internal.o.f(r7, r8)
            boolean r6 = wk5.n0.y(r6, r7, r3)
            if (r6 != r2) goto L55
            r6 = r2
            goto L56
        L55:
            r6 = r3
        L56:
            if (r6 == 0) goto L26
            r1.add(r5)
            goto L26
        L5c:
            r0.addAll(r1)
        L5f:
            di5.l r10 = r9.f318119h
            if (r10 == 0) goto L72
            int r0 = r0.size()
            if (r0 != 0) goto L6a
            goto L6b
        L6a:
            r2 = r3
        L6b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r10.invoke(r0)
        L72:
            r9.notifyDataSetChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: od2.f3.w(java.lang.String):void");
    }
}

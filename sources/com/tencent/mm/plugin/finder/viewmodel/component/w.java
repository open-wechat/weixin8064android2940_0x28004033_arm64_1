package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class w extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f128142e;

    public static final void n(w wVar, Context context, String str, boolean z16) {
        wVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        sf2.x1.c(sf2.x1.f355650a, ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3(), str, z16 ? 1 : 2, -1L, false, 31, null, 6, 0L, com.tencent.mapsdk.internal.km.f31538e, null);
        b32.g gVar = b32.h.f11556a;
        ht4.e0 e0Var = b32.s1.E2;
        gVar.i(str, z16 ? b32.s1.G2 : 0);
    }

    @Override // c75.r
    public int e() {
        return R.layout.adc;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r21, c75.c r22, int r23, int r24, boolean r25, java.util.List r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 796
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.w.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.kbf);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        com.tencent.mm.ui.sj.a((TextView) viewN);
        RecyclerView recyclerView2 = (RecyclerView) holder.n(R.id.e0a);
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        int dimensionPixelSize = recyclerView2.getContext().getResources().getDimensionPixelSize(R.dimen.f36490c9);
        int dimensionPixelSize2 = recyclerView2.getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv);
        int dimensionPixelSize3 = recyclerView2.getContext().getResources().getDimensionPixelSize(R.dimen.f36506cn);
        Context context = recyclerView2.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        recyclerView2.setAdapter(new n(this, context, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3));
        recyclerView2.N(new o(this, dimensionPixelSize, dimensionPixelSize2));
        Context context2 = recyclerView2.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        String stringExtra = ((MMActivity) context2).getIntent().getStringExtra("profile_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        View viewN2 = holder.n(R.id.gak);
        kotlin.jvm.internal.o.f(viewN2, "getView(...)");
        s65.a1.h(viewN2, new u(holder, stringExtra));
        holder.n(R.id.gak).setOnClickListener(new v(holder, this, stringExtra));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(c75.s0 r6, com.tencent.mm.plugin.finder.viewmodel.component.x r7) {
        /*
            r5 = this;
            r0 = 2131308033(0x7f092e01, float:1.823431E38)
            android.view.View r0 = r6.n(r0)
            r1 = 2131308063(0x7f092e1f, float:1.823437E38)
            android.view.View r1 = r0.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r2 = 2131308032(0x7f092e00, float:1.8234308E38)
            android.view.View r2 = r0.findViewById(r2)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            com.tencent.mm.protocal.protobuf.FinderContact r7 = r7.f128233d
            java.lang.String r7 = r7.getUsername()
            if (r7 != 0) goto L23
            java.lang.String r7 = ""
        L23:
            b32.g r3 = b32.h.f11556a
            b32.s1 r7 = r3.b(r7)
            r3 = 0
            if (r7 == 0) goto L36
            int r7 = r7.field_follow_Flag
            ht4.e0 r4 = b32.s1.E2
            int r4 = b32.s1.G2
            if (r7 != r4) goto L36
            r7 = 1
            goto L37
        L36:
            r7 = r3
        L37:
            android.content.Context r6 = r6.f20431e
            if (r7 != 0) goto L6b
            r7 = 8
            r2.setVisibility(r7)
            android.content.res.Resources r7 = r6.getResources()
            r2 = 2131099790(0x7f06008e, float:1.7811943E38)
            int r7 = r7.getColor(r2)
            r0.setBackgroundColor(r7)
            android.content.Context r7 = r0.getContext()
            r0 = 2131762576(0x7f101d90, float:1.9156233E38)
            java.lang.String r7 = r7.getString(r0)
            r1.setText(r7)
            android.content.res.Resources r6 = r6.getResources()
            r7 = 2131102586(0x7f060b7a, float:1.7817614E38)
            int r6 = r6.getColor(r7)
            r1.setTextColor(r6)
            goto L98
        L6b:
            r2.setVisibility(r3)
            android.content.res.Resources r7 = r6.getResources()
            r2 = 2131101499(0x7f06073b, float:1.781541E38)
            int r7 = r7.getColor(r2)
            android.content.res.Resources r6 = r6.getResources()
            r2 = 2131099698(0x7f060032, float:1.7811757E38)
            int r6 = r6.getColor(r2)
            r0.setBackgroundColor(r7)
            android.content.Context r7 = r0.getContext()
            r0 = 2131762607(0x7f101daf, float:1.9156296E38)
            java.lang.String r7 = r7.getString(r0)
            r1.setText(r7)
            r1.setTextColor(r6)
        L98:
            kotlin.jvm.internal.o.d(r1)
            com.tencent.mm.ui.sj.a(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.w.o(c75.s0, com.tencent.mm.plugin.finder.viewmodel.component.x):void");
    }
}

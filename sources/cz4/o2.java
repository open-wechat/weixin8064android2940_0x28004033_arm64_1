package cz4;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class o2 implements ea.d {

    /* renamed from: d */
    public final /* synthetic */ v2 f207209d;

    public o2(v2 v2Var) {
        this.f207209d = v2Var;
    }

    @Override // ea.c
    public void W1(ea.i tab) {
        kotlin.jvm.internal.o.g(tab, "tab");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0049  */
    @Override // ea.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j1(ea.i r10) throws android.content.res.Resources.NotFoundException {
        /*
            r9 = this;
            java.lang.String r0 = "tab"
            kotlin.jvm.internal.o.g(r10, r0)
            cz4.v2 r0 = r9.f207209d
            java.util.ArrayList r1 = r0.f207258g
            int r2 = r0.f207264p
            java.lang.Object r1 = r1.get(r2)
            com.tencent.mm.ui.component.UIComponentFragment r1 = (com.tencent.mm.ui.component.UIComponentFragment) r1
            r1.U()
            androidx.viewpager.widget.ViewPager r1 = r0.C3()
            int r2 = r10.f219939e
            r1.setCurrentItem(r2)
            int r1 = r10.f219939e
            r0.f207264p = r1
            bz4.a r2 = bz4.a.f18829a
            java.lang.Class<cz4.z> r3 = cz4.z.class
            r4 = 1
            java.lang.String r5 = "activity"
            if (r1 == 0) goto L49
            androidx.appcompat.app.AppCompatActivity r1 = r0.getActivity()
            kotlin.jvm.internal.o.g(r1, r5)
            d05.z r6 = d05.z.f207384a
            d05.v r1 = r6.a(r1)
            androidx.lifecycle.c1 r1 = r1.a(r3)
            cz4.z r1 = (cz4.z) r1
            boolean r1 = r1.F3()
            if (r1 == 0) goto L45
            goto L49
        L45:
            int r1 = r0.f207264p
            int r1 = r1 + r4
            goto L4b
        L49:
            int r1 = r0.f207264p
        L4b:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "setCurrentTab >> "
            r6.<init>(r7)
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "MicroMsg.FTSMultiReporter"
            r8 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r7, r6, r8)
            bz4.a.f18833e = r1
            r1 = 2
            r2.e(r1)
            java.util.ArrayList r1 = r0.f207258g
            int r6 = r10.f219939e
            java.lang.Object r1 = r1.get(r6)
            com.tencent.mm.ui.component.UIComponentFragment r1 = (com.tencent.mm.ui.component.UIComponentFragment) r1
            r1.T()
            int r10 = r10.f219939e
            if (r10 != r4) goto Lda
            androidx.appcompat.app.AppCompatActivity r10 = r0.getActivity()
            kotlin.jvm.internal.o.g(r10, r5)
            d05.z r1 = d05.z.f207384a
            d05.v r10 = r1.a(r10)
            androidx.lifecycle.c1 r10 = r10.a(r3)
            cz4.z r10 = (cz4.z) r10
            boolean r10 = r10.F3()
            if (r10 == 0) goto Lda
            android.widget.TextView r10 = r0.f207260i
            if (r10 == 0) goto L9e
            r1 = 2131099698(0x7f060032, float:1.7811757E38)
            int r1 = r0.getColor(r1)
            r10.setTextColor(r1)
        L9e:
            kotlinx.coroutines.q2 r10 = r0.f207269u
            if (r10 == 0) goto La5
            kotlinx.coroutines.o2.a(r10, r8, r4, r8)
        La5:
            android.widget.TextView r10 = r0.f207262n
            r1 = 0
            if (r10 == 0) goto Lb1
            int r10 = r10.getVisibility()
            if (r10 != 0) goto Lb1
            goto Lb2
        Lb1:
            r4 = r1
        Lb2:
            if (r4 == 0) goto Lbe
            android.widget.TextView r10 = r0.f207262n
            if (r10 != 0) goto Lb9
            goto Lbe
        Lb9:
            r1 = 8
            r10.setVisibility(r1)
        Lbe:
            androidx.appcompat.app.AppCompatActivity r10 = r0.getActivity()
            kotlin.jvm.internal.o.g(r10, r5)
            d05.z r1 = d05.z.f207384a
            d05.v r10 = r1.a(r10)
            androidx.lifecycle.c1 r10 = r10.a(r3)
            cz4.z r10 = (cz4.z) r10
            boolean r10 = r10.f207297n
            if (r10 != 0) goto Lda
            r10 = 99
            r2.e(r10)
        Lda:
            androidx.appcompat.app.AppCompatActivity r10 = r0.getActivity()
            kotlin.jvm.internal.o.g(r10, r5)
            d05.z r0 = d05.z.f207384a
            d05.v r10 = r0.a(r10)
            java.lang.Class<cz4.k2> r0 = cz4.k2.class
            androidx.lifecycle.c1 r10 = r10.a(r0)
            cz4.k2 r10 = (cz4.k2) r10
            r10.B3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cz4.o2.j1(ea.i):void");
    }

    @Override // ea.c
    public void m2(ea.i tab) {
        kotlin.jvm.internal.o.g(tab, "tab");
        if (tab.f219939e == 1) {
            v2 v2Var = this.f207209d;
            AppCompatActivity activity = v2Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            if (((z) d05.z.f207384a.a(activity).a(z.class)).F3()) {
                TextView textView = v2Var.f207260i;
                if (textView != null) {
                    textView.setTextColor(v2Var.getColor(R.color.BW_0_Alpha_0_5));
                }
                AppCompatActivity activity2 = v2Var.getActivity();
                kotlin.jvm.internal.o.g(activity2, "activity");
                v2Var.f207268t = ((z) d05.z.f207384a.a(activity2).a(z.class)).E3();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiTabViewUIC", "lastShowImageNum >> " + v2Var.f207268t, null);
            }
        }
    }
}

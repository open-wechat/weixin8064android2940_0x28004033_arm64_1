package vf2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.nearby.NearbyHomeUIC;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class o0 extends yf2.b {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f381361h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ NearbyHomeUIC f381362i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(AppCompatActivity appCompatActivity, NearbyHomeUIC nearbyHomeUIC, ArrayList arrayList) {
        super((MMActivity) appCompatActivity, arrayList);
        this.f381361h = appCompatActivity;
        this.f381362i = nearbyHomeUIC;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
    }

    @Override // yf2.a
    public void a(boolean z16, int i16, AbsNearByFragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009e  */
    @Override // yf2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(int r9, int r10, int r11, int r12) {
        /*
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onFragmentChange from:"
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r1 = " to:"
            r0.append(r1)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r2 = "Finder.FragmentChangeObserver"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            java.lang.Class<yc2.h0> r0 = yc2.h0.class
            bv4.m r0 = bv4.n0.c(r0)
            r1 = r0
            yc2.h0 r1 = (yc2.h0) r1
            r2 = 0
            yc2.u1 r3 = yc2.u1.f434586f
            java.lang.String r4 = "94"
            yc2.w r5 = yc2.w.f434643e
            r6 = r11
            r7 = r12
            r1.Jb(r2, r3, r4, r5, r6, r7)
            com.tencent.mm.plugin.finder.nearby.NearbyHomeUIC r0 = r8.f381362i
            r0.f114538f = r10
            androidx.appcompat.app.AppCompatActivity r1 = r8.f381361h
            java.lang.String r2 = "activity"
            kotlin.jvm.internal.o.g(r1, r2)
            d05.z r3 = d05.z.f207384a
            d05.v r1 = r3.a(r1)
            java.lang.Class<vf2.m0> r4 = vf2.m0.class
            androidx.lifecycle.c1 r1 = r1.a(r4)
            java.lang.String r4 = "get(...)"
            kotlin.jvm.internal.o.f(r1, r4)
            vf2.m0 r1 = (vf2.m0) r1
            com.google.android.material.tabs.TabLayout r1 = r1.E3()
            if (r1 == 0) goto L65
            ea.i r1 = r1.k(r10)
            if (r1 == 0) goto L65
            boolean r4 = r1.a()
            if (r4 != 0) goto L65
            r1.b()
        L65:
            r1 = 1
            r4 = -1
            java.lang.Class<pp2.ja> r5 = pp2.ja.class
            if (r9 == r4) goto L8a
            if (r9 != r1) goto L6f
            if (r10 == 0) goto L73
        L6f:
            if (r9 != 0) goto Lb4
            if (r10 != r1) goto Lb4
        L73:
            androidx.appcompat.app.AppCompatActivity r9 = r0.getActivity()
            kotlin.jvm.internal.o.g(r9, r2)
            d05.v r9 = r3.a(r9)
            d05.c r9 = r9.c(r5)
            pp2.ja r9 = (pp2.ja) r9
            com.tencent.mm.plugin.finder.viewmodel.component.j70 r9 = (com.tencent.mm.plugin.finder.viewmodel.component.j70) r9
            r9.B3()
            goto Lb4
        L8a:
            if (r10 == 0) goto L9e
            if (r10 != r1) goto Lb4
            java.util.ArrayList r9 = r0.f114537e
            int r10 = r9.size()
            if (r10 <= r1) goto Lb4
            java.lang.Object r9 = r9.get(r1)
            boolean r9 = r9 instanceof com.tencent.mm.plugin.finder.nearby.live.square.nearbylivefriends.NearbyLiveFriendsSquareFragment
            if (r9 != 0) goto Lb4
        L9e:
            androidx.appcompat.app.AppCompatActivity r9 = r0.getActivity()
            kotlin.jvm.internal.o.g(r9, r2)
            d05.v r9 = r3.a(r9)
            d05.c r9 = r9.c(r5)
            pp2.ja r9 = (pp2.ja) r9
            com.tencent.mm.plugin.finder.viewmodel.component.j70 r9 = (com.tencent.mm.plugin.finder.viewmodel.component.j70) r9
            r9.B3()
        Lb4:
            r9 = 0
            r0.D3(r11, r9)
            r0.D3(r12, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vf2.o0.i(int, int, int, int):void");
    }
}

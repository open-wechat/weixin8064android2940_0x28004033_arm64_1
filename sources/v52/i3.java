package v52;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class i3 {

    /* renamed from: a */
    public static final i3 f378507a = new i3();

    public final Map a() {
        oh5.l[] lVarArr = new oh5.l[3];
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        lVarArr[0] = new oh5.l("behaviour_session_id", strYa);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", strC);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        lVarArr[2] = new oh5.l("finder_tab_context_id", strD != null ? strD : "");
        return ph5.c1.j(lVarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00d6 A[EDGE_INSN: B:121:0x00d6->B:109:0x00d6 BREAK  A[LOOP:2: B:81:0x0083->B:124:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[LOOP:2: B:81:0x0083->B:124:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(c75.s0 r13, com.tencent.mm.plugin.finder.model.BaseFinderFeed r14) {
        /*
            r12 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.o.g(r13, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.o.g(r14, r0)
            d05.u r0 = d05.u.f207372a
            java.lang.String r1 = "getContext(...)"
            android.content.Context r13 = r13.f20431e
            kotlin.jvm.internal.o.f(r13, r1)
            d05.v r1 = r0.b(r13)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r2 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r1 = r1.a(r2)
            com.tencent.mm.plugin.finder.viewmodel.component.jz r1 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r1
            wq4.al2 r1 = r1.J3()
            r2 = 5
            int r1 = r1.getInteger(r2)
            boolean r2 = r13 instanceof com.tencent.mm.ui.MMActivity
            r3 = 0
            if (r2 == 0) goto L30
            com.tencent.mm.ui.MMActivity r13 = (com.tencent.mm.ui.MMActivity) r13
            goto L31
        L30:
            r13 = r3
        L31:
            r2 = 0
            if (r13 != 0) goto L35
            return r2
        L35:
            long r13 = r14.getItemId()
            java.lang.Class<pp2.f5> r4 = pp2.f5.class
            d05.v r0 = r0.e(r4)
            java.lang.Class<y42.i0> r4 = y42.i0.class
            androidx.lifecycle.c1 r0 = r0.a(r4)
            y42.i0 r0 = (y42.i0) r0
            androidx.lifecycle.j0 r13 = r0.I3(r13, r1)
            java.lang.Object r13 = r13.getValue()
            java.util.Set r13 = (java.util.Set) r13
            if (r13 == 0) goto Ldd
            java.util.Iterator r13 = r13.iterator()
            r14 = r2
        L58:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto Ldc
            java.lang.Object r0 = r13.next()
            y42.t r0 = (y42.t) r0
            java.util.List r0 = r0.f429708d
            java.util.Iterator r0 = r0.iterator()
        L6a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L58
            java.lang.Object r1 = r0.next()
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r1 = (com.tencent.mm.protocal.protobuf.FinderJumpInfo) r1
            java.util.LinkedList r4 = r1.getStyle()
            java.lang.String r5 = "getStyle(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            java.util.Iterator r4 = r4.iterator()
        L83:
            boolean r5 = r4.hasNext()
            r6 = 1
            if (r5 == 0) goto Ld5
            java.lang.Object r5 = r4.next()
            r7 = r5
            wq4.w26 r7 = (wq4.w26) r7
            r8 = 2
            int r9 = r7.getInteger(r8)
            r10 = 14
            if (r9 == r10) goto Ld1
            int r9 = r7.getInteger(r8)
            r11 = 16
            if (r9 == r11) goto Ld1
            int r7 = r7.getInteger(r8)
            r8 = 24
            if (r7 != r8) goto Lcf
            com.tencent.mm.protocal.protobuf.NativeInfo r7 = r1.getNative_info()
            if (r7 == 0) goto Lb8
            int r7 = r7.getNative_type()
            if (r7 != r10) goto Lb8
            r7 = r6
            goto Lb9
        Lb8:
            r7 = r2
        Lb9:
            if (r7 != 0) goto Ld1
            com.tencent.mm.protocal.protobuf.NativeInfo r7 = r1.getNative_info()
            if (r7 == 0) goto Lcb
            int r7 = r7.getNative_type()
            r8 = 34
            if (r7 != r8) goto Lcb
            r7 = r6
            goto Lcc
        Lcb:
            r7 = r2
        Lcc:
            if (r7 == 0) goto Lcf
            goto Ld1
        Lcf:
            r7 = r2
            goto Ld2
        Ld1:
            r7 = r6
        Ld2:
            if (r7 == 0) goto L83
            goto Ld6
        Ld5:
            r5 = r3
        Ld6:
            wq4.w26 r5 = (wq4.w26) r5
            if (r5 == 0) goto L6a
            r14 = r6
            goto L6a
        Ldc:
            r2 = r14
        Ldd:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: v52.i3.b(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed):boolean");
    }

    public final boolean c(RecyclerView recyclerView) {
        androidx.recyclerview.widget.c2 adapter;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            if (!(layoutManager instanceof LinearLayoutManager)) {
                layoutManager = null;
            }
            if (layoutManager != null && (adapter = recyclerView.getAdapter()) != null) {
                androidx.recyclerview.widget.c2 c2Var = adapter instanceof WxRecyclerAdapter ? adapter : null;
                if (c2Var != null) {
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    int iW = linearLayoutManager.w();
                    int iY = linearLayoutManager.y();
                    List data = ((WxRecyclerAdapter) c2Var).getData();
                    int size = data.size();
                    if (iW <= iY) {
                        while (true) {
                            if (!(iW >= 0 && iW < size) || !(data.get(iW) instanceof sf2.g1)) {
                                if (iW == iY) {
                                    break;
                                }
                                iW++;
                            } else {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}

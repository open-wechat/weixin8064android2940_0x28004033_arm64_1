package cc2;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import x52.nl;

/* loaded from: classes.dex */
public final class m1 extends dc2.c {

    /* renamed from: h */
    public final String f22437h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22437h = k() ? "anchorlive.more.morefunction.mictalking" : "startlive.more.morefunction.mictalking";
    }

    @Override // dc2.e
    public String g() {
        return this.f22437h;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0042  */
    @Override // dc2.c, dc2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean l() {
        /*
            r7 = this;
            cc2.p8 r0 = r7.f209953a
            java.lang.Class<zd2.x0> r1 = zd2.x0.class
            androidx.lifecycle.c1 r2 = r0.c(r1)
            zd2.x0 r2 = (zd2.x0) r2
            boolean r2 = r2.N3()
            r3 = 0
            if (r2 == 0) goto L12
            return r3
        L12:
            androidx.lifecycle.c1 r2 = r0.c(r1)
            zd2.x0 r2 = (zd2.x0) r2
            boolean r2 = r2.R3()
            if (r2 == 0) goto L1f
            return r3
        L1f:
            boolean r2 = r7.k()
            r4 = 1
            if (r2 == 0) goto L44
            md2.k4 r2 = md2.k4.f304092a
            tb2.e r5 = r0.f22517b
            boolean r2 = r2.N1(r5)
            if (r2 != 0) goto L77
            java.lang.Class<zd2.v0> r2 = zd2.v0.class
            androidx.lifecycle.c1 r2 = r0.c(r2)
            zd2.v0 r2 = (zd2.v0) r2
            boolean r2 = r2.f444172k3
            if (r2 == 0) goto L77
            boolean r2 = r7.m()
            if (r2 != 0) goto L77
        L42:
            r2 = r4
            goto L78
        L44:
            md2.k4 r2 = md2.k4.f304092a
            java.lang.Class<zd2.z0> r5 = zd2.z0.class
            androidx.lifecycle.c1 r5 = r0.c(r5)
            zd2.z0 r5 = (zd2.z0) r5
            kotlinx.coroutines.flow.i2 r5 = r5.f444362f
            kotlinx.coroutines.flow.g3 r5 = (kotlinx.coroutines.flow.g3) r5
            java.lang.Object r5 = r5.getValue()
            wq4.hu1 r5 = (wq4.hu1) r5
            boolean r2 = r2.T1(r5)
            if (r2 != 0) goto L77
            cc2.l8 r2 = r0.f22527g
            if (r2 == 0) goto L6b
            b32.s1 r2 = r2.c()
            if (r2 == 0) goto L6b
            long r5 = r2.field_liveSwitchFlag
            goto L6d
        L6b:
            r5 = 0
        L6d:
            int r2 = (int) r5
            r5 = 8192(0x2000, float:1.148E-41)
            boolean r2 = ah0.v.y(r2, r5)
            if (r2 == 0) goto L77
            goto L42
        L77:
            r2 = r3
        L78:
            if (r2 == 0) goto L87
            androidx.lifecycle.c1 r0 = r0.c(r1)
            zd2.x0 r0 = (zd2.x0) r0
            boolean r0 = r0.P3()
            if (r0 != 0) goto L87
            r3 = r4
        L87:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.m1.l():boolean");
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        View view = bottomSheet.f125216f;
        boolean zE4 = ((zd2.v0) this.f209953a.c(zd2.v0.class)).E4();
        boolean z16 = !zE4 && ah0.v.y(((zd2.v0) p8Var.c(zd2.v0.class)).f444195p, 16384);
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "isSecondDevice:" + m(), null);
        View viewFindViewById = view.findViewById(R.id.hxc);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorMicIntercomOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AnchorMicIntercomOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = (TextView) view.findViewById(R.id.cuo);
        if (textView != null) {
            nl nlVar = nl.f420402a;
            textView.setText(p8Var.f22521d.getString(R.string.dxu, String.valueOf(((Number) ((o32.g) ((oh5.n) nl.G0).getValue()).p()).intValue())));
        }
        LoadingSwitchBtn loadingSwitchBtnG = p8Var.g(view, R.id.ntk, z16);
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            loadingSwitchBtnG.setDelayLoading(null);
            loadingSwitchBtnG.g(x0VarH, new g1(zE4, p8Var), new l1(this, view, loadingSwitchBtnG, zE4, p8Var, null));
        }
        String string = ((TextView) view.findViewById(R.id.oo3)).getText().toString();
        View viewFindViewById2 = view.findViewById(R.id.hxc);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        s(string, viewFindViewById2, loadingSwitchBtnG);
    }

    @Override // dc2.c
    public Integer r() {
        return Integer.valueOf(R.id.jj6);
    }
}

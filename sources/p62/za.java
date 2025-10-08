package p62;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.rv1;
import wq4.ym2;

/* loaded from: classes3.dex */
public final class za implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ym2 f325269d;

    /* renamed from: e */
    public final /* synthetic */ gb f325270e;

    /* renamed from: f */
    public final /* synthetic */ rv1 f325271f;

    public za(ym2 ym2Var, gb gbVar, rv1 rv1Var) {
        this.f325269d = ym2Var;
        this.f325270e = gbVar;
        this.f325271f = rv1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorNoticeQRCodeUIC$refreshCouponGetBtn$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ym2 ym2Var = this.f325269d;
        String string2 = ym2Var.getString(1);
        gb gbVar = this.f325270e;
        String str = "";
        if (string2 != null) {
            String str2 = gbVar.L;
            if (str2 == null) {
                kotlin.jvm.internal.o.o(gl.d4.COL_USERNAME);
                throw null;
            }
            rv1 rv1Var = this.f325271f;
            String string3 = rv1Var.getString(4);
            String str3 = string3 == null ? "" : string3;
            ya yaVar = new ya(string2, ym2Var, rv1Var, gbVar);
            bv4.m mVarC = bv4.n0.c(s00.x0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            String strE = np2.c.e(gbVar.getContext());
            LinkedList linkedList = new LinkedList();
            linkedList.add(string2);
            s00.x0.oh((s00.x0) mVarC, 0L, 0L, str2, strE, null, linkedList, str3, gbVar.getActivity(), false, yaVar, 256, null);
        }
        md2.f fVar = md2.f.f304023a;
        String string4 = ym2Var.getString(1);
        if (string4 == null) {
            string4 = "";
        }
        rv1 rv1Var2 = gbVar.I;
        if (rv1Var2 != null && (string = rv1Var2.getString(4)) != null) {
            str = string;
        }
        fVar.b(string4, str, 3);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorNoticeQRCodeUIC$refreshCouponGetBtn$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

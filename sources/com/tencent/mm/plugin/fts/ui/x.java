package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.OpenIMSearchFriendtLogStruct;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ok5;

/* loaded from: classes9.dex */
public class x implements au0.e {

    /* renamed from: d */
    public final /* synthetic */ FTSAddWw f129997d;

    public x(FTSAddWw fTSAddWw) {
        this.f129997d = fTSAddWw;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        au0.g gVar = (au0.g) obj;
        if (gVar.f9196a == au0.f.f9194e) {
            int i16 = FTSAddWw.P;
            FTSAddWw fTSAddWw = this.f129997d;
            fTSAddWw.getClass();
            x3.h(new z(fTSAddWw));
            int i17 = gVar.f9198c;
            int i18 = gVar.f9197b;
            if (i18 == 0 && i17 == 0) {
                fTSAddWw.f129569J = ((ox0.e0) ((o60.v) gVar.f9200e)).f322862g;
                fTSAddWw.K = 1;
                OpenIMSearchFriendtLogStruct openIMSearchFriendtLogStruct = new OpenIMSearchFriendtLogStruct();
                openIMSearchFriendtLogStruct.p(fTSAddWw.G);
                openIMSearchFriendtLogStruct.f56873e = 0L;
                openIMSearchFriendtLogStruct.f56874f = 1L;
                openIMSearchFriendtLogStruct.k();
            } else {
                if (i17 == -24) {
                    tl.a aVarB = tl.a.b(gVar.f9199d);
                    if (aVarB != null) {
                        fTSAddWw.A.setText(aVarB.f365352b);
                    } else {
                        fTSAddWw.A.setText(R.string.h9y);
                    }
                } else if (i17 == -4 && i18 != 4) {
                    fTSAddWw.A.setText(fTSAddWw.getString(R.string.icn));
                } else {
                    fTSAddWw.A.setText(R.string.h9y);
                }
                fTSAddWw.K = -1;
                OpenIMSearchFriendtLogStruct openIMSearchFriendtLogStruct2 = new OpenIMSearchFriendtLogStruct();
                openIMSearchFriendtLogStruct2.p(fTSAddWw.G);
                openIMSearchFriendtLogStruct2.f56873e = 0L;
                openIMSearchFriendtLogStruct2.f56874f = 2L;
                openIMSearchFriendtLogStruct2.k();
            }
            if (fTSAddWw.K == 0) {
                return;
            }
            x3.h(new z(fTSAddWw));
            int i19 = fTSAddWw.K;
            if (i19 > 0) {
                fTSAddWw.D = true;
                fTSAddWw.X6();
                return;
            }
            if (i19 <= 0) {
                fTSAddWw.f129591e.setVisibility(8);
                View view = fTSAddWw.f129572r;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = fTSAddWw.f129573s;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view3 = fTSAddWw.f129574t;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = fTSAddWw.f129575u;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view5 = fTSAddWw.f129576v;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setNoContactLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                fTSAddWw.F.setVisibility(8);
                return;
            }
            ok5 ok5Var = fTSAddWw.f129569J;
            String str = ok5Var.f406625d;
            String str2 = ok5Var.f406626e;
            fTSAddWw.f129591e.setVisibility(8);
            View view6 = fTSAddWw.f129572r;
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchOpenIMContactItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchOpenIMContactItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view7 = fTSAddWw.f129573s;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchOpenIMContactItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchOpenIMContactItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            fTSAddWw.f129577w.setOnClickListener(new w(fTSAddWw));
            fTSAddWw.f129579y.setText(str2);
            fTSAddWw.f129580z.setText("");
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(fTSAddWw.f129578x, str);
            View view8 = fTSAddWw.f129574t;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchOpenIMContactItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchOpenIMContactItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view9 = fTSAddWw.f129575u;
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchOpenIMContactItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchOpenIMContactItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view10 = fTSAddWw.f129576v;
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(8);
            Collections.reverse(arrayList10);
            ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchOpenIMContactItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/plugin/fts/ui/FTSAddWw", "setHasContactLayout", "(Lcom/tencent/mm/protocal/protobuf/SearchOpenIMContactItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            fTSAddWw.F.setVisibility(8);
        }
    }
}

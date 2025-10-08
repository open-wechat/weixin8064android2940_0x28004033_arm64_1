package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptMakeupSubDetailsView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptMakeupView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class v9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ fa f113407d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(fa faVar) {
        super(1);
        this.f113407d = faVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        vi0.w0 makeupInfo = (vi0.w0) obj;
        kotlin.jvm.internal.o.g(makeupInfo, "makeupInfo");
        fa faVar = this.f113407d;
        FinderLiveCameraOptMakeupView finderLiveCameraOptMakeupView = faVar.f111788d;
        if (finderLiveCameraOptMakeupView != null) {
            finderLiveCameraOptMakeupView.setVisibility(8);
        }
        FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView = faVar.f111791g;
        if (finderLiveCameraOptMakeupSubDetailsView != null) {
            ArrayList arrayList = new ArrayList();
            List<vi0.x0> list = makeupInfo.f382110j;
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            for (vi0.x0 x0Var : list) {
                arrayList2.add(new com.tencent.mm.plugin.finder.live.view.c5(x0Var.f382117f, x0Var.f382113b, x0Var.f382119h));
            }
            arrayList.addAll(arrayList2);
            finderLiveCameraOptMakeupSubDetailsView.setSubMakeupItems(arrayList);
        }
        if (finderLiveCameraOptMakeupSubDetailsView != null) {
            finderLiveCameraOptMakeupSubDetailsView.setVisibility(0);
        }
        return oh5.f0.f319900a;
    }
}

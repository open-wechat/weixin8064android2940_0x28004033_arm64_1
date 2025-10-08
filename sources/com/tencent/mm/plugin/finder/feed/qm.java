package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class qm extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rm f102993d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm(rm rmVar) {
        super(1);
        this.f102993d = rmVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        rm rmVar = this.f102993d;
        boolean z16 = rmVar.f103191e.getSize() == 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiRelateUIContract", "[fetchEndCallback], " + z16, null);
        j1 j1Var = rmVar.f103192f;
        an anVar = j1Var instanceof an ? (an) j1Var : null;
        if (anVar != null && !z16 && !anVar.A) {
            anVar.A = true;
            FrameLayout frameLayout = (FrameLayout) anVar.g(R.id.g7l);
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            anVar.f100419x = (TextView) anVar.g(R.id.ooz);
            anVar.f100420y = (TextView) anVar.g(R.id.f43620op0);
            TextView textView = anVar.f100419x;
            if (textView != null) {
                textView.setOnClickListener(new vm(anVar));
            }
            TextView textView2 = anVar.f100420y;
            if (textView2 != null) {
                textView2.setOnClickListener(new wm(anVar));
            }
        }
        if (z16) {
            j1 j1Var2 = rmVar.f103192f;
            an anVar2 = j1Var2 instanceof an ? (an) j1Var2 : null;
            if (anVar2 != null) {
                anVar2.Q();
            }
        } else {
            j1 j1Var3 = rmVar.f103192f;
            View viewP = j1Var3 != null ? j1Var3.p() : null;
            if (viewP != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                View view = viewP;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderPoiRelateUIContract$PoiRelatePresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewP.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/FinderPoiRelateUIContract$PoiRelatePresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}

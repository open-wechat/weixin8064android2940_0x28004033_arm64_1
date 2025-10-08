package fk2;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class n2 extends h42.n {

    /* renamed from: r, reason: collision with root package name */
    public final String f230495r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f230496s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f230497t;

    public n2(h42.c cVar) {
        super(cVar);
        this.f230495r = "Finder.FinderProfileAllFlowEventSubscriber";
        new Rect();
        this.f230496s = ((Number) a20.f118939a.L().p()).intValue() == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00da  */
    @Override // h42.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public h42.a c(androidx.recyclerview.widget.RecyclerView r13, int r14) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.n2.c(androidx.recyclerview.widget.RecyclerView, int):h42.a");
    }

    @Override // h42.n
    public void e() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f230495r, "onInvisible visible=" + this.f230497t, null);
        if (this.f230497t) {
            super.e();
        }
        this.f230497t = false;
    }

    @Override // h42.n
    public void f() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f230495r, "onVisible visible=" + this.f230497t, null);
        if (!this.f230497t) {
            super.f();
        }
        this.f230497t = true;
    }

    public h42.a h(int i16) {
        return new h42.x(i16);
    }

    public final List i(int i16, int i17, RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        LinkedList linkedList = new LinkedList();
        if (i16 < 0 || i17 < 0 || i16 > i17) {
            return ph5.n0.T0(linkedList);
        }
        androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
        if (adapter instanceof WxRecyclerAdapter) {
            WxRecyclerAdapter wxRecyclerAdapter = (WxRecyclerAdapter) adapter;
            List data = wxRecyclerAdapter.getData();
            if (i16 <= i17) {
                int i18 = 0;
                while (true) {
                    int iX = i16 - wxRecyclerAdapter.X();
                    if (iX >= 0 && iX < data.size()) {
                        c75.c cVar = (c75.c) data.get(iX);
                        if (cVar.getItemId() != 0 && (cVar instanceof BaseFinderFeed)) {
                            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) cVar;
                            if (baseFinderFeed.getFeedObject().getProfileTabScene() == 3 || baseFinderFeed.getFeedObject().getProfileTabScene() == 12 || baseFinderFeed.getFeedObject().getProfileTabScene() == 5) {
                                h42.q qVar = new h42.q((sf2.j5) cVar, i18, null, 4, null);
                                c75.v0 v0Var = (c75.v0) wxRecyclerAdapter.f200368y.get(cVar.getItemId());
                                if (v0Var != null) {
                                    qVar.f258960c = v0Var;
                                }
                                linkedList.add(qVar);
                                i18++;
                            }
                        }
                    }
                    if (i16 == i17) {
                        break;
                    }
                    i16++;
                }
            }
        }
        return ph5.n0.T0(linkedList);
    }
}

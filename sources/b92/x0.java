package b92;

import com.tencent.mm.plugin.finder.live.ktv.view.render.KtvRenderLayoutView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f13386d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f13387e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y82.c f13388f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(c1 c1Var, List list, int i16, y82.c cVar) {
        super(0);
        this.f13386d = c1Var;
        this.f13387e = list;
        this.f13388f = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        c1 c1Var = this.f13386d;
        String str = c1Var.f13233e;
        StringBuilder sb6 = new StringBuilder("on bind with grove ");
        List list = this.f13387e;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((y82.b) it.next()).toString());
        }
        sb6.append(arrayList);
        m2.j(str, sb6.toString(), null);
        KtvRenderLayoutView ktvRenderLayoutView = (KtvRenderLayoutView) c1Var.f13234f;
        ktvRenderLayoutView.getClass();
        d92.j jVar = ktvRenderLayoutView.f105795h;
        jVar.getClass();
        list.size();
        jVar.f209234l = 0;
        jVar.f209224b.clear();
        ArrayList arrayList2 = (ArrayList) jVar.f209229g;
        arrayList2.clear();
        arrayList2.addAll(list);
        c1Var.f13245q = true;
        this.f13388f.V0();
        return oh5.f0.f319900a;
    }
}

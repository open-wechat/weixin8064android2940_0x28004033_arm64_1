package ei4;

import android.view.View;
import ci4.p;
import java.util.ArrayList;
import ji4.o0;
import ki4.y;

/* loaded from: classes9.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f221713d;

    public k(l lVar) {
        this.f221713d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem$bindData$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = this.f221713d;
        ((ki4.h) lVar.f221715b).h(!r1.f290393j);
        ki4.h hVar = (ki4.h) lVar.f221715b;
        y yVar = hVar.f290384a;
        String str2 = yVar.f229609a;
        String str3 = hVar.f290394k;
        hi4.f fVar = hi4.f.f262025f;
        if (hVar.f290393j) {
            hi4.g[] gVarArr = hi4.g.f262029d;
            str = "8";
        } else {
            hi4.g[] gVarArr2 = hi4.g.f262029d;
            str = "7";
        }
        yVar.f229610b.c(new hi4.e(str2, null, str3, 0, 101, fVar, 0L, str, hVar.f().a(), "", 0, null, 0, 7242, null));
        di4.j jVar = lVar.f221714a;
        ((o0) jVar).g();
        ci4.i iVar = ((o0) jVar).f280298c;
        if (iVar != null) {
            ((ci4.e) ((p) iVar).f23941e).f23915a.h();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem$bindData$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

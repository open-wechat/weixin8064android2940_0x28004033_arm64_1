package qe2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f336071d;

    public a(d dVar) {
        this.f336071d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, NumberFormatException {
        ul2.t tVar;
        ul2.u uVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/FinderLiveAnchorLotteryEntranceWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d dVar = this.f336071d;
        dVar.k();
        com.tencent.mm.plugin.finder.live.plugin.i iVar = dVar.f336109f;
        if (((zd2.v0) iVar.P0(zd2.v0.class)).C4() && (tVar = (ul2.t) iVar.W0(ul2.t.class)) != null && (uVar = tVar.f374017r) != null) {
            uVar.a();
            uVar.c(2019);
        }
        xc2.e eVar = xc2.e.f422337a;
        xc2.e.b(eVar, dVar.f336113m, false, false, 6, null);
        xc2.e.b(eVar, dVar.f336114n, false, false, 6, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/FinderLiveAnchorLotteryEntranceWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

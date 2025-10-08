package od2;

import android.view.View;
import java.util.ArrayList;
import qb2.be;

/* loaded from: classes3.dex */
public final class k implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f318307d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f318308e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ be f318309f;

    public k(l lVar, int i16, be beVar) {
        this.f318307d = lVar;
        this.f318308e = i16;
        this.f318309f = beVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicAdapter$onBindMusicHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        l lVar = this.f318307d;
        String str = lVar.f318343e;
        StringBuilder sb6 = new StringBuilder("onLongClickListener position:");
        int i16 = this.f318308e;
        sb6.append(i16);
        sb6.append(",descDataList.size:");
        sb6.append(lVar.f318346h.size());
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        di5.q qVar = lVar.f318350o;
        if (qVar != null) {
            kotlin.jvm.internal.o.d(view);
            qVar.invoke(view, Integer.valueOf(i16 - lVar.f318346h.size()), this.f318309f);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicAdapter$onBindMusicHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}

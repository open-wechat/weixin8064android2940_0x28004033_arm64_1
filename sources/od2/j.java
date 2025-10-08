package od2;

import android.view.View;
import java.util.ArrayList;
import qb2.be;

/* loaded from: classes3.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f318276d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f318277e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ be f318278f;

    public j(l lVar, int i16, be beVar) {
        this.f318276d = lVar;
        this.f318277e = i16;
        this.f318278f = beVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicAdapter$onBindMusicHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = this.f318276d;
        String str = lVar.f318343e;
        StringBuilder sb6 = new StringBuilder("itemClickListener position:");
        int i16 = this.f318277e;
        sb6.append(i16);
        sb6.append(",descDataList.size:");
        sb6.append(lVar.f318346h.size());
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        di5.q qVar = lVar.f318349n;
        if (qVar != null) {
            kotlin.jvm.internal.o.d(view);
            qVar.invoke(view, Integer.valueOf(i16 - lVar.f318346h.size()), this.f318278f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicAdapter$onBindMusicHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

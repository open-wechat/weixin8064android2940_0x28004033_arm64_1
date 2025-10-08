package od2;

import android.view.View;
import java.util.ArrayList;
import qb2.be;

/* loaded from: classes3.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f318469d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f318470e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f318471f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ be f318472g;

    public q(r rVar, o oVar, int i16, be beVar) {
        this.f318469d = rVar;
        this.f318470e = oVar;
        this.f318471f = i16;
        this.f318472g = beVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicEditAdapter$onBindEditMusicHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r rVar = this.f318469d;
        rVar.getClass();
        be beVar = this.f318472g;
        boolean z16 = !beVar.f334210e;
        beVar.f334210e = z16;
        o oVar = this.f318470e;
        oVar.f318411d.setChecked(z16);
        di5.q qVar = rVar.f318510o;
        if (qVar != null) {
            View itemView = oVar.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            qVar.invoke(itemView, Integer.valueOf(this.f318471f), beVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicEditAdapter$onBindEditMusicHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

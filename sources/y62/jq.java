package y62;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class jq implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f431030d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f431031e;

    public jq(er erVar, ViewGroup viewGroup) {
        this.f431030d = erVar;
        this.f431031e = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$initView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        er erVar = this.f431030d;
        c75.c cVar = erVar.A;
        qb2.h hVar = cVar instanceof qb2.h ? (qb2.h) cVar : null;
        if (hVar != null) {
            Context context = this.f431031e.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            er.N3(erVar, context, hVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$initView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package k82;

import android.view.View;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class g0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f287159d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f287160e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xd2.p f287161f;

    public g0(i0 i0Var, List list, xd2.p pVar) {
        this.f287159d = i0Var;
        this.f287160e = list;
        this.f287161f = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/gift/widget/GiftPkSelectPanelWidget$showWidget$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i0 i0Var = this.f287159d;
        w wVar = new w(i0Var.f287170a);
        wVar.f287247h = e0.f287133d;
        wVar.f287248i = new f0(i0Var);
        List couponInfoList = this.f287160e;
        kotlin.jvm.internal.o.g(couponInfoList, "couponInfoList");
        wVar.f287253q = this.f287161f;
        ArrayList arrayList2 = (ArrayList) wVar.f287252p;
        arrayList2.clear();
        arrayList2.addAll(couponInfoList);
        u uVar = wVar.f287251o;
        if (uVar != null) {
            uVar.notifyDataSetChanged();
        }
        WeImageView weImageView = wVar.f287249m;
        if (weImageView != null) {
            weImageView.setOnClickListener(new v(wVar));
        }
        wVar.u();
        i0Var.b();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/gift/widget/GiftPkSelectPanelWidget$showWidget$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

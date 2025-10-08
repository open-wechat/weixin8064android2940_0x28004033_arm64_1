package op1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f321297d;

    public f(g gVar) {
        this.f321297d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/adapter/itemholder/EditorLocationItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qp1.e eVar = (qp1.e) this.f321297d.f321303e;
        Intent intent = new Intent();
        intent.putExtra("map_view_type", 2);
        intent.putExtra("kwebmap_slat", eVar.f338717t);
        intent.putExtra("kwebmap_lng", eVar.f338718u);
        intent.putExtra("kPoiName", eVar.f338716s);
        intent.putExtra("Kwebmap_locaion", eVar.f338720w);
        double d16 = eVar.f338719v;
        if (d16 >= 0.0d) {
            intent.putExtra("kwebmap_scale", d16);
        }
        intent.putExtra("kisUsername", "");
        intent.putExtra("kwebmap_from_to", true);
        intent.putExtra("KFavLocSigleView", true);
        intent.putExtra("kFavCanDel", false);
        intent.putExtra("kFavCanRemark", false);
        intent.putExtra("kPoiid", eVar.f338721x);
        intent.putExtra("KIsFromPoiList", eVar.f338722y);
        intent.putExtra("KPoiCategoryTips", eVar.f338723z);
        intent.putExtra("kPoiBusinessHour", eVar.A);
        intent.putExtra("KPoiPhone", eVar.B);
        intent.putExtra("KPoiPriceTips", eVar.C);
        intent.putExtra("kBuildingID", eVar.D);
        intent.putExtra("kFloorName", eVar.E);
        oq4.l.j(a3.f181960a, oa.b.LOCATION, ".ui.RedirectUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/adapter/itemholder/EditorLocationItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

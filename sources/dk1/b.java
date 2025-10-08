package dk1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import bv4.n0;
import com.tencent.mm.plugin.brandservice.ui.BrandServiceIndexUI;
import com.tencent.mm.plugin.brandservice.ui.base.BrandServiceSortView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.b9;
import com.tencent.wechat.mm.brand_service.u;
import com.tencent.wechat.mm.brand_service.v;
import com.tencent.wechat.mm.brand_service.w;
import d90.j1;
import java.util.ArrayList;
import mh4.n2;
import sb0.s2;
import tb0.x0;
import vr.v1;

/* loaded from: classes7.dex */
public class b implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BrandServiceSortView f212077d;

    public b(BrandServiceSortView brandServiceSortView) {
        this.f212077d = brandServiceSortView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/base/BrandServiceSortView$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        Object tag = view.getTag();
        if (tag == null || !(tag instanceof j)) {
            m2.s("MicroMsg.BrandServiceSortView", "view tag is null or is not a instance of ResHolder.", null);
            ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/base/BrandServiceSortView$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        j jVar = (j) tag;
        if (x8.K0(jVar.f212084a)) {
            m2.s("MicroMsg.BrandServiceSortView", "username is null or nil.", null);
            ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/base/BrandServiceSortView$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        x0 x0Var = (x0) n0.c(x0.class);
        String str = jVar.f212084a;
        ((s2) x0Var).getClass();
        n2.a(str);
        ((j1) n0.c(j1.class)).getClass();
        BrandServiceSortView brandServiceSortView = this.f212077d;
        b9.a(brandServiceSortView.F, 12, 4, i16 - 1);
        if (brandServiceSortView.f88619z) {
            Intent intent = new Intent();
            intent.putExtra("Select_Contact", jVar.f212084a);
            intent.putExtra("Select_Conv_User", jVar.f212084a);
            if (brandServiceSortView.getContext() instanceof Activity) {
                Activity activity = (Activity) brandServiceSortView.getContext();
                activity.setResult(-1, intent);
                activity.finish();
                ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/base/BrandServiceSortView$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
        }
        String str2 = jVar.f212084a;
        Context context = brandServiceSortView.getContext();
        m2.j("MicroMsg.BrandService.BrandServiceApplication", "startChattingUI", null);
        Intent intentPutExtra = new Intent().putExtra("Chat_User", str2);
        intentPutExtra.putExtra("finish_direct", true);
        intentPutExtra.putExtra("chat_from_scene", 2);
        intentPutExtra.putExtra("specific_chat_from_scene", 4);
        intentPutExtra.putExtra("img_gallery_enter_from_chatting_ui", true);
        ((ur.d) ((v1) n0.c(v1.class))).f375172d.h(intentPutExtra, context);
        h hVar = brandServiceSortView.C;
        if (hVar != null) {
            String str3 = jVar.f212084a;
            if (((BrandServiceIndexUI) hVar).f88561g == 1) {
                com.tencent.wechat.aff.brand_service.a aVar = com.tencent.wechat.aff.brand_service.a.f202667b;
                w wVar = new w();
                v vVar = new v();
                vVar.f204037g = u.Click;
                vVar.f204036f = System.currentTimeMillis();
                vVar.f204034d = aVar.b();
                vVar.f204038h = "7_2";
                vVar.f204039i = "me_bizlist";
                if (str3 == null) {
                    str3 = "";
                }
                vVar.f204040m = str3;
                vVar.f204042o = String.valueOf(i16 + 1);
                wVar.f204076d = vVar;
                aVar.e(wVar);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/base/BrandServiceSortView$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}

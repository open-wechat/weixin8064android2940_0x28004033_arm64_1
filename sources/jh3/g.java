package jh3;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.recharge.ui.form.InstantAutoCompleteTextView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class g implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InstantAutoCompleteTextView f280044d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f280045e;

    public g(j jVar, InstantAutoCompleteTextView instantAutoCompleteTextView) {
        this.f280045e = jVar;
        this.f280044d = instantAutoCompleteTextView;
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
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/form/MallCommonHintViewConfig$MobileConfigure$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        j jVar = this.f280045e;
        jVar.f280050b = jVar.f280052d.getItem(i16);
        if (jVar.f280050b != null) {
            m2.j("MicroMsg.CommonHintViewConfig", "onItemClick record.record " + jVar.f280050b.f270049a + ", record.name " + jVar.f280050b.f270050b, null);
            jVar.f280053e = true;
            jVar.b(jVar.f280050b);
        } else {
            m2.s("MicroMsg.CommonHintViewConfig", "record is null", null);
        }
        this.f280044d.dismissDropDown();
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/form/MallCommonHintViewConfig$MobileConfigure$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}

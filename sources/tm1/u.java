package tm1;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f365840d;

    /* renamed from: e */
    public final /* synthetic */ View f365841e;

    /* renamed from: f */
    public final /* synthetic */ ImageView f365842f;

    /* renamed from: g */
    public final /* synthetic */ Button f365843g;

    /* renamed from: h */
    public final /* synthetic */ ViewGroup f365844h;

    /* renamed from: i */
    public final /* synthetic */ cm1.j f365845i;

    /* renamed from: m */
    public final /* synthetic */ v f365846m;

    public u(v vVar, View view, View view2, ImageView imageView, Button button, ViewGroup viewGroup, cm1.j jVar) {
        this.f365846m = vVar;
        this.f365840d = view;
        this.f365841e = view2;
        this.f365842f = imageView;
        this.f365843g = button;
        this.f365844h = viewGroup;
        this.f365845i = jVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f365840d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f365841e;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f365842f.setVisibility(0);
        this.f365843g.setVisibility(8);
        v vVar = this.f365846m;
        vVar.f365824a.l(um1.e.CARDCODEREFRESHACTION_SNAPSHOT);
        vVar.i(this.f365844h, this.f365845i);
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

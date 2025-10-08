package rf3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f f344931d;

    /* renamed from: e */
    public final /* synthetic */ h f344932e;

    public b(f fVar, h hVar) {
        this.f344931d = fVar;
        this.f344932e = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/half_screen/desc_image/DescImageAddItemConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f344931d.f344938e.invoke(this.f344932e);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/half_screen/desc_image/DescImageAddItemConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package i64;

import android.view.View;
import di5.p;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f267388d;

    /* renamed from: e */
    public final /* synthetic */ e f267389e;

    public d(int i16, e eVar) {
        this.f267388d = i16;
        this.f267389e = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/adapter/TopicSelfStatusAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e eVar = this.f267389e;
        int i16 = this.f267388d;
        if (i16 == 0) {
            p pVar = eVar.f267394h;
            if (pVar != null) {
                pVar.invoke("-1", Integer.valueOf(i16));
            }
        } else {
            p pVar2 = eVar.f267394h;
            if (pVar2 != null) {
                pVar2.invoke(((a) eVar.f267390d.get(i16)).f267381f, Integer.valueOf(i16));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/adapter/TopicSelfStatusAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

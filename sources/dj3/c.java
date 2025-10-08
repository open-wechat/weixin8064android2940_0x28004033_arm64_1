package dj3;

import android.view.View;
import di5.p;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f211938d;

    /* renamed from: e */
    public final /* synthetic */ int f211939e;

    public c(d dVar, int i16) {
        this.f211938d = dVar;
        this.f211939e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/adapter/ImproveRecordMaasFilterAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d dVar = this.f211938d;
        int i16 = dVar.f211941e;
        int i17 = this.f211939e;
        dVar.f211941e = i17;
        dVar.notifyItemChanged(i16);
        dVar.notifyItemChanged(dVar.f211941e);
        p pVar = dVar.f211942f;
        if (pVar != null) {
            Integer numValueOf = Integer.valueOf(i17);
            Object obj = dVar.f211940d.get(i17);
            o.f(obj, "get(...)");
            pVar.invoke(numValueOf, obj);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/adapter/ImproveRecordMaasFilterAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

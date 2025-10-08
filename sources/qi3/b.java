package qi3;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c f337461d;

    /* renamed from: e */
    public final /* synthetic */ int f337462e;

    public b(c cVar, int i16) {
        this.f337461d = cVar;
        this.f337462e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/improve_photo/adapter/ImproveEditPhotoBrushListAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c cVar = this.f337461d;
        int i16 = cVar.f337465f;
        int i17 = this.f337462e;
        if (i16 == i17) {
            ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/adapter/ImproveEditPhotoBrushListAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        m2.j("MicroMsg.ImproveEditPhotoBrushListAdapter", "setOnClickListener >> " + cVar.f337465f + ", " + i17, null);
        View view2 = cVar.f337466g;
        if (view2 != null) {
            cVar.v(view2, 1.0f);
        }
        o.d(view);
        cVar.v(view, 1.4f);
        cVar.f337466g = view;
        cVar.f337465f = i17;
        p pVar = cVar.f337468i;
        if (pVar != null) {
            Integer numValueOf = Integer.valueOf(i17);
            Object obj = cVar.f337464e.get(i17);
            o.f(obj, "get(...)");
            pVar.invoke(numValueOf, obj);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/adapter/ImproveEditPhotoBrushListAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

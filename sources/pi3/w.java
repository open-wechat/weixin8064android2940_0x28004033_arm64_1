package pi3;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class w implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ y f327698d;

    public w(y yVar) {
        this.f327698d = yVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        qe0.g gVar = (qe0.g) obj;
        StringBuilder sb6 = new StringBuilder("observeDoodleState >> ");
        sb6.append(gVar.f335873a.f335863a);
        sb6.append(", ");
        qe0.e eVar = gVar.f335874b;
        sb6.append(eVar.f335863a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoBrushPlugin", sb6.toString(), null);
        qe0.e eVar2 = gVar.f335873a;
        qe0.h hVar = eVar2.f335863a;
        qe0.h hVar2 = eVar.f335863a;
        if (hVar2 == hVar) {
            return;
        }
        qe0.h hVar3 = qe0.h.f335880f;
        y yVar = this.f327698d;
        if (hVar2 == hVar3) {
            yVar.z().setBackground(null);
        } else if (hVar2 == qe0.h.f335879e && hVar == hVar3) {
            qi3.c cVar = yVar.f327709m;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoBrushListAdapter", "cancelSelectBrush " + cVar.f337465f, null);
            cVar.f337465f = -1;
            View view = cVar.f337466g;
            if (view != null) {
                cVar.v(view, 1.0f);
            }
        }
        if (hVar == hVar3) {
            yVar.z().setBackground(is4.a.i(yVar.f327705f.getContext(), R.drawable.cjs));
            return;
        }
        if (hVar == qe0.h.f335879e) {
            if (hVar2 == qe0.h.f335878d || hVar2 == hVar3) {
                int i16 = yVar.f327709m.f337465f;
                int i17 = eVar2.f335865c;
                if (i16 == -1 && i17 != 2) {
                    RecyclerView recyclerViewA = yVar.A();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i17));
                    Collections.reverse(arrayList);
                    ie0.a.d(recyclerViewA, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoBrushPlugin$onAttach$3", "onChanged", "(Lcom/tencent/mm/improve_edit/DoodleState;)V", "Undefined", "scrollToPosition", "(I)V");
                    recyclerViewA.Z0(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(recyclerViewA, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoBrushPlugin$onAttach$3", "onChanged", "(Lcom/tencent/mm/improve_edit/DoodleState;)V", "Undefined", "scrollToPosition", "(I)V");
                }
                qi3.c cVar2 = yVar.f327709m;
                if (cVar2.f337465f != i17) {
                    cVar2.f337465f = i17;
                    if (i17 == 2) {
                        cVar2.f337466g = cVar2.f337469m;
                    }
                    View view2 = cVar2.f337466g;
                    if (view2 != null) {
                        view2.setScaleX(1.4f);
                    }
                    View view3 = cVar2.f337466g;
                    if (view3 == null) {
                        return;
                    }
                    view3.setScaleY(1.4f);
                }
            }
        }
    }
}

package n43;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final d f308666a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f308667b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f308668c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f308669d;

    public b(d opLayer) {
        o.g(opLayer, "opLayer");
        this.f308666a = opLayer;
        this.f308667b = new LinkedHashSet();
        this.f308668c = new LinkedHashSet();
        this.f308669d = new LinkedHashSet();
    }

    public final void a(d layer) {
        d dVar;
        Map map;
        Iterator it;
        o.g(layer, "layer");
        Map map2 = layer.f308675p;
        Iterator it5 = ((LinkedHashMap) map2).entrySet().iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            dVar = this.f308666a;
            map = layer.f308676q;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it5.next();
            String str = (String) entry.getKey();
            View view = (View) entry.getValue();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            Iterator it6 = it5;
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/media/common/BaseOperationLayer$VisibilityRefreshTask", "execute", "(Lcom/tencent/mm/plugin/media/common/BaseOperationLayer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/media/common/BaseOperationLayer$VisibilityRefreshTask", "execute", "(Lcom/tencent/mm/plugin/media/common/BaseOperationLayer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setEnabled(true);
            di5.l lVar = (di5.l) ((LinkedHashMap) map).get(str);
            if (lVar != null) {
                lVar.invoke(8);
            }
            dVar.I("GONE " + str, new Object[0]);
            it5 = it6;
        }
        Iterator it7 = this.f308667b.iterator();
        while (it7.hasNext()) {
            View view2 = (View) it7.next();
            String strP = layer.P(view2);
            if (map2.containsKey(strP)) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                it = it7;
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/media/common/BaseOperationLayer$VisibilityRefreshTask", "execute", "(Lcom/tencent/mm/plugin/media/common/BaseOperationLayer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/media/common/BaseOperationLayer$VisibilityRefreshTask", "execute", "(Lcom/tencent/mm/plugin/media/common/BaseOperationLayer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                di5.l lVar2 = (di5.l) ((LinkedHashMap) map).get(strP);
                if (lVar2 != null) {
                    lVar2.invoke(0);
                }
                dVar.I("VISIBLE " + strP, new Object[0]);
            } else {
                it = it7;
            }
            it7 = it;
        }
        for (View view3 : this.f308669d) {
            String strP2 = layer.P(view3);
            if (map2.containsKey(strP2)) {
                view3.setEnabled(false);
                dVar.I("DISABLED " + strP2, new Object[0]);
            }
        }
        for (View view4 : this.f308668c) {
            String strP3 = layer.P(view4);
            if (map2.containsKey(strP3)) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(4);
                Collections.reverse(arrayList3);
                ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/media/common/BaseOperationLayer$VisibilityRefreshTask", "execute", "(Lcom/tencent/mm/plugin/media/common/BaseOperationLayer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/media/common/BaseOperationLayer$VisibilityRefreshTask", "execute", "(Lcom/tencent/mm/plugin/media/common/BaseOperationLayer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                di5.l lVar3 = (di5.l) ((LinkedHashMap) map).get(strP3);
                if (lVar3 != null) {
                    lVar3.invoke(4);
                }
                dVar.I("INVISIBLE " + strP3, new Object[0]);
            }
        }
    }

    public final void b(View view) {
        o.g(view, "view");
        this.f308667b.add(view);
    }
}

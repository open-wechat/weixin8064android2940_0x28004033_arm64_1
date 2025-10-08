package nx4;

import android.app.SharedElementCallback;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class b extends mw4.a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f315252b;

    public b(c cVar) {
        this.f315252b = cVar;
    }

    @Override // mw4.a
    public void a(List list, Map map) {
        List<Pair> listA;
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashMap map2 = new HashMap();
        c cVar = this.f315252b;
        int lastVisiblePosition = cVar.o().getLastVisiblePosition();
        for (int firstVisiblePosition = cVar.o().getFirstVisiblePosition(); firstVisiblePosition <= lastVisiblePosition; firstVisiblePosition++) {
            View viewD = cVar.o().D(firstVisiblePosition, 0);
            if (viewD != null && (listA = mw4.e.a(viewD)) != null) {
                for (Pair pair : listA) {
                    if (list.contains(pair.second)) {
                        arrayList.add((String) pair.second);
                        if (map != null) {
                            map.containsKey(pair.second);
                            Object obj = pair.second;
                            map2.put((String) obj, (View) map.get(obj));
                        }
                    }
                }
            }
        }
        list.clear();
        list.addAll(arrayList);
        map.clear();
        map.putAll(map2);
    }

    @Override // mw4.a, android.app.SharedElementCallback
    public void onMapSharedElements(List list, Map map) {
        List<Pair> listA;
        if (list != null && list.size() > 0 && map != null) {
            map.clear();
            c cVar = this.f315252b;
            int lastVisiblePosition = cVar.o().getLastVisiblePosition();
            for (int firstVisiblePosition = cVar.o().getFirstVisiblePosition(); firstVisiblePosition <= lastVisiblePosition; firstVisiblePosition++) {
                View viewD = cVar.o().D(firstVisiblePosition, 0);
                if (viewD != null && (listA = mw4.e.a(viewD)) != null) {
                    for (Pair pair : listA) {
                        if (list.contains(pair.second)) {
                            map.put((String) pair.second, (View) pair.first);
                        }
                    }
                }
            }
        }
        super.onMapSharedElements(list, map);
    }

    @Override // mw4.a, android.app.SharedElementCallback
    public void onSharedElementsArrived(List list, List list2, SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
        super.onSharedElementsArrived(list, list2, onSharedElementsReadyListener);
    }
}

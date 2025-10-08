package xc;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.text.TextUtils;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import l21.d;

/* loaded from: classes8.dex */
public class b implements d {

    /* renamed from: d, reason: collision with root package name */
    public final List f422321d = new LinkedList();

    public b() {
        a(new c());
    }

    public final void a(l21.a aVar) {
        if (aVar == null) {
            return;
        }
        List list = this.f422321d;
        list.remove(aVar);
        list.add(aVar);
    }

    public Bitmap b(String str, Rect rect, l21.b bVar) {
        if (str != null && str.length() != 0) {
            for (l21.a aVar : this.f422321d) {
                if (aVar.a(str)) {
                    return aVar.b(str, rect, bVar);
                }
            }
        }
        return null;
    }

    public void c(String str, Map map, l21.c cVar) {
        if (TextUtils.isEmpty(str)) {
            if (cVar != null) {
                cVar.a(null);
            }
        } else {
            for (l21.a aVar : this.f422321d) {
                if (aVar.a(str)) {
                    aVar.c(str, map, cVar);
                    return;
                }
            }
        }
    }
}

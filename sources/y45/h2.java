package y45;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class h2 {

    /* renamed from: a, reason: collision with root package name */
    public final View f429844a;

    /* renamed from: b, reason: collision with root package name */
    public final List f429845b;

    public h2(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f429844a = view;
        this.f429845b = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList = (ArrayList) this.f429845b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f429844a.post((Runnable) it.next());
        }
        arrayList.clear();
    }
}

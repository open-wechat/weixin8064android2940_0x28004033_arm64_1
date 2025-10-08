package rg;

import android.app.Activity;
import android.content.Context;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class e4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f345270d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver f345271e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f345272f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(Context context, ViewTreeObserver viewTreeObserver, String str) {
        super(1);
        this.f345270d = context;
        this.f345271e = viewTreeObserver;
        this.f345272f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List list = (List) obj;
        kotlin.jvm.internal.o.g(list, "list");
        StringBuilder sb6 = new StringBuilder("dumpObservers: context=");
        Context context = this.f345270d;
        sb6.append(context);
        sb6.append("(isFinishing=");
        sb6.append(((Activity) context).isFinishing());
        sb6.append("), observer=");
        sb6.append(this.f345271e);
        sb6.append(", ");
        String str = this.f345272f;
        sb6.append(str);
        sb6.append(" size=");
        sb6.append(list.size());
        com.tencent.mm.sdk.platformtools.m2.j("Matrix.battery.TraversalTracker", sb6.toString(), null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.tencent.mm.sdk.platformtools.m2.j("Matrix.battery.TraversalTracker", " - " + y3.f345435d.a(it.next()), null);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listT = ph5.n0.T(list);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it5 = ((ArrayList) listT).iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            String name = next.getClass().getName();
            Object arrayList = linkedHashMap2.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap2.put(name, arrayList);
            }
            ((List) arrayList).add(next);
        }
        for (Map.Entry entry : ph5.c1.o(ph5.n0.D0(ph5.e1.t(linkedHashMap2), new d4())).entrySet()) {
            String str2 = (String) entry.getKey();
            List list2 = (List) entry.getValue();
            kotlin.jvm.internal.o.d(str2);
            linkedHashMap.put(str2, list2);
        }
        zn.a.a(1, "errTrackTraversal", null, linkedHashMap, "leaking", context.getClass().getName(), str);
        return oh5.f0.f319900a;
    }
}

package dg5;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public long f211222a;

    /* renamed from: b, reason: collision with root package name */
    public long f211223b;

    /* renamed from: c, reason: collision with root package name */
    public long f211224c;

    /* renamed from: d, reason: collision with root package name */
    public final List f211225d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final List f211226e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final List f211227f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final List f211228g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final List f211229h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final List f211230i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final List f211231j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public final List f211232k = new ArrayList();

    public String a(List list) {
        if (list == null || list.isEmpty()) {
            return "{}";
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((c) it.next()).toString());
        }
        return "{" + TextUtils.join(";", arrayList) + "}";
    }
}

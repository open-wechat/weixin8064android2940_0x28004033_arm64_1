package mr4;

import bv4.n0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import lq1.v;

/* loaded from: classes9.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f306439a;

    /* renamed from: b, reason: collision with root package name */
    public final String f306440b;

    /* renamed from: c, reason: collision with root package name */
    public final int f306441c;

    /* renamed from: d, reason: collision with root package name */
    public final String f306442d;

    /* renamed from: e, reason: collision with root package name */
    public final List f306443e;

    public l(int i16, String pageName, int i17, String entryKey, List list) {
        kotlin.jvm.internal.o.g(pageName, "pageName");
        kotlin.jvm.internal.o.g(entryKey, "entryKey");
        this.f306439a = i16;
        this.f306440b = pageName;
        this.f306441c = i17;
        this.f306442d = entryKey;
        ArrayList arrayList = new ArrayList();
        this.f306443e = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    public final void a(boolean z16) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(ir4.e.f272221a.j());
        linkedHashMap.put("consume_red_dot", Integer.valueOf(z16 ? 1 : 0));
        linkedHashMap.put("page_id", Integer.valueOf(this.f306439a));
        linkedHashMap.put("page_name", this.f306440b);
        linkedHashMap.put("click_entry_key", this.f306442d);
        linkedHashMap.put("cur_page_red_dot_list", this.f306443e);
        ((kq1.a) ((v) n0.c(v.class))).lc("red_dot_page_consume_check", linkedHashMap, 32024);
    }
}

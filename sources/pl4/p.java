package pl4;

import java.util.Arrays;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public final class p extends o {

    /* renamed from: s, reason: collision with root package name */
    public final LinkedList f328387s = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public zl4.t f328388t;

    @Override // pl4.c
    public int c() {
        return 7;
    }

    @Override // pl4.c
    public void d() {
        super.d();
        this.f328388t = null;
    }

    @Override // pl4.o
    public String e() {
        LinkedList linkedList = this.f328387s;
        if (linkedList.size() <= 0) {
            String str = this.f328383o;
            kotlin.jvm.internal.o.f(str, "getMaxLocalEditorId(...)");
            return str;
        }
        Object last = linkedList.getLast();
        o oVar = last instanceof o ? (o) last : null;
        String str2 = oVar != null ? oVar.f328383o : null;
        if (str2 != null) {
            return str2;
        }
        String str3 = this.f328383o;
        kotlin.jvm.internal.o.f(str3, "getMaxLocalEditorId(...)");
        return str3;
    }

    public final void f(c item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f328387s.add(item);
    }

    public final String g() {
        StringBuilder sb6 = new StringBuilder("<div>");
        for (c cVar : this.f328387s) {
            if (cVar instanceof o) {
                o item = (o) cVar;
                kotlin.jvm.internal.o.g(item, "item");
                String str = item.f328383o;
                String str2 = String.format("<object data-type=\"%d\" id=\"%s\" name=\"%s\" class=\"item item-\"></object>", Arrays.copyOf(new Object[]{Integer.valueOf(item.f328384p), str, str}, 3));
                kotlin.jvm.internal.o.f(str2, "format(...)");
                sb6.append(str2);
            }
        }
        sb6.append("</div>");
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final int h() {
        return this.f328387s.size();
    }
}

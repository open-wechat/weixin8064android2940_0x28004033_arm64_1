package com.tencent.mm.plugin.fts.logic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class a0 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public int f129247n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f129248o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ v0 f129249p;

    public a0(v0 v0Var, int[] iArr) {
        this.f129249p = v0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "MarkAllContactDirtyTask";
    }

    @Override // fs2.c
    public boolean i() {
        v0 v0Var = this.f129249p;
        ArrayList arrayList = (ArrayList) v0Var.f129462g.w(es2.d.f223663j, 1);
        this.f129247n = arrayList.size();
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            fs2.d dVar = (fs2.d) it.next();
            String str = dVar.f233045b;
            if (!v0Var.f129465m.containsKey(str)) {
                List arrayList2 = (List) map.get(str);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(16);
                    map.put(str, arrayList2);
                }
                arrayList2.add(Long.valueOf(dVar.f233044a));
            }
        }
        v0Var.f129465m.putAll(map);
        this.f129248o = map.size();
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{touched: %d users: %d}", Integer.valueOf(this.f129247n), Integer.valueOf(this.f129248o));
    }
}

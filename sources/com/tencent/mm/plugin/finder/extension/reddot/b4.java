package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import wq4.ii2;
import wq4.qk2;

/* loaded from: classes7.dex */
public final class b4 implements rr.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f99605a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qk2 f99606b;

    public b4(String str, qk2 qk2Var) {
        this.f99605a = str;
        this.f99606b = qk2Var;
    }

    @Override // rr.e
    public void a(String sessionId, int i16, Map map) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        if (i16 == 0) {
            if ((map == null || map.isEmpty()) || !kotlin.jvm.internal.o.b(sessionId, this.f99605a)) {
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                ii2 ii2Var = new ii2();
                ii2Var.set(0, (String) entry.getKey());
                ii2Var.set(1, Float.valueOf(((Number) entry.getValue()).floatValue()));
                arrayList.add(ii2Var);
            }
            this.f99606b.set(9, new LinkedList(arrayList));
        }
    }
}

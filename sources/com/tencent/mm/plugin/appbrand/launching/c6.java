package com.tencent.mm.plugin.appbrand.launching;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes8.dex */
public final class c6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j6 f79662d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f79663e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(j6 j6Var, di5.l lVar) {
        super(0);
        this.f79662d = j6Var;
        this.f79663e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        for (Map.Entry entry : ((ConcurrentHashMap) h6.f79770b).entrySet()) {
            kotlin.jvm.internal.o.g(entry, "<this>");
            q4 q4Var = (q4) entry.getValue();
            h4 h4Var = q4.f80186t;
            q4Var.getClass();
            j6 stat = this.f79662d;
            kotlin.jvm.internal.o.g(stat, "stat");
            ConcurrentLinkedQueue concurrentLinkedQueue = q4Var.f80198l;
            boolean z16 = false;
            if (!concurrentLinkedQueue.isEmpty()) {
                Iterator it = concurrentLinkedQueue.iterator();
                while (true) {
                    boolean z17 = true;
                    if (!it.hasNext()) {
                        z16 = true;
                        break;
                    }
                    j6 j6Var = (j6) it.next();
                    if (j6Var.f79824a != stat.f79824a) {
                        break;
                    }
                    String str = stat.f79825b;
                    if (!(str == null || str.length() == 0) && !ym5.l.c(j6Var.f79825b, str)) {
                        break;
                    }
                    String str2 = stat.f79826c;
                    if (str2 != null && str2.length() != 0) {
                        z17 = false;
                    }
                    if (!z17 && !ym5.l.c(j6Var.f79826c, str2)) {
                        break;
                    }
                }
            }
            if (z16) {
                this.f79663e.invoke(q4Var);
            }
        }
        return oh5.f0.f319900a;
    }
}

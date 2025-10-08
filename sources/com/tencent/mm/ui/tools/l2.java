package com.tencent.mm.ui.tools;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class l2 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f197232a;

    /* renamed from: b, reason: collision with root package name */
    public final List f197233b = new ArrayList();

    public l2(Object obj) {
        this.f197232a = obj;
    }

    public final void a(Object obj) {
        Iterator it = this.f197233b.iterator();
        while (it.hasNext()) {
            ((k2) it.next()).invoke(obj);
        }
    }

    public final void b(k2 lambda) {
        kotlin.jvm.internal.o.g(lambda, "lambda");
        Object obj = this.f197232a;
        if (obj != null) {
            lambda.invoke(obj);
        } else {
            ((ArrayList) this.f197233b).add(lambda);
        }
    }
}

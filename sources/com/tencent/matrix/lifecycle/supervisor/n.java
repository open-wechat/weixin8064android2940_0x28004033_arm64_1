package com.tencent.matrix.lifecycle.supervisor;

import com.tencent.matrix.util.MemInfo;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes11.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f34272d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ArrayList arrayList) {
        super(1);
        this.f34272d = arrayList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry it = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(it, "it");
        MemInfo memInfoN4 = ((g) it.getValue()).N4();
        if (memInfoN4 != null) {
            this.f34272d.add(memInfoN4);
        }
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.mj_template.sns.compose.widget;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f65829d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(List list) {
        super(1);
        this.f65829d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o2.l1 layout = (o2.l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        Iterator it = this.f65829d.iterator();
        while (it.hasNext()) {
            o2.l1.b(layout, (o2.m1) it.next(), 0, 0, 0.0f, 4, null);
        }
        return oh5.f0.f319900a;
    }
}

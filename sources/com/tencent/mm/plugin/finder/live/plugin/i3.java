package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ry1;

/* loaded from: classes.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f106952d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f106953e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(LinkedList linkedList, l3 l3Var) {
        super(0);
        this.f106952d = linkedList;
        this.f106953e = l3Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj = null;
        LinkedList linkedList = this.f106952d;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (!md2.k4.f304092a.y1((ry1) next)) {
                    obj = next;
                    break;
                }
            }
            obj = (ry1) obj;
        }
        boolean z16 = obj == null;
        l3 l3Var = this.f106953e;
        if (z16) {
            l3Var.f107266r.setTextColor(l3Var.f107267s.getContext().getColor(R.color.f35393an));
        } else {
            l3Var.f107266r.setTextColor(l3Var.f107267s.getContext().getColor(R.color.f35394ao));
        }
        return oh5.f0.f319900a;
    }
}

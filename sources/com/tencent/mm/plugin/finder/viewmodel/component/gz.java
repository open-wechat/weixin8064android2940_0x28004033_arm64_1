package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class gz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ jz f126500d;

    /* renamed from: e */
    public final /* synthetic */ WxRecyclerAdapter f126501e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz(jz jzVar, WxRecyclerAdapter wxRecyclerAdapter) {
        super(0);
        this.f126500d = jzVar;
        this.f126501e = wxRecyclerAdapter;
    }

    @Override // di5.a
    public Object invoke() {
        jz jzVar = this.f126500d;
        jzVar.f126847v1.add(new WeakReference(this.f126501e));
        Iterator it = jzVar.f126847v1.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() == null) {
                it.remove();
            }
        }
        return oh5.f0.f319900a;
    }
}

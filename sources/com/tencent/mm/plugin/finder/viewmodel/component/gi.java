package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class gi extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ki f126466d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi(ki kiVar) {
        super(1);
        this.f126466d = kiVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        bo2.q it = (bo2.q) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ki kiVar = this.f126466d;
        Iterator it5 = kiVar.f126904f.iterator();
        while (it5.hasNext()) {
            ((w65.d) it5.next()).b();
        }
        kiVar.f126904f.clear();
        bo2.q qVar = kiVar.f126902d;
        if (qVar != null) {
            ViewParent parent = qVar.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(qVar);
            }
        }
        kiVar.f126902d = null;
        return oh5.f0.f319900a;
    }
}

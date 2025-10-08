package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Iterator;
import java.util.List;
import wq4.al2;

/* loaded from: classes2.dex */
public final class bv extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ c75.s0 f97471a;

    /* renamed from: b */
    public final /* synthetic */ dv f97472b;

    public bv(c75.s0 s0Var, dv dvVar) {
        this.f97471a = s0Var;
        this.f97472b = dvVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            try {
                com.tencent.mm.plugin.finder.feed.kr krVar = (com.tencent.mm.plugin.finder.feed.kr) this.f97471a.f20435i;
                if (krVar != null) {
                    dv dvVar = this.f97472b;
                    List listSubList = krVar.f101352d.getList(4).subList(0, Math.min(3, krVar.f101352d.getList(4).size()));
                    kotlin.jvm.internal.o.f(listSubList, "subList(...)");
                    Iterator it = listSubList.iterator();
                    String str = "";
                    while (it.hasNext()) {
                        str = str + ah0.v.t(((FinderObject) it.next()).getId()) + '|';
                    }
                    al2 al2Var = dvVar.f97665e;
                    if (al2Var != null) {
                        to2.s1 s1Var = (to2.s1) d05.u.f207372a.e(dz0.w6.class).a(to2.s1.class);
                        s1Var.getClass();
                        Integer num = (Integer) s1Var.f366374f.get(to2.s1.f366372i.a(krVar));
                        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Bf(str, num == null ? -1 : num.intValue(), al2Var);
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.StreamCardFeedConvert", e16, "", new Object[0]);
            }
        }
    }
}

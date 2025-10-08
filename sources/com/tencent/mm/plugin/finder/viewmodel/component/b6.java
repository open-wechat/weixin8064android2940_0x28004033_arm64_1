package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes14.dex */
public final class b6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e32.c0 f125816d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ uo.a f125817e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(e32.c0 c0Var, uo.a aVar) {
        super(0);
        this.f125816d = c0Var;
        this.f125817e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        uo.a aVar;
        to.x xVar = (to.x) this.f125816d.getBulletManager().c().f366092d.f366064J;
        int i16 = 0;
        while (true) {
            int i17 = xVar.f366111k;
            aVar = this.f125817e;
            if (i16 >= i17) {
                break;
            }
            uo.a[] aVarArr = xVar.f366113m;
            if (aVarArr[i16] == aVar) {
                aVarArr[i16] = null;
            }
            i16++;
        }
        int size = ((ArrayList) xVar.f366114n).size();
        for (int i18 = 0; i18 < size; i18++) {
            Iterator it = ((List) ((ArrayList) xVar.f366114n).get(i18)).iterator();
            while (it.hasNext()) {
                uo.a aVar2 = (uo.a) it.next();
                if (aVar2 == aVar) {
                    it.remove();
                    xVar.f366046a--;
                    ((LinkedList) xVar.f366048c).add(aVar2);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

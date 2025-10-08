package com.tencent.mm.feature.finder.live;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import wq4.ad2;
import wq4.jp1;
import wq4.vq0;

/* loaded from: classes.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s00.t0 f62754d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(s00.t0 t0Var) {
        super(1);
        this.f62754d = t0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map map;
        LinkedList<ad2> list;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar == null) {
            return null;
        }
        int i16 = fVar.f66520a;
        s00.t0 t0Var = this.f62754d;
        if (i16 != 0 || fVar.f66521b != 0) {
            ((com.tencent.mm.plugin.taskbar.ui.e2) t0Var).a(new HashMap(), 0);
            return fVar;
        }
        vq0 vq0Var = (vq0) fVar.f66523d;
        if (vq0Var == null || (list = vq0Var.getList(1)) == null) {
            map = new HashMap();
        } else {
            int iC = ph5.b1.c(ph5.d0.q(list, 10));
            if (iC < 16) {
                iC = 16;
            }
            map = new LinkedHashMap(iC);
            for (ad2 ad2Var : list) {
                Long lValueOf = Long.valueOf(ad2Var.getLong(0));
                jp1 jp1Var = (jp1) ad2Var.getCustom(1);
                map.put(lValueOf, Integer.valueOf(jp1Var != null ? jp1Var.getInteger(2) : 1));
            }
        }
        ((com.tencent.mm.plugin.taskbar.ui.e2) t0Var).a(map, ((vq0) fVar.f66523d).getInteger(3));
        return fVar;
    }
}

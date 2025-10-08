package com.tencent.mm.plugin.messenger.foundation;

import com.tencent.mm.storage.i8;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import r53.k4;
import r53.t2;

@cv4.b
/* loaded from: classes7.dex */
public class a extends bv4.w implements t2 {

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f139847d = new ConcurrentHashMap();

    public void aa(com.tencent.mm.modelbase.p0 p0Var, i8 i8Var, Map map) {
        r53.a aVarFa = fa(i8Var.getType());
        if (aVarFa != null) {
            aVarFa.b(p0Var, i8Var, map);
        }
    }

    public boolean da(com.tencent.mm.modelbase.p0 p0Var, i8 i8Var, Map map) {
        r53.a aVarFa = fa(i8Var.getType());
        if (aVarFa != null) {
            return aVarFa.f(p0Var, i8Var, map);
        }
        return true;
    }

    public final r53.a fa(int i16) {
        r53.a aVar = (r53.a) this.f139847d.get(Integer.valueOf(i16));
        if (aVar != null) {
            return aVar;
        }
        for (zq.q qVar : ((zq.c) zq.g.f(k4.class)).all()) {
            if (qVar.hasKey(Integer.valueOf(i16))) {
                return (r53.a) qVar.get();
            }
        }
        return null;
    }
}

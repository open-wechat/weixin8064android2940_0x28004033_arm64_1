package com.tencent.mm.feature.finder.live;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v4 f62766d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f62767e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(v4 v4Var, int i16) {
        super(0);
        this.f62766d = v4Var;
        this.f62767e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        Map map = this.f62766d.G;
        int i16 = this.f62767e;
        Set<kotlinx.coroutines.x0> set = (Set) ((LinkedHashMap) map).get(Integer.valueOf(i16));
        StringBuilder sb6 = new StringBuilder("#cancelCirculationFillingActivityIconOfSourceType source=");
        sb6.append(i16);
        sb6.append(" set.size=");
        sb6.append(set != null ? Integer.valueOf(set.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", sb6.toString(), null);
        if (set != null) {
            for (kotlinx.coroutines.x0 x0Var : set) {
                if (!kotlinx.coroutines.y0.h(x0Var)) {
                    x0Var = null;
                }
                if (x0Var != null) {
                    kotlinx.coroutines.y0.c(x0Var, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

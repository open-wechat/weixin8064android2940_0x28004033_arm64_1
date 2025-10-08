package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.kr2;

/* loaded from: classes2.dex */
public final class s8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final s8 f100125d = new s8();

    public s8() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String path = (String) obj;
        kotlin.jvm.internal.o.g(path, "path");
        com.tencent.mm.sdk.platformtools.m2.j("FinderTimelineRedDotHelper", "dropTimelineRedDot 1:".concat(path), null);
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        kr2 kr2VarG0 = z8VarKe.G0(path);
        ra raVarI0 = z8VarKe.I0(path);
        z8VarKe.Q(path);
        if (kr2VarG0 != null) {
            fk2.q2.l(fk2.q2.f230565a, raVarI0, kr2VarG0, 13, null, 0L, 24, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderTimelineRedDotHelper", "dropTimelineRedDot 2:".concat(path), null);
        return oh5.f0.f319900a;
    }
}

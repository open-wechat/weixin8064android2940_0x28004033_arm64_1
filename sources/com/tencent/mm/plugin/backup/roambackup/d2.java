package com.tencent.mm.plugin.backup.roambackup;

import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final d2 f87163d = new d2();

    public d2() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ArrayList pkgs = (ArrayList) obj2;
        kotlin.jvm.internal.o.g(pkgs, "pkgs");
        if (iIntValue == 0) {
            ((rd5.t0) rd5.t0.f344539d).g(new c2(pkgs));
        } else {
            i2.f87204d.set(false);
        }
        return oh5.f0.f319900a;
    }
}

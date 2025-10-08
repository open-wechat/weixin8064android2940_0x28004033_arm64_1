package com.tencent.mm.wexnet;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.s2;
import rd5.t0;
import rg0.j1;

/* loaded from: classes.dex */
public final class b0 extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f200978d;

    public b0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckResUpdateCacheFileEvent event = (CheckResUpdateCacheFileEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (!j1.a()) {
            return false;
        }
        int i16 = event.f51400g.f214046a;
        if (i16 != 108 && i16 != 109) {
            return false;
        }
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(event.f51400g.f214047b);
        s2 s2Var = event.f51400g;
        m2.j("MicroMsg.XNET.XNetLibResUpdateCacheFileEvent", "xnet lib update coming. resType: %d subtype: %d, file path: %s, file version: %d, isArm64: %b", numValueOf, numValueOf2, s2Var.f214048c, Integer.valueOf(s2Var.f214049d), Boolean.valueOf(com.tencent.mm.sdk.platformtools.z.f182626k));
        s2 s2Var2 = event.f51400g;
        String str = s2Var2.f214048c;
        String str2 = str == null ? "" : str;
        String str3 = s2Var2.f214051f;
        String str4 = str3 == null ? "" : str3;
        int i17 = s2Var2.f214049d;
        int i18 = s2Var2.f214046a;
        int i19 = s2Var2.f214047b;
        p pVar = p.f200992d;
        if (!str2.equals("")) {
            ((t0) t0.f344539d).b(new a0(str2, str4, i17, i18, i19, pVar), "XNetLibResHelper#processXnetSoResourceUpdate");
        }
        f200978d = true;
        return true;
    }
}

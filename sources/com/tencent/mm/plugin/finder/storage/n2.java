package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes2.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final n2 f120068d = new n2();

    public n2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        eo5.p pVar = eo5.p.f222559a;
        synchronized (pVar) {
            try {
                pVar.d().deleteObjects();
                pVar.c().clear();
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.WCFinderWCDB", "resetFinderAccountUpdateHistoryRecord fail", null);
            }
        }
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.plugin.appbrand.keylogger;

import java.util.List;

/* loaded from: classes8.dex */
public class a0 implements y81.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f79259a;

    public a0(List list) {
        this.f79259a = list;
    }

    @Override // y81.l
    public void a(y81.m mVar) {
        y81.a aVarB = mVar.b();
        if (aVarB == null) {
            return;
        }
        this.f79259a.add(new y81.o(aVarB, mVar.f432850c));
    }
}

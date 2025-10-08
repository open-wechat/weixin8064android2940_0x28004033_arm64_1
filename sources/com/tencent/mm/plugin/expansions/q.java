package com.tencent.mm.plugin.expansions;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class q implements i6.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0.a f94227a;

    public q(t tVar, o0.a aVar) {
        this.f94227a = aVar;
    }

    @Override // i6.h
    public Object a(i6.m mVar) {
        Exception exc;
        boolean z16;
        synchronized (mVar.f267161a) {
            synchronized (mVar.f267161a) {
                exc = mVar.f267164d;
            }
            z16 = exc != null;
        }
        if (z16) {
            m2.j("MicroMsg.exp.ExpansionsGlobal", "#isFaulted, request expansions fail", null);
            this.f94227a.apply(Boolean.FALSE);
        }
        return null;
    }
}

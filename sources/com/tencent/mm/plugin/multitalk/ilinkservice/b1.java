package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public class b1 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i4 f140709a;

    public b1(i4 i4Var) {
        this.f140709a = i4Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object a(int i16, Object obj) {
        i4 i4Var = this.f140709a;
        Map map = i4Var.f140821e2;
        if (map != null && ((ConcurrentHashMap) map).size() > 0) {
            ((ConcurrentHashMap) i4Var.f140821e2).clear();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "recv notify fail", null);
        return "";
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public /* bridge */ /* synthetic */ Object b(byte[] bArr) {
        return "";
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public byte[] c(Object obj) {
        return new byte[0];
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public boolean d() {
        return true;
    }
}

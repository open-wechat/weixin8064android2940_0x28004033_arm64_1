package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.io.IOException;
import wq4.o40;

/* loaded from: classes13.dex */
public class c2 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i4 f140730a;

    public c2(i4 i4Var) {
        this.f140730a = i4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0114  */
    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(int r4, java.lang.Object r5) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.ilinkservice.c2.a(int, java.lang.Object):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public /* bridge */ /* synthetic */ Object b(byte[] bArr) {
        return null;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public byte[] c(Object obj) {
        o40 o40Var = (o40) obj;
        if (o40Var != null) {
            try {
                return o40Var.toByteArray();
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Multitalk.ILinkService", e16, "hy: error when convert to byte array", new Object[0]);
            }
        }
        return new byte[0];
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public boolean d() {
        return true;
    }
}

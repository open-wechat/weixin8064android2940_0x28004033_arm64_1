package tq4;

import java.io.IOException;

/* loaded from: classes4.dex */
public class rg extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public int f366659a;

    /* renamed from: b, reason: collision with root package name */
    public int f366660b = 0;

    @Override // tq4.og
    public int getCmdId() {
        return 312;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return 0;
    }

    @Override // tq4.og
    public boolean getShortSupport() {
        return false;
    }

    @Override // tq4.og, tq4.mg
    public boolean isRawData() {
        return true;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        wq4.dg dgVar = new wq4.dg();
        dgVar.f397348d = lf.f366626g;
        dgVar.f397349e = 2;
        dgVar.f397350f = this.f366659a;
        int i16 = this.f366660b;
        dgVar.f397351g = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMBgFg", "somr online:%d nettype:%d ver:%d devid:%d", Integer.valueOf(i16), Integer.valueOf(dgVar.f397350f), Integer.valueOf(dgVar.f397348d), Integer.valueOf(dgVar.f397349e));
        try {
            return dgVar.toByteArray();
        } catch (IOException e16) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMBgFg", "MMBgfg toProtoBuf exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            return null;
        }
    }
}

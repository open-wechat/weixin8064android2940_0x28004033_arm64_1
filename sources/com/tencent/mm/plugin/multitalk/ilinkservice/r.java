package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class r implements com.tencent.mm.plugin.voip.model.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f140953a;

    public r(s sVar) {
        this.f140953a = sVar;
    }

    @Override // com.tencent.mm.plugin.voip.model.b
    public int a(byte[] bArr, int i16) {
        if (this.f140953a.f140962e != 2) {
            return -1;
        }
        i4.INSTANCE.getClass();
        return g0.f140784c.GetAudioData(bArr, i16) < 0 ? -1 : 0;
    }
}

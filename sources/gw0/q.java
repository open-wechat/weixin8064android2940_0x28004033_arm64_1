package gw0;

import com.tencent.mm.sdk.platformtools.m2;
import wk.h0;

/* loaded from: classes13.dex */
public class q implements wk.v {

    /* renamed from: a, reason: collision with root package name */
    public short[] f256576a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f256577b;

    public q(v vVar) {
        this.f256577b = vVar;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
        m2.e("MicroMsg.SceneVoiceInputAddr", "onRecError state = %s detailState = %s", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f256577b.b(10, -1, -1);
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) {
        int i17;
        System.currentTimeMillis();
        short[] sArr = this.f256576a;
        if (sArr == null || sArr.length < i16 / 2) {
            this.f256576a = new short[i16 / 2];
        }
        int i18 = 0;
        while (true) {
            i17 = i16 / 2;
            if (i18 >= i17) {
                break;
            }
            int i19 = i18 * 2;
            this.f256576a[i18] = (short) ((bArr[i19 + 1] << 8) | (bArr[i19] & 255));
            i18++;
        }
        v vVar = this.f256577b;
        bl.b bVar = vVar.f256595v;
        if (bVar != null && -1 == bVar.e(new h0(bArr, i16), 0, false)) {
            m2.e("MicroMsg.SceneVoiceInputAddr", "write to voice file failed", null);
        }
        short[] sArr2 = this.f256576a;
        vVar.getClass();
        for (int i26 = 0; i26 < i17; i26++) {
            short s16 = sArr2[i26];
            if (s16 > vVar.f256580d) {
                vVar.f256580d = s16;
            }
        }
        vVar.getClass();
        v.a(vVar, this.f256576a, i17);
    }
}

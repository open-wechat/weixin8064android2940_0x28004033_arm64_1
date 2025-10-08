package r34;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class o implements wk.v {

    /* renamed from: a */
    public final /* synthetic */ p f341802a;

    public o(p pVar) {
        this.f341802a = pVar;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) {
        if (i16 <= 0) {
            m2.e("MicroMsg.MicRecoder", "pcm data too low", null);
            return;
        }
        p pVar = this.f341802a;
        pVar.getClass();
        for (int i17 = 0; i17 < i16 / 2; i17++) {
            int i18 = i17 * 2;
            short s16 = (short) ((bArr[i18 + 1] << 8) | (bArr[i18] & 255));
            if (s16 > pVar.f341804f) {
                pVar.f341804f = s16;
            }
        }
        int iSend = pVar.f341803e.Send(bArr, (short) i16);
        if (iSend < 0) {
            m2.e("MicroMsg.MicRecoder", "send failed, ret: " + iSend, null);
        }
    }
}

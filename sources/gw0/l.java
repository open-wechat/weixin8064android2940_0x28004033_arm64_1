package gw0;

import com.tencent.mm.sdk.platformtools.m2;
import wk.h0;

/* loaded from: classes13.dex */
public class l implements wk.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f256557a;

    public l(p pVar) {
        this.f256557a = pVar;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) {
        com.tencent.qqpinyin.voicerecoapi.c cVar = new com.tencent.qqpinyin.voicerecoapi.c();
        int i17 = i16 / 2;
        short[] sArr = new short[i17];
        for (int i18 = 0; i18 < i17; i18++) {
            int i19 = i18 * 2;
            sArr[i18] = (short) ((bArr[i19 + 1] << 8) | (bArr[i19] & 255));
        }
        p pVar = this.f256557a;
        com.tencent.qqpinyin.voicerecoapi.d dVar = pVar.f256572p;
        if (dVar != null) {
            dVar.a(sArr, i17, cVar);
        }
        pVar.getClass();
        for (int i26 = 0; i26 < i17; i26++) {
            short s16 = sArr[i26];
            if (s16 > pVar.f256564e) {
                pVar.f256564e = s16;
            }
        }
        bl.b bVar = pVar.f256571o;
        int iA = bVar != null ? bVar.a(new h0(bArr, i16), 0) : -1;
        if (-1 == iA) {
            pVar.b();
            m2.e("MicroMsg.SceneVoiceAddr", "write to file failed", null);
            return;
        }
        int i27 = pVar.f256565f + iA;
        pVar.f256565f = i27;
        if (i27 > 3300 && !pVar.f256566g) {
            pVar.f256575s.sendEmptyMessage(0);
            pVar.f256566g = true;
        }
        int i28 = cVar.f201879a;
        if (i28 == 2 || i28 == 3) {
            m2.j("MicroMsg.SceneVoiceAddr", "state.vad_flag: " + cVar.f201879a, null);
            pVar.b();
        }
    }
}

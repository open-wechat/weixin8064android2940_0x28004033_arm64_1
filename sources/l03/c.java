package l03;

import com.tencent.mm.plugin.appbrand.media.record.m0;
import com.tencent.mm.plugin.appbrand.media.record.record_imp.RecordParam;
import com.tencent.mm.sdk.platformtools.m2;
import wk.w;

/* loaded from: classes15.dex */
public class c implements wk.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f295009a;

    public c(e eVar) {
        this.f295009a = eVar;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
        m2.e("MicroMsg.LiteAppRecorder", "LiteApp state:%d, detailState:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        d dVar = this.f295009a.f295015f;
        if (dVar != null) {
            m mVar = (m) dVar;
            mVar.getClass();
            m2.j("MicroMsg.LiteAppRecordMgr", "LiteApp onRecError state:%d, detailState:%d", Integer.valueOf(i16), Integer.valueOf(i17));
            v vVar = mVar.f295026a;
            vVar.b();
            vVar.h(1);
        }
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) {
        v vVar;
        y91.e eVar;
        e eVar2;
        byte[] bArr2 = null;
        m2.j("MicroMsg.LiteAppRecorder", "LiteApp onRecPcmDataReady()", null);
        d dVar = this.f295009a.f295015f;
        if (dVar == null || (eVar = (vVar = ((m) dVar).f295026a).f295047f) == null || (eVar2 = vVar.f295042a) == null) {
            return;
        }
        w wVar = eVar2.f295010a;
        vVar.f295050i += wVar != null ? wVar.f392680h : 20;
        try {
            if (!eVar.a(vVar.f295049h, bArr, i16)) {
                m2.e("MicroMsg.LiteAppRecordMgr", "LiteApp encode pcm fail!", null);
            }
            if (vVar.f295053l > 0) {
                if (vVar.f295045d.f80892e == 16000) {
                    int i17 = i16 % 4;
                    if (i17 != 0) {
                        i16 -= i17;
                    }
                    if (i16 > 0) {
                        int i18 = i16 / 2;
                        bArr2 = new byte[i18];
                        for (int i19 = 0; i19 < i18; i19 += 2) {
                            int i26 = i19 * 2;
                            bArr2[i19] = bArr[i26];
                            bArr2[i19 + 1] = bArr[i26 + 1];
                        }
                    }
                    bArr = bArr2;
                    i16 = bArr.length;
                }
                double d16 = 0.0d;
                for (int i27 = 0; i27 < i16 / 2; i27++) {
                    int i28 = i27 * 2;
                    short s16 = (short) ((bArr[i28 + 1] << 8) | (bArr[i28] & 255));
                    d16 += s16 * s16;
                }
                double dLog10 = Math.log10(d16 / i16) * 10.0d;
                if (Double.isNaN(dLog10) || Double.isInfinite(dLog10)) {
                    return;
                }
                int i29 = vVar.f295055n;
                if (i29 <= 1) {
                    vVar.f295054m = (int) dLog10;
                } else {
                    vVar.f295054m = (int) (((vVar.f295054m * (i29 - 1)) + dLog10) / i29);
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.LiteAppRecordMgr", e16, "onRecPcmDataReady", new Object[0]);
            RecordParam recordParam = vVar.f295045d;
            if (recordParam != null && "mp3".equalsIgnoreCase(recordParam.f80895h)) {
                m0.a(19);
                return;
            }
            RecordParam recordParam2 = vVar.f295045d;
            if (recordParam2 == null || !"aac".equalsIgnoreCase(recordParam2.f80895h)) {
                return;
            }
            m0.a(23);
        }
    }
}

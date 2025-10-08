package ez0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f224673a = new l();

    public final void a(boolean z16, long j16, int i16) {
        oh5.o oVar;
        m2.j("MicroMsg.Mp4ParserStat", "markParseCost, useLazy:" + z16 + ", cost:" + j16 + ", timetTableLength:" + i16, null);
        if (j16 < 0 || i16 < 0) {
            return;
        }
        if (z16) {
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.t(1290L, 8L, j16);
            fVar.t(1290L, 9L, 1L);
        } else {
            ql3.f fVar2 = ql3.f.INSTANCE;
            fVar2.t(1290L, 3L, j16);
            fVar2.t(1290L, 4L, 1L);
        }
        if (i16 >= 0 && i16 < 31) {
            oVar = z16 ? new oh5.o(13, 22, 23) : new oh5.o(13, 47, 48);
        } else {
            if (31 <= i16 && i16 < 61) {
                oVar = z16 ? new oh5.o(14, 26, 27) : new oh5.o(14, 51, 52);
            } else {
                if (61 <= i16 && i16 < 121) {
                    oVar = z16 ? new oh5.o(15, 30, 31) : new oh5.o(15, 55, 56);
                } else {
                    if (121 <= i16 && i16 < 181) {
                        oVar = z16 ? new oh5.o(16, 34, 35) : new oh5.o(16, 59, 60);
                    } else {
                        oVar = 181 <= i16 && i16 < 241 ? z16 ? new oh5.o(17, 38, 39) : new oh5.o(17, 63, 64) : z16 ? new oh5.o(18, 43, 44) : new oh5.o(18, 67, 68);
                    }
                }
            }
        }
        int iIntValue = ((Number) oVar.f319915d).intValue();
        int iIntValue2 = ((Number) oVar.f319916e).intValue();
        int iIntValue3 = ((Number) oVar.f319917f).intValue();
        ql3.f fVar3 = ql3.f.INSTANCE;
        fVar3.t(1290L, iIntValue, 1L);
        fVar3.t(1290L, iIntValue2, j16);
        fVar3.t(1290L, iIntValue3, 1L);
    }
}

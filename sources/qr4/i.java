package qr4;

import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mediabasic.data.MediaErrorInfo;
import com.tencent.mm.plugin.mediabasic.data.MediaSingleInfo;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import ph5.n0;

/* loaded from: classes13.dex */
public final class i extends b {
    @Override // qr4.b
    public Object d(l53.d dVar, l53.e eVar, Continuation continuation) {
        int i16;
        boolean z16 = true;
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(((MediaSingleInfo) n0.V(dVar.f296030a)).f139836e, true);
        if (bVarC != null) {
            int i17 = bVarC.f152632c;
            int i18 = bVarC.f152633d;
            int i19 = bVarC.f152643n;
            if (i19 != 90 && i19 != 270) {
                z16 = false;
            }
            if (z16) {
                i16 = i17;
                i17 = i18;
            } else {
                i16 = i18;
            }
            if (i17 > i16) {
                VideoTransPara videoTransPara = eVar.f296032a;
                int i26 = videoTransPara.f66754e;
                if (i17 <= i26) {
                    i26 = i17;
                }
                int i27 = (i18 * i26) / i17;
                videoTransPara.f66753d = i26;
                videoTransPara.f66754e = i27;
                m2.j("MicroMsg.VideoNotCropRemuxChain", "VideoNotCropRemuxChain make size:" + i26 + ' ' + i27, null);
            } else {
                VideoTransPara videoTransPara2 = eVar.f296032a;
                int i28 = videoTransPara2.f66754e;
                if (i16 <= i28) {
                    i28 = i16;
                }
                int i29 = (i17 * i28) / i16;
                videoTransPara2.f66753d = i29;
                videoTransPara2.f66754e = i28;
                m2.j("MicroMsg.VideoNotCropRemuxChain", "VideoNotCropRemuxChain make size:" + i29 + ' ' + i28, null);
            }
        }
        return new MediaErrorInfo(l53.h.f296037f, 0, null, null, 12, null);
    }
}

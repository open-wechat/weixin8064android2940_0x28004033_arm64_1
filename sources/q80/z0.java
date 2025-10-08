package q80;

import com.tencent.mm.plugin.ringtone.uic.b3;

/* loaded from: classes9.dex */
public interface z0 {
    static /* synthetic */ void M0(z0 z0Var, long j16, int i16, vl3.f fVar, long j17, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doReportRingtoneRecommend");
        }
        if ((i17 & 2) != 0) {
            i16 = 0;
        }
        int i18 = i16;
        if ((i17 & 4) != 0) {
            fVar = null;
        }
        vl3.f fVar2 = fVar;
        if ((i17 & 8) != 0) {
            j17 = 0;
        }
        ((b3) z0Var).B3(j16, i18, fVar2, j17);
    }

    static /* synthetic */ void a0(z0 z0Var, long j16, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doReportRingtoneSearchSuggestion");
        }
        if ((i17 & 2) != 0) {
            i16 = 0;
        }
        ((b3) z0Var).C3(j16, i16);
    }
}

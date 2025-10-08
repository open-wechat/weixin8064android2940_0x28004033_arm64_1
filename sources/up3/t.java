package up3;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.setting.WaveAudioHAid;
import com.tencent.mm.plugin.setting.ui.setting.hd;
import com.tencent.mm.repairer.config.haid.RepairerConfigHAidEnable;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.xweb.s1;
import i90.m0;
import i90.p0;
import jt.r0;
import jt.s0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.x0;

@cv4.b
/* loaded from: classes7.dex */
public final class t extends bv4.w implements p0 {
    public int Ba(long j16, int i16, int i17, int i18, int i19, int i26) {
        m2.j("MicroMsg.SettingsHearingAidService", "WaveHAid, init haid inst, type:" + i16 + ", device:" + i17 + ", scene:" + i18 + ", sr:" + i19 + ", ch:" + i26 + '.', null);
        return WaveAudioHAid.Init(j16, i16, i17, i18, i19, i26);
    }

    public boolean Ca() {
        m0 m0VarMa = ma();
        return (m0VarMa != m0.f268529f && m0VarMa != m0.f268528e) && Fa();
    }

    public boolean Fa() {
        return qy1.d.g().c(new RepairerConfigHAidEnable()) == 1;
    }

    public void Ia(x0 lifecycleScope, m0 mode) {
        String str;
        kotlin.jvm.internal.o.g(lifecycleScope, "lifecycleScope");
        kotlin.jvm.internal.o.g(mode, "mode");
        StringBuilder sb6 = new StringBuilder("HearingAid_");
        long jM = qy1.d.g().m();
        int i16 = 1;
        if (jM == 0) {
            str = "0";
        } else if (jM > 0) {
            str = Long.toString(jM, 10);
        } else {
            char[] cArr = new char[64];
            long j16 = (jM >>> 1) / 5;
            long j17 = 10;
            int i17 = 63;
            cArr[63] = Character.forDigit((int) (jM - (j16 * j17)), 10);
            for (long j18 = 0; j16 > j18; j18 = 0) {
                i17--;
                cArr[i17] = Character.forDigit((int) (j16 % j17), 10);
                j16 /= j17;
            }
            str = new String(cArr, i17, 64 - i17);
        }
        sb6.append(str);
        String string = sb6.toString();
        m2.j("MicroMsg.SettingsHearingAidService", "current select mode (update set mode) is " + mode.name() + ", uin is " + string, null);
        int iOrdinal = mode.ordinal();
        if (iOrdinal == 0) {
            i16 = 0;
        } else if (iOrdinal != 1) {
            int i18 = 3;
            if (iOrdinal == 2) {
                i16 = i18;
            } else if (iOrdinal != 3) {
                i18 = 4;
                if (iOrdinal != 4) {
                    if (iOrdinal != 5) {
                        throw new oh5.j();
                    }
                    i16 = i18;
                }
            } else {
                i16 = 2;
            }
        } else {
            i16 = 100;
        }
        kotlinx.coroutines.l.d(lifecycleScope, null, null, new hd(i16, null), 3, null);
        if (ma() != m0.f268528e) {
            r4.H(string).putString("hearing_aid_mode_local_old", ma().name());
        }
        r4.H(string).putString("hearing_aid_mode_local", mode.name());
    }

    public long aa() {
        m2.j("MicroMsg.SettingsHearingAidService", "WaveHAid, create haid inst.", null);
        return WaveAudioHAid.CreateInst();
    }

    public void da(long j16) {
        m2.j("MicroMsg.SettingsHearingAidService", "WaveHAid, destroy haid inst", null);
        WaveAudioHAid.DestroyInst(j16);
    }

    public int fa() {
        int iOrdinal = ma().ordinal();
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return 2;
            }
            if (iOrdinal == 4) {
                return 1;
            }
            if (iOrdinal == 5) {
                return 4;
            }
        }
        return 3;
    }

    public int ga() {
        int i16 = (((jk.g) ((s0) n0.c(s0.class))).Ba() ? new r0(4, a3.f181960a.getResources().getString(R.string.a6m), 0, 4, null) : ((jk.g) ((s0) n0.c(s0.class))).Ia() ? new r0(3, a3.f181960a.getResources().getString(R.string.a6o), 0, 4, null) : ((jk.g) ((s0) n0.c(s0.class))).Ca() ? new r0(1, a3.f181960a.getResources().getString(R.string.a6p), 0, 4, null) : new r0(2, a3.f181960a.getResources().getString(R.string.a6n), 0, 4, null)).f284104a;
        if (i16 != 1) {
            if (i16 == 2) {
                return 1;
            }
            if (i16 == 3 || i16 == 4) {
                return 3;
            }
        }
        return 2;
    }

    public m0 ma() {
        String str;
        Object objM311constructorimpl;
        if (!js4.d.b()) {
            return m0.f268528e;
        }
        StringBuilder sb6 = new StringBuilder("HearingAid_");
        long jM = qy1.d.g().m();
        if (jM == 0) {
            str = "0";
        } else if (jM > 0) {
            str = Long.toString(jM, 10);
        } else {
            char[] cArr = new char[64];
            long j16 = (jM >>> 1) / 5;
            long j17 = 10;
            int i16 = 63;
            cArr[63] = Character.forDigit((int) (jM - (j16 * j17)), 10);
            while (j16 > 0) {
                i16--;
                cArr[i16] = Character.forDigit((int) (j16 % j17), 10);
                j16 /= j17;
            }
            str = new String(cArr, i16, 64 - i16);
        }
        sb6.append(str);
        String string = sb6.toString();
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(m0.valueOf(String.valueOf(r4.H(string).getString("hearing_aid_mode_local", "CLOSE"))));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m314exceptionOrNullimpl(objM311constructorimpl) != null) {
            objM311constructorimpl = m0.f268528e;
        }
        return (m0) objM311constructorimpl;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        boolean zCa = Ca();
        int iFa = fa();
        int iGa = ga();
        m2.j("MicroMsg.SettingsHearingAidService", "initXWebAudioHAidConfig, enable:" + zCa + ", haidType:" + iFa + ", haidDevice:" + iGa, null);
        s1.a(zCa, iFa, iGa, null);
    }

    public m0 sa() {
        String str;
        Object objM311constructorimpl;
        StringBuilder sb6 = new StringBuilder("HearingAid_");
        long jM = qy1.d.g().m();
        if (jM == 0) {
            str = "0";
        } else if (jM > 0) {
            str = Long.toString(jM, 10);
        } else {
            char[] cArr = new char[64];
            long j16 = (jM >>> 1) / 5;
            long j17 = 10;
            int i16 = 63;
            cArr[63] = Character.forDigit((int) (jM - (j16 * j17)), 10);
            while (j16 > 0) {
                i16--;
                cArr[i16] = Character.forDigit((int) (j16 % j17), 10);
                j16 /= j17;
            }
            str = new String(cArr, i16, 64 - i16);
        }
        sb6.append(str);
        String string = sb6.toString();
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(m0.valueOf(String.valueOf(r4.H(string).getString("hearing_aid_mode_local_old", "CLOSE"))));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m314exceptionOrNullimpl(objM311constructorimpl) != null) {
            objM311constructorimpl = m0.f268528e;
        }
        return (m0) objM311constructorimpl;
    }

    public m0 ya() {
        String str;
        Object objM311constructorimpl;
        StringBuilder sb6 = new StringBuilder("HearingAid_");
        long jM = qy1.d.g().m();
        if (jM == 0) {
            str = "0";
        } else if (jM > 0) {
            str = Long.toString(jM, 10);
        } else {
            char[] cArr = new char[64];
            long j16 = (jM >>> 1) / 5;
            long j17 = 10;
            int i16 = 63;
            cArr[63] = Character.forDigit((int) (jM - (j16 * j17)), 10);
            while (j16 > 0) {
                i16--;
                cArr[i16] = Character.forDigit((int) (j16 % j17), 10);
                j16 /= j17;
            }
            str = new String(cArr, i16, 64 - i16);
        }
        sb6.append(str);
        String string = sb6.toString();
        try {
            Result.Companion companion = Result.INSTANCE;
            int i17 = r4.H(string).getInt("hearing_aid_mode_remote", 0);
            objM311constructorimpl = Result.m311constructorimpl(i17 != 0 ? i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? i17 != 100 ? m0.f268528e : m0.f268529f : m0.f268533m : m0.f268530g : m0.f268531h : m0.f268532i : m0.f268528e);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m314exceptionOrNullimpl(objM311constructorimpl) != null) {
            objM311constructorimpl = m0.f268528e;
        }
        return (m0) objM311constructorimpl;
    }
}

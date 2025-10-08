package gw3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import iw1.d0;
import rg0.j1;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f256635a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f256636b;

    public final boolean a() {
        f256636b = pg.a.g(d0.clicfg_sns_record_resolution_ratio_9_16, true);
        int iR = j1.u().d().r(y2.USERINFO_SNS_USE_NEW_RECORD_INT_SYNC, 0);
        if (iR == 0) {
            m2.j("MicroMsg.SnsRecordPostNewConfig", "enableRecordWithFixedResolutionFlag " + f256636b, null);
            return f256636b;
        }
        if (iR != 2) {
            if (f256636b) {
                m2.j("MicroMsg.SnsRecordPostNewConfig", "enableRecordWithFixedResolutionFlag false", null);
                f256636b = false;
            }
            return false;
        }
        if (!f256636b) {
            m2.j("MicroMsg.SnsRecordPostNewConfig", "enableRecordWithFixedResolutionFlag true", null);
            f256636b = true;
        }
        return true;
    }
}

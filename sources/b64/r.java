package b64;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import e64.b0;
import ht4.e0;
import wk5.n0;

/* loaded from: classes9.dex */
public final class r extends g64.h {
    public static final e0 Q = g64.h.initAutoDBInfo(g64.h.class);
    public b0 P;

    @Override // g64.h, ht4.f0
    public e0 getDBInfo() {
        e0 _dbInfo = Q;
        kotlin.jvm.internal.o.f(_dbInfo, "_dbInfo");
        return _dbInfo;
    }

    public final b0 y0() {
        String str = this.field_textStatusExtInfo;
        boolean z16 = true;
        if (str != null && str.hashCode() == 0) {
            return this.P;
        }
        String str2 = this.field_textStatusExtInfo;
        if (str2 != null && !n0.K(str2)) {
            z16 = false;
        }
        if (z16) {
            return null;
        }
        b0 b0Var = new b0();
        try {
            b0Var.parseFrom(Base64.decode(str2, 0));
        } catch (Throwable th6) {
            m2.n("MicroMsg.TextStatus.TextStatusStrangerContact", th6, "getStatus err", new Object[0]);
        }
        this.P = b0Var;
        return b0Var;
    }
}

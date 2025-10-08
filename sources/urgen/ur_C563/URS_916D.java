package urgen.ur_C563;

import ah0.v;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.unit_rc.BaseObjectDef;
import di5.l;
import dz0.w6;
import gf5.sy;
import gl.d4;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.w1;
import pp2.f5;
import u01.a0;
import u01.d;
import u01.e;
import u01.m;
import u01.q;
import u01.r;
import u01.s;
import u01.t;
import u01.x;
import u01.y;
import u01.z;
import wk5.q0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b \u0010!J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J'\u0010\n\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010\r\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u001a\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u001a\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J:\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J2\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\b\u0010\u001d\u001a\u00020\u0002H\u0007J\u001a\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007\u00a8\u0006\""}, d2 = {"Lurgen/ur_C563/URS_916D;", "", "", d4.COL_USERNAME, "Lcom/tencent/unit_rc/BaseObjectDef;", "callback", "Loh5/f0;", "UR_DE87", "", "hashUsernames", "UR_AB4D", "([Ljava/lang/String;Lcom/tencent/unit_rc/BaseObjectDef;)V", "UR_ADC3", "UR_17B3", "UR_64F8", "UR_2A1E", "", "isCancel", "", "tingItemData", "", "requestScene", TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, "UR_940F", "feedId", "nonceId", "actToLike", "realName", "UR_5A45", "UR_AB70", "finderInfo", "UR_4B28", "<init>", "()V", "plugin-ilink_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class URS_916D {
    public static final URS_916D INSTANCE = new URS_916D();

    private URS_916D() {
    }

    public static final void UR_17B3(BaseObjectDef baseObjectDef) {
        r rVar;
        z zVar = a0.f368705e;
        m mVar = (m) baseObjectDef;
        if (mVar == null) {
            rVar = null;
        } else {
            if (mVar instanceof a0) {
            }
            rVar = new r(mVar);
        }
        e.f(rVar);
    }

    public static final void UR_2A1E(String username, BaseObjectDef baseObjectDef) {
        q qVar;
        o.g(username, "username");
        z zVar = a0.f368705e;
        m mVar = (m) baseObjectDef;
        if (mVar == null) {
            qVar = null;
        } else {
            if (mVar instanceof a0) {
            }
            qVar = new q(mVar);
        }
        e.e(username, qVar);
    }

    public static final void UR_4B28(byte[] finderInfo, BaseObjectDef baseObjectDef) {
        o.g(finderInfo, "finderInfo");
        l lVarA = a0.f368705e.a((m) baseObjectDef);
        m2.j("MicroMsg.Ting" + ".".concat("TingFinderSourcePlugin"), "requestMediaInfo", null);
        sy from = new sy().parseFrom(finderInfo);
        f5 f5Var = (f5) n0.c(f5.class);
        String tid = from.getTid();
        o.d(tid);
        ((w6) f5Var).Yg(q0.c(tid), from.b(), 0, true, false, "", new d(from, lVarA));
    }

    public static final void UR_5A45(String feedId, String nonceId, boolean z16, boolean z17, BaseObjectDef baseObjectDef) {
        o.g(feedId, "feedId");
        o.g(nonceId, "nonceId");
        z zVar = a0.f368705e;
        m mVar = (m) baseObjectDef;
        if (mVar != null && (mVar instanceof a0)) {
        }
        ((w6) ((f5) n0.c(f5.class))).Qb(z16, nonceId, v.Y(feedId), z17);
    }

    public static final void UR_64F8(String username, BaseObjectDef baseObjectDef) {
        u01.o oVar;
        o.g(username, "username");
        z zVar = a0.f368705e;
        m mVar = (m) baseObjectDef;
        if (mVar == null) {
            oVar = null;
        } else {
            if (mVar instanceof a0) {
            }
            oVar = new u01.o(mVar);
        }
        e.b(username, oVar);
    }

    public static final void UR_940F(String username, boolean z16, byte[] tingItemData, long j16, String extraInfo, BaseObjectDef baseObjectDef) {
        t tVar;
        o.g(username, "username");
        o.g(tingItemData, "tingItemData");
        o.g(extraInfo, "extraInfo");
        z zVar = a0.f368705e;
        m mVar = (m) baseObjectDef;
        if (mVar == null) {
            tVar = null;
        } else {
            if (mVar instanceof a0) {
            }
            tVar = new t(mVar);
        }
        e.a(username, z16, tingItemData, j16, extraInfo, tVar);
    }

    public static final void UR_AB4D(String[] hashUsernames, BaseObjectDef callback) {
        x xVar;
        o.g(hashUsernames, "hashUsernames");
        z zVar = a0.f368705e;
        m mVar = (m) callback;
        if (mVar == null) {
            xVar = null;
        } else {
            if (mVar instanceof a0) {
            }
            xVar = new x(mVar);
        }
        e.d(hashUsernames, xVar);
    }

    public static final String UR_AB70() {
        String strS = w1.s();
        return strS == null ? "" : strS;
    }

    public static final void UR_ADC3(BaseObjectDef baseObjectDef) {
        y yVar;
        z zVar = a0.f368705e;
        m mVar = (m) baseObjectDef;
        if (mVar == null) {
            yVar = null;
        } else {
            if (mVar instanceof a0) {
            }
            yVar = new y(mVar);
        }
        if (yVar != null) {
            String strS = w1.s();
            if (strS == null) {
                strS = "";
            }
            yVar.invoke(strS);
        }
    }

    public static final void UR_DE87(String username, BaseObjectDef baseObjectDef) {
        s sVar;
        o.g(username, "username");
        z zVar = a0.f368705e;
        m mVar = (m) baseObjectDef;
        if (mVar == null) {
            sVar = null;
        } else {
            if (mVar instanceof a0) {
            }
            sVar = new s(mVar);
        }
        e.c(username, sVar);
    }
}

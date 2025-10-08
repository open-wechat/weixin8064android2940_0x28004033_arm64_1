package sg1;

import android.content.Context;
import com.tencent.mm.repairer.config.migration.RepairerConfigEnableNewMigration;
import com.tencent.mm.repairer.config.migration.RepairerConfigEnablePureOfflineMigration;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.b4;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import gf5.c40;
import gf5.du;
import gf5.g70;
import gf5.h70;
import java.util.HashMap;
import java.util.Map;
import nt0.g9;
import r53.i3;

@cv4.b
/* loaded from: classes7.dex */
public final class s1 extends bv4.w implements tt.v {

    /* renamed from: g */
    public static final n1 f355940g = new n1(null);

    /* renamed from: d */
    public volatile bd0.p1 f355941d;

    /* renamed from: e */
    public Integer f355942e;

    /* renamed from: f */
    public Integer f355943f;

    public void Ba(Context context, String deviceName, String contactName, String nickName, long j16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(deviceName, "deviceName");
        kotlin.jvm.internal.o.g(contactName, "contactName");
        kotlin.jvm.internal.o.g(nickName, "nickName");
        m2.j("MM.Mig.RoamMigrationService", "[showExportToPcOnDemand] deviceName=" + deviceName + ", contactName=" + contactName + ", nickName=" + nickName + ", createTime=" + j16, null);
        aa(true);
        h70 h70VarD = i0.f355834a.d();
        if (h70VarD != h70.NOTIFY_CODE_NONE) {
            m2.s("MM.Mig.RoamMigrationService", "[showExportToPcOnDemand] status=" + h70VarD, null);
            return;
        }
        gf5.g0 g0Var = new gf5.g0();
        g0Var.f240168d = deviceName;
        boolean[] zArr = g0Var.f240172h;
        zArr[1] = true;
        g0Var.f240170f = nickName;
        zArr[3] = true;
        g0Var.f240169e = contactName;
        zArr[2] = true;
        g0Var.f240171g = j16 / 1000;
        zArr[4] = true;
        ya(context, tt.c0.f366873e, ph5.c1.h(new oh5.l("action", "exportPcOnDemand"), new oh5.l("singleExportArgs", g0Var.toByteArray())));
    }

    public final void aa(boolean z16) {
        if (z16) {
            requireAccountInitialized();
            if (((b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ma()).q0()) {
                g9.a();
            }
        }
        i0 i0Var = i0.f355834a;
        synchronized (i0Var) {
            m2.j("MM.Mig.MigrationGlobalHolder", "[initialize] accountAware=" + z16 + ", instanceId=" + i0.f355835b, null);
            if (i0.f355835b != 0) {
                i0.f355835b++;
                return;
            }
            i0.f355835b++;
            if (z16) {
                String strK = rg0.j1.b().k();
                kotlin.jvm.internal.o.f(strK, "getUserName(...)");
                i0.f355846m = strK;
                String strO = new r6(new r6(q7.b("roam_backup"), "migration").o(), "cache").o();
                kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                m2.j("MM.Mig.RoamMigrationService", "[getCachePath] migrationCache=".concat(strO), null);
                if (!w6.k(strO)) {
                    w6.v(strO);
                }
                i0.f355845l = strO;
            } else {
                i0.f355846m = "";
                String strO2 = new r6(q7.b("po_migration"), "cache").o();
                kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
                m2.j("MM.Mig.RoamMigrationService", "[getCachePath] migrationCache=".concat(strO2), null);
                if (!w6.k(strO2)) {
                    w6.v(strO2);
                }
                i0.f355845l = strO2;
            }
            m2.j("MM.Mig.MigrationGlobalHolder", "[initialize] username=" + i0Var.e() + ", path=" + i0Var.b(), null);
            eo.d0.n("aff_biz");
            com.tencent.wechat.aff.migration.c.f202949a = f0.f355825a;
            com.tencent.wechat.aff.migration.d.f202950a = g0.f355827a;
            com.tencent.wechat.aff.migration.f fVar = com.tencent.wechat.aff.migration.f.f202951b;
            fVar.b(i0Var.e(), i0Var.b());
            if (z16) {
                m2.j("MM.Mig.MigrationGlobalHolder", "[initialize] init backup storage", null);
                i0.f355837d = true;
                ig1.f.f().c();
            }
            c0.f355808a.a();
            gf5.u uVarA = fVar.a();
            gf5.z zVar = uVarA.f244817i[2] ? uVarA.f244813e : new gf5.z();
            kotlin.jvm.internal.o.f(zVar, "getStatusModel(...)");
            i0.f355838e = zVar;
            gf5.x xVar = uVarA.f244817i[3] ? uVarA.f244814f : new gf5.x();
            kotlin.jvm.internal.o.f(xVar, "getProgressModel(...)");
            i0.f355839f = xVar;
            gf5.y yVar = uVarA.f244817i[1] ? uVarA.f244812d : new gf5.y();
            kotlin.jvm.internal.o.f(yVar, "getSceneModel(...)");
            i0.f355840g = yVar;
            g70 g70Var = uVarA.f244817i[5] ? uVarA.f244816h : new g70();
            kotlin.jvm.internal.o.f(g70Var, "getRoamMigInfo(...)");
            i0.f355841h = g70Var;
            i0.f355844k = "";
        }
    }

    public boolean da() {
        int iC = qy1.d.g().c(new RepairerConfigEnableNewMigration());
        Integer num = this.f355942e;
        if (num == null || num.intValue() != iC) {
            m2.j("MM.Mig.RoamMigrationService", "Exp value of clicfg_enable_new_migration is " + iC, null);
            this.f355942e = Integer.valueOf(iC);
        }
        return iC == 1;
    }

    public boolean fa() {
        if (!rg0.j1.b().n()) {
            throw new IllegalArgumentException("[isPomEnable] Invalid user context.".toString());
        }
        int iC = qy1.d.g().c(new RepairerConfigEnablePureOfflineMigration());
        Integer num = this.f355943f;
        if (num == null || num.intValue() != iC) {
            m2.j("MM.Mig.RoamMigrationService", "Exp value of clicfg_enable_pure_offline_migration is " + iC, null);
            this.f355943f = Integer.valueOf(iC);
        }
        return iC == 1;
    }

    public void ga(Context context, com.tencent.mm.protobuf.f connectInfoResp) throws IllegalAccessException {
        String str;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(connectInfoResp, "connectInfoResp");
        aa(true);
        h70 h70VarD = i0.f355834a.d();
        m2.j("MM.Mig.RoamMigrationService", "[notifyWithConnectInfo] status=" + h70VarD, null);
        int iOrdinal = h70VarD.ordinal();
        if (!(iOrdinal == 0 || iOrdinal == 3 || iOrdinal == 6 || iOrdinal == 14 || iOrdinal == 15)) {
            m2.e("MM.Mig.RoamMigrationService", "[notifyWithConnectInfo] Intent denied with status=" + h70VarD, null);
            return;
        }
        if (connectInfoResp instanceof c40) {
            str = "pom";
        } else if (!(connectInfoResp instanceof du)) {
            m2.e("MM.Mig.RoamMigrationService", "[notifyWithConnectInfo] unknown resp type", null);
            return;
        } else {
            if (((du) connectInfoResp).f239410r == 100 && h70VarD != h70.NOTIFY_CODE_UI_WAIT_PC_RESP) {
                m2.e("MM.Mig.RoamMigrationService", "[notifyWithConnectInfo] Migration has cancelled by user", null);
                return;
            }
            str = "legacy";
        }
        HashMap mapH = ph5.c1.h(new oh5.l("action", "startWithConnectInfo"), new oh5.l("type", str), new oh5.l("respBuf", connectInfoResp.toByteArray()));
        tt.c0 c0Var = tt.c0.f366873e;
        aa(true);
        ya(context, c0Var, mapH);
    }

    public void ma(Context context) throws IllegalAccessException {
        kotlin.jvm.internal.o.g(context, "context");
        aa(true);
        h70 h70VarD = i0.f355834a.d();
        m2.j("MM.Mig.RoamMigrationService", "[openHome] status=" + h70VarD, null);
        if (h70VarD == h70.NOTIFY_CODE_NONE) {
            ya(context, tt.c0.f366874f, null);
        } else {
            ya(context, tt.c0.f366873e, null);
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        String strK = rg0.j1.b().k();
        i0 i0Var = i0.f355834a;
        kotlin.jvm.internal.o.d(strK);
        if (i0Var.g(strK)) {
            m2.j("MM.Mig.RoamMigrationService", "[MigrationService.onAccountInitialized] Nothing to do.", null);
            return;
        }
        if (i0Var.f()) {
            m2.e("MM.Mig.RoamMigrationService", "[onAccountInitialized] Error: preUsername=" + i0Var.e() + ", currentUsername=" + strK, null);
            i0Var.j(Integer.MAX_VALUE);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        m2.j("MM.Mig.RoamMigrationService", "[onAccountReleased] Uninitialize all if necessary.", null);
        i0.f355834a.j(Integer.MAX_VALUE);
    }

    public void sa(Context context) throws IllegalAccessException {
        kotlin.jvm.internal.o.g(context, "context");
        aa(false);
        m2.j("MM.Mig.RoamMigrationService", "[openHome] status=" + i0.f355834a.d(), null);
        ya(context, tt.c0.f366875g, null);
    }

    public final void ya(Context context, tt.c0 c0Var, Map map) throws IllegalAccessException {
        r1 r1Var = new r1(this, c0Var, map, context, null);
        b0 b0Var = c0.f355809b;
        if (b0Var == null || kotlinx.coroutines.l.d(b0Var, b0Var.f355803e, null, r1Var, 2, null) == null) {
            int i16 = uk.b.f373543a;
            m2.e("MM.Mig.MigrationCoroutineScope", "[launchUI] Scope must be initialized", null);
            throw new IllegalAccessException();
        }
    }
}

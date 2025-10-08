package com.tencent.mm.plugin.backup.roambackup;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.roamlite.CreateRoamLitePkgUI;
import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nt0.n8;
import org.json.JSONException;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes7.dex */
public final class o1 extends bv4.w implements tt.x {

    /* renamed from: g */
    public boolean f87248g;

    /* renamed from: h */
    public bd0.p1 f87249h;

    /* renamed from: d */
    public final String f87245d = "MicroMsg.RoamBackupFeatureService";

    /* renamed from: e */
    public final ConcurrentHashMap f87246e = new ConcurrentHashMap();

    /* renamed from: f */
    public final oh5.g f87247f = oh5.h.a(v0.f87493d);

    /* renamed from: i */
    public String f87250i = "";

    public static final void aa(o1 o1Var, long j16, boolean z16) {
        Object next;
        o1Var.getClass();
        n1 n1Var = new n1(o1Var, z16, j16);
        q0 q0Var = q0.f87256a;
        com.tencent.wechat.aff.affroam.g gVarK = q0Var.k(j16);
        String str = o1Var.f87245d;
        if (gVarK == null) {
            m2.s(str, "Fail to get package info by pkgId=" + j16 + ", try get all package from cgi.", null);
            Iterator it = q0Var.h(true).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((com.tencent.wechat.aff.affroam.g) next).f202440d == j16) {
                        break;
                    }
                }
            }
            gVarK = (com.tencent.wechat.aff.affroam.g) next;
            if (gVarK == null) {
                m2.e(str, "Package info is not exist, pkgId=" + j16, null);
                n1Var.invoke();
                return;
            }
        }
        jh1.i1 i1Var = jh1.i1.f279987a;
        jh1.j0 j0VarD = i1Var.d(j16);
        if (!j0VarD.e() && !j0VarD.f()) {
            m2.e(str, "[startTaskByPackageId] Fail to start a backup task, because a task is existed, pkgId=" + j16, null);
            n1Var.invoke();
            return;
        }
        if (j0VarD.f()) {
            m2.j(str, "[startTaskByPackageId] Remove previous task. pkgId=" + j16, null);
            i1Var.e(j16, false);
        }
        if (z16 && i1Var.g(gVarK) != jh1.d1.f279930d) {
            m2.e(str, "[startTaskByPackageId] Fail to launch task, pkgId=" + j16, null);
            n1Var.invoke();
            return;
        }
        Intent intent = new Intent(a3.f181960a, (Class<?>) RoamLiteTaskDetailUI.class);
        intent.addFlags(268435456);
        intent.putExtra("packageId", j16);
        intent.putExtra("dummyAsRestore", !z16);
        Context context = a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/RoamBackupFeatureService", "startTaskByPackageId", "(JZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/backup/roambackup/RoamBackupFeatureService", "startTaskByPackageId", "(JZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        WeakReference weakReference = CreateRoamLitePkgUI.f87270t;
        WeakReference weakReference2 = CreateRoamLitePkgUI.f87270t;
        CreateRoamLitePkgUI createRoamLitePkgUI = weakReference2 != null ? (CreateRoamLitePkgUI) weakReference2.get() : null;
        if (createRoamLitePkgUI != null) {
            createRoamLitePkgUI.finish();
        }
    }

    public void Ba(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        i2.f87201a.a();
        if (ya()) {
            Fa(context, null, tt.a0.f366863e);
            return;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        if (jh1.i1.f279987a.b(new j1(h0Var)) <= 0 || h0Var.f292782d == null) {
            Intent intent = new Intent();
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, context.getString(R.string.aa1));
            intent.putExtra("rawUrl", context.getString(R.string.abd, k2.d()));
            intent.putExtra("showShare", false);
            intent.putExtra("neverGetA8Key", true);
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            return;
        }
        Intent intent2 = new Intent(context, (Class<?>) RoamLiteTaskDetailUI.class);
        if (!(context instanceof Activity)) {
            intent2.addFlags(268435456);
        }
        Object obj = h0Var.f292782d;
        kotlin.jvm.internal.o.d(obj);
        intent2.putExtra("packageId", ((jh1.j0) obj).a());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/RoamBackupFeatureService", "openHomePage", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/backup/roambackup/RoamBackupFeatureService", "openHomePage", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void Ca(Context context, Map args) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(args, "args");
        i2.f87201a.b();
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new k1(this, args, context, null), 3, null);
    }

    public void Fa(Context context, Map map, tt.a0 jumpType) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(jumpType, "jumpType");
        m2.j(this.f87245d, "openPageFromHome: args=" + map + " jumpType=" + jumpType, null);
        if (map != null) {
            map.put("jumpType", Integer.valueOf(jumpType.f366868d));
        }
        tt.a0 a0Var = tt.a0.f366863e;
        Ca(context, ph5.c1.i(new oh5.l("home", map)));
    }

    public void Ia(String identity, String deviceId, long j16, di5.l cb6) throws JSONException {
        kotlin.jvm.internal.o.g(identity, "identity");
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        kotlin.jvm.internal.o.g(cb6, "cb");
        if (ya()) {
            if (j16 <= 10000 && identity.length() <= 0) {
            }
            this.f87246e.put(identity, new oh5.l(Long.valueOf(System.currentTimeMillis()), cb6));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("curBindId", identity);
            jSONObject.put("deviceId", deviceId);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            ga("bindId", string);
            rd5.u0 u0Var = rd5.t0.f344539d;
            m1 m1Var = new m1(this, identity);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.t(m1Var, j16, null);
        }
    }

    public void da() {
        iw1.c0 c0Var = iw1.c0.clicfg_roam_enable_downgrade;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (pg.a.f(c0Var, m2.g() <= 1)) {
            m2.j(this.f87245d, "cancelDowngrade", null);
            u.f87310a.d().n(com.tencent.wechat.aff.affroam.m0.kDefault);
        }
    }

    public void fa() {
        iw1.c0 c0Var = iw1.c0.clicfg_roam_enable_downgrade;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (pg.a.f(c0Var, m2.g() <= 1)) {
            m2.j(this.f87245d, "downgrade", null);
            u.f87310a.d().n(com.tencent.wechat.aff.affroam.m0.kShouldDowngrade);
        }
    }

    public void ga(String funcName, String args) {
        kotlin.jvm.internal.o.g(funcName, "funcName");
        kotlin.jvm.internal.o.g(args, "args");
        m2.j(this.f87245d, "[generalNotifyPc] funcName=" + funcName + ", args=" + ah0.v.d0(args, 0, 100), null);
        n8.e().g(new com.tencent.mm.modelsimple.h1("weixin", 23, funcName, args));
    }

    public void ma(String str, String str2) {
        m2.j(this.f87245d, "[handleStatusNotify] params: name=" + str + ", args=" + str2, null);
        if (str == null || str2 == null) {
            return;
        }
        if (nt0.w1.y()) {
            m2.s(this.f87245d, "[handleStatusNotify] Skip notify because currently logged in as exDevice", null);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new d1(str, this, str2));
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        m2.j(this.f87245d, "onAccountInitialized", null);
        if (a3.q()) {
            m2.j(this.f87245d, "cleanWild", null);
            ((rd5.t0) rd5.t0.f344539d).p(g1.f87191d);
        }
        i2 i2Var = i2.f87201a;
        i2Var.a();
        if (ya()) {
            i2Var.b();
        }
        ((gx.a) ((hx.f1) bv4.n0.c(hx.f1.class))).getClass();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        m2.j(this.f87245d, "onAccountReleased", null);
        i2 i2Var = i2.f87201a;
        synchronized (i2Var) {
            if (i2.f87203c) {
                m2.j("MM.RoamBackup.RoamServiceInitializer", "unInitialize roam backup", null);
                if (i2.f87205e.compareAndSet(true, false)) {
                    m2.j("MM.RoamBackup.RoamServiceInitializer", "unregister auto backup trigger listener", null);
                    a3.f181960a.unregisterReceiver(i2.f87206f);
                    ProcessUIStartedStateOwner.INSTANCE.removeLifecycleCallback(i2.f87207g);
                }
                kh1.t tVar = kh1.t.f289494d;
                Context context2 = a3.f181960a;
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                context2.unregisterReceiver(kh1.t.f289497g);
                i2.f87203c = false;
            }
        }
        synchronized (i2Var) {
            if (i2.f87202b) {
                m2.j("MM.RoamBackup.RoamServiceInitializer", "do basic uninit", null);
                i2.f87202b = false;
            }
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        ((com.tencent.mm.feature.performance.adpf.s0) ((c70.f) bv4.n0.c(c70.f.class))).ga(new c70.d() { // from class: com.tencent.mm.plugin.backup.roambackup.RoamBackupFeatureService$onCreate$1
            {
                super("RoamBackup");
            }

            @Override // c70.d
            public void onResume() {
                boolean z16;
                m2.j(this.this$0.f87245d, "could resume", null);
                this.this$0.getClass();
                boolean z17 = false;
                if (a3.q() && (!rg0.j1.a() || dv0.b1.b())) {
                    z17 = true;
                }
                if (z17) {
                    m2.j(this.this$0.f87245d, "skip onResume: NewSyncMgr.needInit", null);
                    return;
                }
                synchronized (i2.f87201a) {
                    z16 = i2.f87202b;
                }
                if (!z16) {
                    m2.j(this.this$0.f87245d, "skip: isInit=false", null);
                    return;
                }
                rd5.u0 u0Var = rd5.t0.f344539d;
                o1 o1Var = this.this$0;
                ((rd5.t0) u0Var).h(new h1(o1Var), o1Var.f87245d);
            }

            @Override // c70.d
            public void onSuspend() {
                boolean z16;
                m2.j(this.this$0.f87245d, "should downgrade", null);
                this.this$0.getClass();
                boolean z17 = false;
                if (a3.q() && (!rg0.j1.a() || dv0.b1.b())) {
                    z17 = true;
                }
                if (z17) {
                    m2.j(this.this$0.f87245d, "skip onSuspend: NewSyncMgr.needInit", null);
                    return;
                }
                synchronized (i2.f87201a) {
                    z16 = i2.f87202b;
                }
                if (!z16) {
                    m2.j(this.this$0.f87245d, "skip: isInit=false", null);
                    return;
                }
                rd5.u0 u0Var = rd5.t0.f344539d;
                o1 o1Var = this.this$0;
                ((rd5.t0) u0Var).h(new i1(o1Var), o1Var.f87245d);
            }
        });
    }

    public boolean sa() {
        if (!ya()) {
            return false;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_unify_roam_enable_load_media, false);
    }

    public boolean ya() {
        return ((Boolean) ((oh5.n) this.f87247f).getValue()).booleanValue();
    }
}

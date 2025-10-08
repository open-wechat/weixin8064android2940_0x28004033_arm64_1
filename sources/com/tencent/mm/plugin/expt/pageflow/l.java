package com.tencent.mm.plugin.expt.pageflow;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import bv4.w;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.AppActiveEvent;
import com.tencent.mm.autogen.mmdata.rpt.MMKVPageFlowStruct;
import com.tencent.mm.autogen.mmdata.rpt.PageFlowDetailStruct;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.storage.y2;
import iw1.d0;
import iw1.m0;
import iw1.n0;
import java.util.HashSet;
import rd5.t0;
import rg0.j1;
import wq4.iw2;

@cv4.b
/* loaded from: classes14.dex */
public class l extends w implements n0, Application.ActivityLifecycleCallbacks {

    /* renamed from: i */
    public static int[] f94269i = {10, 1000, 10000, 100000};

    /* renamed from: m */
    public static boolean f94270m = false;

    /* renamed from: d */
    public boolean f94271d = false;

    /* renamed from: e */
    public boolean f94272e = false;

    /* renamed from: f */
    public String f94273f = "";

    /* renamed from: g */
    public final HashSet f94274g = new HashSet();

    /* renamed from: h */
    public final IListener f94275h;

    public l() {
        final b0 b0Var = b0.f50648d;
        this.f94275h = new IListener<AppActiveEvent>(b0Var) { // from class: com.tencent.mm.plugin.expt.pageflow.MMPageFlowService$2
            {
                this.__eventId = 2123042947;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                AppActiveEvent appActiveEvent = (AppActiveEvent) iEvent;
                if (appActiveEvent == null) {
                    return false;
                }
                m0 m0Var = appActiveEvent.f51323g.f213887a ? m0.MMAppMgr_Activated : m0.MMAppMgr_Deactivated;
                this.f94259d.sa(m0Var.name(), m0Var, hashCode(), System.currentTimeMillis());
                return false;
            }
        };
        if (a3.q()) {
            return;
        }
        f94270m = true;
    }

    public static l da() {
        return (l) bv4.n0.c(l.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void aa() {
        /*
            r20 = this;
            r7 = r20
            boolean r0 = com.tencent.mm.sdk.platformtools.a3.q()
            if (r0 != 0) goto L9
            return
        L9:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r8 = android.os.SystemClock.elapsedRealtime()
            com.tencent.mm.plugin.expt.pageflow.e r0 = com.tencent.mm.plugin.expt.pageflow.e.a()
            com.tencent.mm.sdk.platformtools.r4 r0 = r0.b()
            if (r0 != 0) goto L1b
            r0 = 0
            goto L1f
        L1b:
            java.lang.String[] r0 = r0.b()
        L1f:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            if (r0 == 0) goto L8c
            int r1 = r0.length
            if (r1 <= 0) goto L8c
            int r1 = r0.length
            r2 = 0
        L2b:
            if (r2 >= r1) goto L8c
            r3 = r0[r2]
            java.util.HashSet r4 = r7.f94274g
            boolean r5 = r4.contains(r3)
            if (r5 != 0) goto L7b
            com.tencent.mm.plugin.expt.pageflow.e r5 = com.tencent.mm.plugin.expt.pageflow.e.a()
            com.tencent.mm.sdk.platformtools.r4 r5 = r5.b()
            java.lang.String r6 = ""
            if (r5 != 0) goto L44
            goto L48
        L44:
            java.lang.String r6 = r5.getString(r3, r6)
        L48:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r5 != 0) goto L7b
            com.tencent.mm.autogen.mmdata.rpt.MMKVPageFlowStruct r5 = new com.tencent.mm.autogen.mmdata.rpt.MMKVPageFlowStruct
            r5.<init>(r6)
            long r11 = r5.f55983g
            r13 = 0
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 <= 0) goto L6c
            long r11 = r5.f55982f
            int r5 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r5 <= 0) goto L6c
            com.tencent.mm.autogen.mmdata.rpt.MMKVPageFlowStruct r5 = new com.tencent.mm.autogen.mmdata.rpt.MMKVPageFlowStruct
            r5.<init>(r6)
            r10.add(r5)
            r4.add(r3)
        L6c:
            com.tencent.mm.plugin.expt.pageflow.e r4 = com.tencent.mm.plugin.expt.pageflow.e.a()
            com.tencent.mm.sdk.platformtools.r4 r4 = r4.b()
            if (r4 != 0) goto L77
            goto L89
        L77:
            r4.remove(r3)
            goto L89
        L7b:
            com.tencent.mm.plugin.expt.pageflow.e r4 = com.tencent.mm.plugin.expt.pageflow.e.a()
            com.tencent.mm.sdk.platformtools.r4 r4 = r4.b()
            if (r4 != 0) goto L86
            goto L89
        L86:
            r4.remove(r3)
        L89:
            int r2 = r2 + 1
            goto L2b
        L8c:
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto Lf0
            com.tencent.mm.plugin.expt.pageflow.j r0 = new com.tencent.mm.plugin.expt.pageflow.j
            r0.<init>(r7)
            java.util.Collections.sort(r10, r0)
            java.util.Iterator r11 = r10.iterator()
        L9e:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto Lc2
            java.lang.Object r0 = r11.next()
            com.tencent.mm.autogen.mmdata.rpt.MMKVPageFlowStruct r0 = (com.tencent.mm.autogen.mmdata.rpt.MMKVPageFlowStruct) r0
            java.lang.String r1 = r0.f55980d
            long r2 = r0.f55981e
            int r2 = (int) r2
            iw1.m0 r2 = iw1.m0.a(r2)
            long r3 = r0.f55983g
            int r3 = (int) r3
            long r4 = r0.f55982f
            int r6 = android.os.Process.myPid()
            r0 = r20
            r0.ma(r1, r2, r3, r4, r6)
            goto L9e
        Lc2:
            com.tencent.mm.plugin.report.service.g0 r12 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r13 = 932(0x3a4, double:4.605E-321)
            r15 = 102(0x66, double:5.04E-322)
            int r0 = r10.size()
            long r0 = (long) r0
            r19 = 0
            r17 = r0
            r12.idkeyStat(r13, r15, r17, r19)
            int r0 = r10.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            long r1 = android.os.SystemClock.elapsedRealtime()
            long r1 = r1 - r8
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "MicroMsg.MMPageFlowService"
            java.lang.String r2 = "check mmkv list[%d] cost[%d]"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
        Lf0:
            android.os.SystemClock.elapsedRealtime()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.expt.pageflow.l.aa():void");
    }

    public final String fa() {
        return hashCode() + "";
    }

    public void ga() {
        f94270m = false;
        xx1.b.f(106, null, 0, System.currentTimeMillis());
        xx1.b bVarD = xx1.b.d();
        bVarD.g(8);
        kx1.a.b(8);
        xx1.a aVar = bVarD.f428203a;
        iw2 iw2VarA = aVar.a();
        if (iw2VarA == null) {
            iw2VarA = new iw2();
        }
        iw2VarA.f401924m = true;
        aVar.b(iw2VarA);
        m2.j("MicroMsg.MMPageFlowService", "habbyge-mali, MMPageFlowService: logout\u8865\u507f\u4e0a\u62a5", null);
    }

    public final void ma(String str, m0 m0Var, int i16, long j16, int i17) {
        int iSa;
        if (str.contains("WeChatSplashActivity") || str.contains("FakeSwitchAccountUI")) {
            return;
        }
        int i18 = m0Var.f274781d;
        char c16 = 2;
        if (i18 <= 2) {
            c16 = 0;
        } else if (i18 <= 4) {
            c16 = 1;
        } else if (i18 > 6) {
            c16 = 3;
        }
        m0 m0Var2 = m0.MMActivity_Back2Front;
        if (m0Var == m0Var2) {
            this.f94272e = true;
        }
        m0 m0Var3 = m0.MMActivity_Front2Back;
        if (m0Var == m0Var3) {
            this.f94272e = false;
        }
        PageFlowDetailStruct pageFlowDetailStruct = new PageFlowDetailStruct();
        pageFlowDetailStruct.f56904d = i17;
        pageFlowDetailStruct.f56905e = pageFlowDetailStruct.b("PName", ((vg0.c) j1.p().a()).f381488a, true);
        pageFlowDetailStruct.f56907g = pageFlowDetailStruct.b("Name", str, true);
        int[] iArr = f94269i;
        int i19 = iArr[c16];
        iArr[c16] = i19 + 1;
        pageFlowDetailStruct.f56906f = i19;
        pageFlowDetailStruct.f56908h = m0Var.f274781d;
        pageFlowDetailStruct.f56909i = j16;
        pageFlowDetailStruct.f56912l = i16;
        if (p.f94281a == null) {
            p.f94281a = new p();
        }
        p.f94281a.b(pageFlowDetailStruct);
        fa();
        pageFlowDetailStruct.n();
        if (m0Var == m0Var2 || m0Var == m0Var3) {
            m2.j("MicroMsg.MMPageFlowService", "habbyge-mali, %s frontback-pure-report [%s]", fa(), pageFlowDetailStruct.n());
        }
        if (a3.q()) {
            if (m0Var == m0Var2 || m0Var == m0Var3) {
                boolean z16 = this.f94272e;
                if (f94270m && (iSa = oy1.e.Hb().sa(d0.clicfg_weixin_unread_records_rpt_time, 0)) > 0) {
                    if (x8.i1() - j1.u().d().t(y2.USERINFO_WEIXIN_UNREAD_RECORDS_LAST_RPT_TIME_LONG, 0L) >= iSa) {
                        ((t0) t0.f344539d).A("calc_unread_task");
                        ((t0) t0.f344539d).k(new k(this, j16, z16), 5000L, "calc_unread_task");
                    }
                }
                int i26 = f94269i[3];
                if (TextUtils.isEmpty("page_hell_seq_mmkv_key")) {
                    return;
                }
                gx1.c.b().putInt("page_hell_seq_mmkv_key", i26);
            }
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        f94269i = new int[]{10, 1000, 10000, 100000};
        f94270m = true;
        if (x8.O(sy1.c.b().c(d0.clicfg_weixin_register_mm_app_active_event, "", false), 0) > 0) {
            this.f94275h.alive();
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        f94269i = new int[]{10, 1000, 10000, 100000};
        f94270m = false;
        this.f94275h.dead();
        this.f94271d = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        String className = activity.getComponentName().getClassName();
        if (f94270m && "com.tencent.mm.ui.LauncherUI".equals(className) && this.f94272e) {
            m2.j("MicroMsg.MMPageFlowService", "%s launcher ui ondestroyed but wechat in foreground hashcode[%d]", fa(), Integer.valueOf(activity.hashCode()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        m0 m0Var = m0.MMLifeCall_OnPause;
        if (activity != null) {
            sa(activity.getComponentName().getClassName(), m0Var, activity.hashCode(), System.currentTimeMillis());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        m0 m0Var = m0.MMLifeCall_OnResume;
        if (activity != null) {
            sa(activity.getComponentName().getClassName(), m0Var, activity.hashCode(), System.currentTimeMillis());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    public void sa(String str, m0 m0Var, int i16, long j16) {
        Object[] objArr;
        int iMyPid = Process.myPid();
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        if (a3.q()) {
            objArr = null;
        } else {
            if (i.f94265a == null) {
                i.f94265a = new i();
            }
            m2.j("MicroMsg.MMPageFlowSenderByIPCInvoker", "%s send page flow [%s-%d-%d] [%s]", "" + i.f94265a.hashCode(), str, Integer.valueOf(i16), Long.valueOf(j16), m0Var);
            Bundle bundle = new Bundle();
            bundle.putInt("key_page_flow_type", m0Var.f274781d);
            bundle.putString("key_page_flow_name", str);
            bundle.putInt("key_page_flow_hashcode", i16);
            bundle.putLong("key_page_flow_time_stamp", j16);
            g0.INSTANCE.idkeyStat(932L, 100L, 1L, false);
            String string = bundle.getString("key_page_flow_name");
            int i17 = bundle.getInt("key_page_flow_type");
            int i18 = bundle.getInt("key_page_flow_hashcode", 0);
            long j17 = bundle.getLong("key_page_flow_time_stamp", 0L);
            StringBuilder sb6 = new StringBuilder();
            sb6.append((i18 + "_" + j17).hashCode());
            sb6.append("");
            String string2 = sb6.toString();
            MMKVPageFlowStruct mMKVPageFlowStruct = new MMKVPageFlowStruct();
            mMKVPageFlowStruct.f55983g = (long) i18;
            mMKVPageFlowStruct.f55980d = mMKVPageFlowStruct.b("Name", string, true);
            mMKVPageFlowStruct.f55981e = i17;
            mMKVPageFlowStruct.f55982f = j17;
            e eVarA = e.a();
            String strM = mMKVPageFlowStruct.m();
            r4 r4VarB = eVarA.b();
            if (r4VarB != null) {
                r4VarB.putString(string2, strM);
            }
            objArr = null;
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, g.class, null);
            f94270m = true;
        }
        if (!f94270m) {
            m2.e("MicroMsg.MMPageFlowService", "reportPageFlow: mm-process isAccReady = FALSE", objArr);
            return;
        }
        if (a3.q()) {
            aa();
        }
        ma(str, m0Var, i16, j16, iMyPid);
        SystemClock.elapsedRealtime();
    }
}

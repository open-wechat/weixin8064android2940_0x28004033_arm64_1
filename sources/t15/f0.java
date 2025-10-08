package t15;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import c70.y2;
import com.tencent.mm.R;
import com.tencent.mm.feature.performance.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.matrix.MatrixSettingHeaderPreference;
import com.tencent.tav.coremedia.TimeUtil;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import dh.h2;
import dh.n1;
import dh.t0;
import ie0.a;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import tq4.lf;
import tw4.e1;
import yg.a2;
import yg.d2;
import yg.k1;

/* loaded from: classes11.dex */
public class f0 implements View.OnClickListener {

    /* renamed from: d */
    public long f360256d = 0;

    /* renamed from: e */
    public final /* synthetic */ MatrixSettingHeaderPreference f360257e;

    public f0(MatrixSettingHeaderPreference matrixSettingHeaderPreference) {
        this.f360257e = matrixSettingHeaderPreference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/ui/matrix/MatrixSettingHeaderPreference$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = this.f360256d;
        if (j16 > jCurrentTimeMillis || jCurrentTimeMillis - j16 > 300) {
            this.f360256d = jCurrentTimeMillis;
            a.h(this, "com/tencent/mm/ui/matrix/MatrixSettingHeaderPreference$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        this.f360256d = jCurrentTimeMillis;
        Context context = view.getContext();
        final StringBuilder sb6 = new StringBuilder();
        sb6.append("[ver  ] ");
        sb6.append(String.format(Locale.ENGLISH, "%s %08X", com.tencent.mm.sdk.platformtools.a0.b(context, lf.f366626g, true), Integer.valueOf(lf.f366626g)));
        sb6.append("\n");
        Object[] objArr = new Object[1];
        int i16 = 0;
        objArr[0] = com.tencent.mm.sdk.platformtools.z.f182626k ? "arm64-v8a" : "armeabi-v7a";
        sb6.append(String.format("[eabi ] %s\n", objArr));
        ke3.a aVar = ke3.a.INSTANCE;
        com.tencent.mm.plugin.performance.diagnostic.d dVar = (com.tencent.mm.plugin.performance.diagnostic.d) aVar.a(me3.c.class);
        if (dVar != null && dVar.h().e()) {
            i16 = 1;
        }
        com.tencent.mm.plugin.performance.diagnostic.d dVar2 = (com.tencent.mm.plugin.performance.diagnostic.d) aVar.a(ne3.b.class);
        if (dVar2 != null && dVar2.h().e()) {
            i16 |= 2;
        }
        sb6.append("[diag ] ");
        sb6.append(i16);
        sb6.append("\n");
        wg.a.b(yg.w.class, new t0() { // from class: t15.f0$$a
            @Override // dh.t0
            public final void accept(Object obj) {
                yg.w wVar = (yg.w) obj;
                f0 f0Var = this.f360258a;
                f0Var.getClass();
                StringBuilder sb7 = new StringBuilder(String.valueOf(Process.myPid()));
                MatrixSettingHeaderPreference matrixSettingHeaderPreference = f0Var.f360257e;
                ActivityManager activityManager = (ActivityManager) matrixSettingHeaderPreference.f186180d.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                if (activityManager != null) {
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                        if (runningAppProcessInfo.processName.contains(matrixSettingHeaderPreference.f186180d.getPackageName()) && !sb7.toString().contains(String.valueOf(runningAppProcessInfo.pid))) {
                            sb7.append("|");
                            sb7.append(runningAppProcessInfo.pid);
                        }
                    }
                }
                StringBuilder sb8 = sb6;
                sb8.append("[bat.pids  ] ");
                sb8.append((CharSequence) sb7);
                sb8.append("\n");
                yg.v vVarK = wVar.k(0L);
                sb8.append("[bat.dice  ] ");
                sb8.append(nl.o.c() ? 1 : 0);
                sb8.append("\n");
                sb8.append("[bat.uptime] ");
                sb8.append(vVarK.f436508d.f436542a);
                sb8.append("\n");
                sb8.append("[bat.fg    ] ");
                sb8.append(vVarK.f436509e.f436542a);
                sb8.append("\n");
                sb8.append("[bat.bg    ] ");
                sb8.append(vVarK.f436510f.f436542a);
                sb8.append("\n");
                sb8.append("[bat.fgSrv ] ");
                sb8.append(vVarK.f436511g.f436542a);
                sb8.append("\n");
                List list = wVar.l(0L).f211376b;
                int i17 = 0;
                List listSubList = list.subList(0, Math.min(list.size(), 3));
                while (i17 < listSubList.size()) {
                    h2 h2Var = (h2) listSubList.get(i17);
                    sb8.append("[bat.uiTop");
                    i17++;
                    sb8.append(i17);
                    sb8.append("] ");
                    sb8.append(h2Var.f211369a);
                    sb8.append("/");
                    sb8.append(h2Var.f211370b);
                    sb8.append("\n");
                }
            }
        });
        wg.a.b(d2.class, new t0() { // from class: t15.f0$$b
            @Override // dh.t0
            public final void accept(Object obj) {
                a2 a2VarM = ((d2) obj).m(0L);
                StringBuilder sb7 = sb6;
                sb7.append("[bat.charge] ");
                sb7.append(a2VarM.f436290e.f436542a);
                sb7.append("\n");
                sb7.append("[bat.dim   ] ");
                sb7.append(a2VarM.f436292g.f436542a);
                sb7.append("\n");
            }
        });
        wg.a.b(bh.h.class, new t0() { // from class: t15.f0$$c
            @Override // dh.t0
            public final void accept(Object obj) {
                bh.g gVarK = ((bh.h) obj).k();
                final StringBuilder sb7 = sb6;
                sb7.append("\n");
                f0$$d f0__d = new f0$$d();
                ((com.tencent.mm.feature.performance.q) ((y2) n0.c(y2.class))).getClass();
                long jSa = ((gl0.m) ((sg.l) n0.c(sg.l.class))).sa();
                if (jSa > 0) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.add(14, TimeZone.getDefault().getOffset(calendar.getTimeInMillis()));
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS, Locale.getDefault());
                    Date date = new Date(jSa);
                    sb7.append("[bat.chargeLast] ");
                    sb7.append(simpleDateFormat.format(date));
                    sb7.append("\n");
                    sb7.append("[bat.chargeLast] ");
                    sb7.append((String) f0__d.apply(Long.valueOf(System.currentTimeMillis() - jSa)));
                    sb7.append(" ago\n");
                }
                wg.a.b(k1.class, new t0() { // from class: t15.f0$$e
                    @Override // dh.t0
                    public final void accept(Object obj2) {
                        n1 n1Var = ((k1) obj2).f436425k;
                        StringBuilder sb8 = sb7;
                        sb8.append("[power.prof] ");
                        sb8.append(n1Var != null && n1Var.l());
                        sb8.append("\n");
                        sb8.append("[power.type] ");
                        sb8.append(n1.f211414f);
                        sb8.append("\n");
                    }
                });
                sb7.append("");
                sb7.append("[power.cpu] ");
                sb7.append(gVarK.f15824g.f436542a);
                sb7.append("\n");
                sb7.append("[power.wakelocks] ");
                sb7.append(gVarK.f15826h.f436542a);
                sb7.append("\n");
                sb7.append("[power.mobile] ");
                sb7.append(gVarK.f15828i.f436542a);
                sb7.append("\n");
                sb7.append("[power.wifi] ");
                sb7.append(gVarK.f15830j.f436542a);
                sb7.append("\n");
                sb7.append("[power.blueTooth] ");
                sb7.append(gVarK.f15832k.f436542a);
                sb7.append("\n");
                sb7.append("[power.gps] ");
                sb7.append(gVarK.f15834l.f436542a);
                sb7.append("\n");
                sb7.append("[power.sensors] ");
                sb7.append(gVarK.f15836m.f436542a);
                sb7.append("\n");
                sb7.append("[power.camera] ");
                sb7.append(gVarK.f15838n.f436542a);
                sb7.append("\n");
                sb7.append("[power.flashLight] ");
                sb7.append(gVarK.f15840o.f436542a);
                sb7.append("\n");
                sb7.append("[power.audio] ");
                sb7.append(gVarK.f15842p.f436542a);
                sb7.append("\n");
                sb7.append("[power.video] ");
                sb7.append(gVarK.f15844q.f436542a);
                sb7.append("\n");
                sb7.append("[power.screen] ");
                sb7.append(gVarK.f15846r.f436542a);
                sb7.append("\n");
                sb7.append("[power.systemService] ");
                sb7.append(gVarK.f15848s.f436542a);
                sb7.append("\n");
                sb7.append("[power.idle] ");
                sb7.append(gVarK.f15850t.f436542a);
                sb7.append("\n");
                sb7.append("[power.total] ");
                sb7.append(gVarK.d());
                sb7.append("\n");
                sb7.append("");
                sb7.append("\n");
                sb7.append("[cpuPowerMams] ");
                sb7.append(gVarK.f15852u.f436542a);
                sb7.append("\n");
                sb7.append("[cpuUsrTimeMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15854v.f436542a));
                sb7.append("\n");
                sb7.append("[cpuSysTimeMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15856w.f436542a));
                sb7.append("\n");
                sb7.append("[realTimeMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15858x.f436542a));
                sb7.append("\n");
                sb7.append("[upTimeMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15860y.f436542a));
                sb7.append("\n");
                sb7.append("[offRealTimeMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15862z.f436542a));
                sb7.append("\n");
                sb7.append("[offUpTimeMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.A.f436542a));
                sb7.append("\n");
                sb7.append("[mobilePowerMams] ");
                sb7.append(gVarK.B.f436542a);
                sb7.append("\n");
                sb7.append("[mobileRadioActiveMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.C.f436542a));
                sb7.append("\n");
                sb7.append("[mobileIdleMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.D.f436542a));
                sb7.append("\n");
                sb7.append("[mobileRxMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.E.f436542a));
                sb7.append("\n");
                sb7.append("[mobileTxMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.F.f436542a));
                sb7.append("\n");
                sb7.append("[mobileRxBytes] ");
                sb7.append(Long.valueOf(((Long) gVarK.G.f436542a).longValue() / 1000000));
                sb7.append("\n");
                sb7.append("[mobileTxBytes] ");
                sb7.append(Long.valueOf(((Long) gVarK.H.f436542a).longValue() / 1000000));
                sb7.append("\n");
                sb7.append("[mobileRxPackets] ");
                sb7.append(gVarK.I.f436542a);
                sb7.append("\n");
                sb7.append("[mobileTxPackets] ");
                sb7.append(gVarK.f15814J.f436542a);
                sb7.append("\n");
                sb7.append("[wifiPowerMams] ");
                sb7.append(gVarK.K.f436542a);
                sb7.append("\n");
                sb7.append("[wifiIdleMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.L.f436542a));
                sb7.append("\n");
                sb7.append("[wifiRxMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.M.f436542a));
                sb7.append("\n");
                sb7.append("[wifiTxMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.N.f436542a));
                sb7.append("\n");
                sb7.append("[wifiRunningMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.O.f436542a));
                sb7.append("\n");
                sb7.append("[wifiLockMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.P.f436542a));
                sb7.append("\n");
                sb7.append("[wifiScanMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.Q.f436542a));
                sb7.append("\n");
                sb7.append("[wifiMulticastMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.R.f436542a));
                sb7.append("\n");
                sb7.append("[wifiRxBytes] ");
                sb7.append(Long.valueOf(((Long) gVarK.S.f436542a).longValue() / 1000000));
                sb7.append("\n");
                sb7.append("[wifiTxBytes] ");
                sb7.append(Long.valueOf(((Long) gVarK.T.f436542a).longValue() / 1000000));
                sb7.append("\n");
                sb7.append("[wifiRxPackets] ");
                sb7.append(gVarK.U.f436542a);
                sb7.append("\n");
                sb7.append("[wifiTxPackets] ");
                sb7.append(gVarK.V.f436542a);
                sb7.append("\n");
                sb7.append("[blueToothPowerMams] ");
                sb7.append(gVarK.W.f436542a);
                sb7.append("\n");
                sb7.append("[blueToothIdleMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.X.f436542a));
                sb7.append("\n");
                sb7.append("[blueToothRxMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.Y.f436542a));
                sb7.append("\n");
                sb7.append("[blueToothTxMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.Z.f436542a));
                sb7.append("\n");
                sb7.append("[wakelocksPartialMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15815a0.f436542a));
                sb7.append("\n");
                sb7.append("[wakelocksFullMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15816b0.f436542a));
                sb7.append("\n");
                sb7.append("[wakelocksWindowMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15817c0.f436542a));
                sb7.append("\n");
                sb7.append("[wakelocksDrawMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15819d0.f436542a));
                sb7.append("\n");
                sb7.append("[wakelocksPidSum] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15821e0.f436542a));
                sb7.append("\n");
                sb7.append("[gpsMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15823f0.f436542a));
                sb7.append("\n");
                sb7.append("[sensorsPowerMams] ");
                sb7.append(gVarK.f15825g0.f436542a);
                sb7.append("\n");
                sb7.append("[cameraMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15827h0.f436542a));
                sb7.append("\n");
                sb7.append("[flashLightMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15829i0.f436542a));
                sb7.append("\n");
                sb7.append("[audioMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15831j0.f436542a));
                sb7.append("\n");
                sb7.append("[videoMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15833k0.f436542a));
                sb7.append("\n");
                sb7.append("[jobsMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15835l0.f436542a));
                sb7.append("\n");
                sb7.append("[syncMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15837m0.f436542a));
                sb7.append("\n");
                sb7.append("[fgActMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15839n0.f436542a));
                sb7.append("\n");
                sb7.append("[procTopAppMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15841o0.f436542a));
                sb7.append("\n");
                sb7.append("[procTopSleepMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15843p0.f436542a));
                sb7.append("\n");
                sb7.append("[procFgMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15845q0.f436542a));
                sb7.append("\n");
                sb7.append("[procFgSrvMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15847r0.f436542a));
                sb7.append("\n");
                sb7.append("[procBgMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15849s0.f436542a));
                sb7.append("\n");
                sb7.append("[procCacheMs] ");
                sb7.append((String) f0__d.apply((Long) gVarK.f15851t0.f436542a));
                sb7.append("\n");
                sb7.append("");
            }
        });
        String strFa = ((r4) ((lf3.h) n0.c(lf3.h.class))).fa();
        if (TextUtils.isEmpty(strFa)) {
            strFa = "";
        }
        sb6.append(strFa);
        TextView textView = new TextView(context);
        textView.setText(sb6);
        textView.setGravity(19);
        textView.setTextSize(1, 10.0f);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        textView.setTextColor(this.f360257e.f186180d.getResources().getColor(R.color.FG_0));
        textView.setTypeface(Typeface.MONOSPACE);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.hf);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        textView.setVerticalScrollBarEnabled(true);
        textView.setVerticalFadingEdgeEnabled(true);
        e1.p(context, null, textView, null);
        a.h(this, "com/tencent/mm/ui/matrix/MatrixSettingHeaderPreference$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

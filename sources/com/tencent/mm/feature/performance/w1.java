package com.tencent.mm.feature.performance;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.SparseBooleanArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.battery.stats.MMBatteryStatsActivity;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

@cv4.b
/* loaded from: classes11.dex */
public class w1 extends bv4.w implements c70.a3 {

    /* renamed from: f */
    public static boolean f63807f;

    /* renamed from: g */
    public static fl0.o4 f63808g;

    /* renamed from: d */
    public int f63809d = 0;

    /* renamed from: e */
    public long f63810e = 0;

    public static void ma() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (ol0.b.f320421d.b(true, 0, new di5.l() { // from class: com.tencent.mm.feature.performance.w1$$b
            @Override // di5.l
            public final Object invoke(final Object obj) {
                final long j16 = jCurrentTimeMillis;
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.feature.performance.w1$$h
                    @Override // java.lang.Runnable
                    public final void run() {
                        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "Done. cost " + (System.currentTimeMillis() - j16) + "ms, file:\n" + obj, 1).show();
                    }
                });
                return null;
            }
        })) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new w1$$c());
    }

    public void aa(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MatrixShellService", "not coolassist or monkey env, disable hprof dump cmd.", null);
            return;
        }
        Runtime.getRuntime().gc();
        String stringExtra = intent.getStringExtra("process_suffix");
        if (x8.K0(stringExtra)) {
            if (!com.tencent.mm.sdk.platformtools.a3.q()) {
                return;
            }
        } else if (!stringExtra.startsWith(":")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MatrixShellService", "bad process suffix: %s", stringExtra);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.a3.q() && ":push".equals(stringExtra)) {
            com.tencent.mm.ipcinvoker.d0.d(z9.f182650b, null, y1.class, null);
            return;
        }
        if ((com.tencent.mm.sdk.platformtools.a3.q() && x8.K0(stringExtra)) || com.tencent.mm.app.z.f51272c.endsWith(stringExtra)) {
            ((rd5.t0) rd5.t0.f344539d).a(new w1$$i());
        }
    }

    public void da(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MatrixShellService", "not coolassist or monkey env", null);
            return;
        }
        String stringExtra = intent.getStringExtra("process_suffix");
        if (x8.K0(stringExtra)) {
            if (!com.tencent.mm.sdk.platformtools.a3.q()) {
                return;
            }
        } else if (!stringExtra.startsWith(":")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MatrixShellService", "bad process suffix: %s", stringExtra);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.a3.q() && ":push".equals(stringExtra)) {
            com.tencent.mm.ipcinvoker.d0.d(z9.f182650b, null, z1.class, null);
            return;
        }
        if ((com.tencent.mm.sdk.platformtools.a3.q() && x8.K0(stringExtra)) || com.tencent.mm.app.z.f51272c.endsWith(stringExtra)) {
            ((rd5.t0) rd5.t0.f344539d).p(new w1$$j());
        }
    }

    public void fa(Intent intent) {
        com.tencent.matrix.resource.x xVar;
        com.tencent.matrix.resource.watcher.f fVar;
        if (!pg.d.c() || (xVar = (com.tencent.matrix.resource.x) pg.d.d().a(com.tencent.matrix.resource.x.class)) == null || (fVar = xVar.f34414i) == null) {
            return;
        }
        ji.c cVar = fVar.f34400l;
        if (cVar instanceof ji.f) {
            ((ji.f) cVar).f280114g = true;
        }
    }

    public void ga(Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MatrixShellService", "test flutter engine biz: %s", ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).fa().toString().replace("[", "").replace("]", "").replace(",", "|").replace(" ", ""));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MatrixShellService", "test liteapp engine biz: %s", ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Jb().toString().replace("[", "").replace("]", "").replace(",", "|").replace(" ", ""));
        com.tencent.mm.matrix.monitor.e1 e1Var = com.tencent.mm.matrix.monitor.e1.f64740a;
        ((rd5.t0) rd5.t0.f344539d).p(com.tencent.mm.matrix.monitor.d1.f64737d);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182650b, null, a2.class, null);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        boolean z16;
        super.onCreate(context);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MatrixShellService", "MatrixShellService onCreate", null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!vs4.c.a() || com.tencent.mm.sdk.platformtools.a3.q()) {
            return;
        }
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            z16 = f63807f;
        } else {
            IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, null, x1.class);
            z16 = iPCBoolean != null && iPCBoolean.f64400d;
        }
        if (z16) {
            fa(null);
            u15.o.f368986d.f368965a = true;
            u15.l.f368981h = true;
            u15.i.f368973d.f368965a = true;
            f63807f = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MemoryLimitPublisher", "set mute", null);
            com.tencent.mm.plugin.performance.watchdogs.w.f144339b = true;
            f63807f = true;
        }
    }

    public void sa(final Context context, final int i16) {
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.feature.performance.w1$$a
            @Override // java.lang.Runnable
            public final void run() {
                Context context2;
                View viewInflate;
                int i17;
                int i18;
                boolean z16;
                ah.o oVar;
                WeakReference weakReferenceI;
                int i19 = i16;
                Context context3 = context;
                ah.o oVar2 = ah.o.f3238l;
                boolean z17 = false;
                if (oVar2.f3243e != null) {
                    oVar2.b();
                }
                if (i19 <= 0) {
                    return;
                }
                if ((context3 instanceof Activity) || (weakReferenceI = com.tencent.mm.app.x.INSTANCE.i()) == null || (context2 = (Activity) weakReferenceI.get()) == null) {
                    context2 = context3;
                }
                if (!Settings.canDrawOverlays(context2)) {
                    if (vs4.c.a() || v9.f182560b) {
                        co.a.makeText(context2, "Floating permission needed!", 1).show();
                    }
                    if (!(context2 instanceof Activity) || Settings.canDrawOverlays(context2)) {
                        return;
                    }
                    Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context2.getPackageName()));
                    if (context2 instanceof Activity) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(3);
                        arrayList.add(intent);
                        Collections.reverse(arrayList);
                        ie0.a.k((Activity) context2, arrayList.toArray(), "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator", "requestPermission", "(Landroid/content/Context;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                        return;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    Context context4 = context2;
                    ie0.a.d(context4, arrayList2.toArray(), "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator", "requestPermission", "(Landroid/content/Context;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context2.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(context4, "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator", "requestPermission", "(Landroid/content/Context;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return;
                }
                if (Settings.canDrawOverlays(context2)) {
                    try {
                        viewInflate = LayoutInflater.from(context2).inflate(R.layout.bdh, (ViewGroup) null);
                        oVar2.f3243e = viewInflate;
                    } catch (Exception e16) {
                        vi.j.f("Matrix.TopThreadIndicator", "Create float view failed:" + e16.getMessage(), new Object[0]);
                    }
                    if (viewInflate == null) {
                        vi.j.f("Matrix.TopThreadIndicator", "Can not load indicator view!", new Object[0]);
                        z16 = false;
                    } else {
                        int iHashCode = viewInflate.hashCode();
                        WindowManager windowManager = (WindowManager) context2.getApplicationContext().getSystemService("window");
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        if (windowManager.getDefaultDisplay() != null) {
                            windowManager.getDefaultDisplay().getMetrics(oVar2.f3239a);
                            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                        }
                        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                        if (Build.VERSION.SDK_INT >= 26) {
                            layoutParams.type = 2038;
                        } else {
                            layoutParams.type = 2002;
                        }
                        layoutParams.flags = 40;
                        layoutParams.gravity = 8388659;
                        layoutParams.y = 0;
                        int i26 = -2;
                        layoutParams.width = -2;
                        layoutParams.height = -2;
                        layoutParams.format = -2;
                        windowManager.addView(oVar2.f3243e, layoutParams);
                        TextView textView = (TextView) oVar2.f3243e.findViewById(R.id.om0);
                        textView.setText(String.valueOf(oVar2.f3242d.f225778a));
                        ((TextView) oVar2.f3243e.findViewById(R.id.op7)).setText((CharSequence) oVar2.f3242d.f225779b);
                        CheckBox checkBox = (CheckBox) oVar2.f3243e.findViewById(R.id.bsw);
                        boolean z18 = context2.getSharedPreferences("Matrix_TopThreadIndicator", 0).getBoolean("show-power", false);
                        oVar2.f3246h = z18;
                        checkBox.setChecked(z18);
                        LinearLayout linearLayout = (LinearLayout) oVar2.f3243e.findViewById(R.id.hwq);
                        int i27 = 0;
                        while (true) {
                            i18 = -1;
                            if (i27 >= 9) {
                                break;
                            }
                            View viewInflate2 = LayoutInflater.from(linearLayout.getContext()).inflate(R.layout.av0, linearLayout, z17);
                            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, i26);
                            layoutParams2.topMargin = (int) TypedValue.applyDimension(1, 5.0f, linearLayout.getContext().getResources().getDisplayMetrics());
                            ArrayList arrayList3 = new ArrayList();
                            ThreadLocal threadLocal2 = je0.c.f279565a;
                            arrayList3.add(8);
                            Collections.reverse(arrayList3);
                            ie0.a.d(viewInflate2, arrayList3.toArray(), "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator", "show", "(Landroid/content/Context;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewInflate2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                            ie0.a.f(viewInflate2, "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator", "show", "(Landroid/content/Context;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            linearLayout.addView(viewInflate2, layoutParams2);
                            i27++;
                            z17 = false;
                            i26 = -2;
                        }
                        LinearLayout linearLayout2 = (LinearLayout) oVar2.f3243e.findViewById(R.id.hwn);
                        int i28 = 0;
                        for (i17 = 9; i28 < i17; i17 = 9) {
                            View viewInflate3 = LayoutInflater.from(linearLayout2.getContext()).inflate(R.layout.avv, (ViewGroup) linearLayout2, false);
                            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(i18, -2);
                            layoutParams3.topMargin = (int) TypedValue.applyDimension(1, 5.0f, linearLayout2.getContext().getResources().getDisplayMetrics());
                            ArrayList arrayList4 = new ArrayList();
                            ThreadLocal threadLocal3 = je0.c.f279565a;
                            arrayList4.add(8);
                            Collections.reverse(arrayList4);
                            ie0.a.d(viewInflate3, arrayList4.toArray(), "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator", "show", "(Landroid/content/Context;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewInflate3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                            ie0.a.f(viewInflate3, "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator", "show", "(Landroid/content/Context;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            linearLayout2.addView(viewInflate3, layoutParams3);
                            i28++;
                            i18 = -1;
                        }
                        LinearLayout linearLayout3 = (LinearLayout) oVar2.f3243e.findViewById(R.id.hwp);
                        for (int i29 = 0; i29 < 29; i29++) {
                            View viewInflate4 = LayoutInflater.from(linearLayout3.getContext()).inflate(R.layout.amx, (ViewGroup) linearLayout3, false);
                            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                            layoutParams4.topMargin = (int) TypedValue.applyDimension(1, 5.0f, linearLayout3.getContext().getResources().getDisplayMetrics());
                            ArrayList arrayList5 = new ArrayList();
                            ThreadLocal threadLocal4 = je0.c.f279565a;
                            arrayList5.add(8);
                            Collections.reverse(arrayList5);
                            ie0.a.d(viewInflate4, arrayList5.toArray(), "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator", "show", "(Landroid/content/Context;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewInflate4.setVisibility(((Integer) arrayList5.get(0)).intValue());
                            ie0.a.f(viewInflate4, "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator", "show", "(Landroid/content/Context;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            linearLayout3.addView(viewInflate4, layoutParams4);
                        }
                        oVar2.f3243e.setOnTouchListener(new ah.d(oVar2, layoutParams, windowManager, iHashCode));
                        ah.h hVar = new ah.h(oVar2, textView);
                        oVar2.f3243e.findViewById(R.id.hxs).setOnClickListener(hVar);
                        oVar2.f3243e.findViewById(R.id.hwe).setOnClickListener(hVar);
                        oVar2.f3243e.findViewById(R.id.hmp).setOnClickListener(hVar);
                        oVar2.f3243e.findViewById(R.id.oo4).setOnClickListener(hVar);
                        oVar2.f3243e.findViewById(R.id.hw0).setOnClickListener(hVar);
                        oVar2.f3243e.setOnClickListener(hVar);
                        z16 = true;
                    }
                } else {
                    z16 = false;
                }
                if (z16) {
                    final Context applicationContext = context2.getApplicationContext();
                    synchronized (v15.c.class) {
                        oVar = ah.o.f3238l;
                        dh.t0 t0Var = oVar.f3248j;
                        if (!(t0Var instanceof v15.c)) {
                            wg.u uVarE = nh.d.e();
                            if (uVarE != null) {
                                xg.f0 f0Var = uVarE.f391888h;
                                oVar.f3244f = f0Var;
                                oVar.f3247i = f0Var.f423264d.A;
                            }
                            oVar.f3248j = new v15.c(t0Var);
                            oVar.f3249k = new Runnable() { // from class: com.tencent.mm.feature.performance.w1$$e
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Context context5 = applicationContext;
                                    boolean z19 = true;
                                    if (!qy1.d.g().j("clicfg_battery_stats_ui", "1", false, true).equals("1") && !vs4.c.a() && !v9.f182561c) {
                                        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                                        z19 = false;
                                    }
                                    if (z19) {
                                        Intent intent2 = new Intent(context5, (Class<?>) MMBatteryStatsActivity.class);
                                        intent2.addFlags(268435456);
                                        ArrayList arrayList6 = new ArrayList();
                                        arrayList6.add(intent2);
                                        Collections.reverse(arrayList6);
                                        ie0.a.d(context5, arrayList6.toArray(), "com/tencent/mm/feature/performance/MatrixShellService", "lambda$showTopThreadIndicator$1", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                        context5.startActivity((Intent) arrayList6.get(0));
                                        ie0.a.f(context5, "com/tencent/mm/feature/performance/MatrixShellService", "lambda$showTopThreadIndicator$1", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                    }
                                }
                            };
                        }
                    }
                    View view = oVar.f3243e;
                    if (view == null) {
                        vi.j.f("Matrix.TopThreadIndicator", "Call #prepare first to show the indicator", new Object[0]);
                        return;
                    }
                    SparseBooleanArray sparseBooleanArray = oVar.f3241c;
                    if (sparseBooleanArray.get(view.hashCode(), false)) {
                        vi.j.f("Matrix.TopThreadIndicator", "Already started!", new Object[0]);
                        return;
                    }
                    int iHashCode2 = oVar.f3243e.hashCode();
                    sparseBooleanArray.clear();
                    sparseBooleanArray.put(iHashCode2, true);
                    wg.a.b(zg.c.class, new ah.k(oVar, i19, iHashCode2));
                }
            }
        });
    }
}

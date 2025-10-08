package com.tencent.mm.plugin.clean.ui.fileindexui;

import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.os.storage.StorageManager;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanNewUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import com.tencent.wcdb.support.CancellationSignal;
import ho1.f0;
import ho1.k0;
import ho1.l0;
import ho1.o;
import ie0.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;
import je0.c;
import ko1.s5;
import ko1.t5;
import ko1.w5;
import nt0.n8;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import rg0.a2;
import rg0.j1;
import rj.v;

@a2
/* loaded from: classes10.dex */
public class CleanNewUI extends MMActivity {
    public static long Q;
    public static final String R = "https://" + w9.a(R.string.fyt) + "/cgi-bin/readtemplate?t=w_safe&qqpimenter=shoushen";
    public View A;
    public View B;
    public View C;
    public View D;
    public View E;
    public CancellationSignal F;
    public int H;
    public k0 I;

    /* renamed from: J, reason: collision with root package name */
    public f0 f90377J;
    public JSONObject P;

    /* renamed from: e, reason: collision with root package name */
    public int f90378e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f90379f;

    /* renamed from: m, reason: collision with root package name */
    public View f90383m;

    /* renamed from: n, reason: collision with root package name */
    public View f90384n;

    /* renamed from: o, reason: collision with root package name */
    public View f90385o;

    /* renamed from: p, reason: collision with root package name */
    public View f90386p;

    /* renamed from: q, reason: collision with root package name */
    public View f90387q;

    /* renamed from: r, reason: collision with root package name */
    public View f90388r;

    /* renamed from: s, reason: collision with root package name */
    public View f90389s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f90390t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f90391u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f90392v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f90393w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f90394x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f90395y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f90396z;

    /* renamed from: g, reason: collision with root package name */
    public long f90380g = -1;

    /* renamed from: h, reason: collision with root package name */
    public boolean f90381h = true;

    /* renamed from: i, reason: collision with root package name */
    public AtomicBoolean f90382i = null;
    public final w5 G = new w5(this, null);
    public final o K = new o() { // from class: ko1.q5$$c
        @Override // ho1.o
        public final void l4(final boolean z16, final boolean z17, final long j16, long j17) {
            final long[] jArr;
            final CleanNewUI cleanNewUI = this.f292386d;
            ho1.k0 k0Var = cleanNewUI.I;
            synchronized (k0Var) {
                jArr = new long[]{k0Var.f263676c, k0Var.f263677d, k0Var.f263683j + k0Var.f263684k, k0Var.f263678e};
            }
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: ko1.q5$$e
                @Override // java.lang.Runnable
                public final void run() {
                    String str = CleanNewUI.R;
                    CleanNewUI cleanNewUI2 = cleanNewUI;
                    if (cleanNewUI2.isDestroyed()) {
                        return;
                    }
                    StringBuilder sb6 = new StringBuilder("Clean cache progress: isDone: ");
                    boolean z18 = z16;
                    sb6.append(z18);
                    sb6.append(", isCancelled: ");
                    boolean z19 = z17;
                    sb6.append(z19);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanNewUI", sb6.toString(), null);
                    cleanNewUI2.f90381h = z18;
                    cleanNewUI2.f90380g = j16;
                    if (z18) {
                        cleanNewUI2.f90382i = new AtomicBoolean(true);
                    } else if (z19) {
                        cleanNewUI2.f90382i = new AtomicBoolean(false);
                    }
                    w5 w5Var = cleanNewUI2.G;
                    if (w5Var.f292530d >= w5Var.f292531e.length) {
                        long[] jArr2 = jArr;
                        cleanNewUI2.R6(jArr2[0]);
                        cleanNewUI2.N6(jArr2[1], jArr2[2]);
                        cleanNewUI2.P6(jArr2[3]);
                    }
                }
            });
        }
    };
    public String L = "com.tencent.qqpimsecure";
    public String M = "00B1208638DE0FCD3E920886D658DAF6";
    public String N = "11206657";

    public final boolean K6() throws JSONException {
        String str = (String) n8.b().q().m(y2.USERINFO_CLEANUI_QQMGRINFO_STRING, "");
        if (x8.K0(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.P = jSONObject;
            this.L = jSONObject.getString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
            this.P.get("md5");
            this.N = this.P.getString("launcherID");
            this.M = this.P.getString("signature");
            this.P.get("url");
            this.P.getLong("size");
            return true;
        } catch (JSONException e16) {
            m2.n("MicroMsg.CleanNewUI", e16, "", new Object[0]);
            return false;
        }
    }

    public final String L6() {
        String str = (String) this.B.getTag();
        if (str != null) {
            return str;
        }
        String str2 = v.a(j1.b().h()) + "+" + System.currentTimeMillis();
        this.B.setTag(str2);
        return str2;
    }

    public final void M6() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        CancellationSignal cancellationSignal = new CancellationSignal();
        this.F = cancellationSignal;
        s5 s5Var = new s5(this, 200L, 50);
        ((t0) t0.f344539d).B(s5Var);
        io1.v.d(this.I, new t5(this, s5Var, jCurrentTimeMillis), cancellationSignal, this.f90379f);
        if (Build.VERSION.SDK_INT >= 26) {
            ((t0) t0.f344539d).a(new Runnable() { // from class: ko1.q5$$a
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException, IOException {
                    long[] jArr;
                    String str = CleanNewUI.R;
                    CleanNewUI cleanNewUI = this.f292384d;
                    cleanNewUI.getClass();
                    long jNanoTime = System.nanoTime();
                    try {
                        StorageStats storageStatsQueryStatsForPackage = ((StorageStatsManager) cleanNewUI.getSystemService(StorageStatsManager.class)).queryStatsForPackage(StorageManager.UUID_DEFAULT, cleanNewUI.getPackageName(), Process.myUserHandle());
                        jArr = new long[]{storageStatsQueryStatsForPackage.getAppBytes(), storageStatsQueryStatsForPackage.getDataBytes(), storageStatsQueryStatsForPackage.getCacheBytes()};
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CleanNewUI", e16, "Cannot get storage stats from system.", new Object[0]);
                        jArr = null;
                    }
                    if (jArr == null) {
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanNewUI", "[StorageStatsManager] app: %d, data: %d, cache: %d, timeCost: %d ns", Long.valueOf(jArr[0]), Long.valueOf(jArr[1]), Long.valueOf(jArr[2]), Long.valueOf(System.nanoTime() - jNanoTime));
                }
            });
        }
    }

    public final void N6(long j16, long j17) {
        m2.j("MicroMsg.CleanNewUI", "updateCacheRoot: " + j16 + ", original: " + j17 + ", lastCleanDone: " + this.f90381h, null);
        this.G.a(1);
        View view = this.f90383m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateCacheRoot", "(JJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateCacheRoot", "(JJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        long j18 = j16 + j17;
        this.f90392v.setText(l0.b(j18));
        if (j17 > 0) {
            this.f90393w.setVisibility(0);
            this.f90393w.setText(getString(R.string.n7e, l0.b(j17)));
        } else {
            this.f90393w.setVisibility(8);
        }
        this.B.setEnabled(j18 > 0);
        if (this.f90381h) {
            View view2 = this.B;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateCacheRoot", "(JJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateCacheRoot", "(JJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.C;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(4);
            Collections.reverse(arrayList3);
            a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateCacheRoot", "(JJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(view3, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateCacheRoot", "(JJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view4 = this.B;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(4);
        Collections.reverse(arrayList4);
        a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateCacheRoot", "(JJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        a.f(view4, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateCacheRoot", "(JJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.C;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateCacheRoot", "(JJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        a.f(view5, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateCacheRoot", "(JJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O6(long r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 588
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.clean.ui.fileindexui.CleanNewUI.O6(long):void");
    }

    public final void P6(long j16) {
        m2.j("MicroMsg.CleanNewUI", "updateMsgRoot: " + j16, null);
        this.G.a(2);
        View view = this.f90384n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateMsgRoot", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateMsgRoot", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f90391u.setText(l0.b(j16));
        View view2 = this.A;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateMsgRoot", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateMsgRoot", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void Q6(long j16) {
        m2.j("MicroMsg.CleanNewUI", "updateOtherAccRoot: " + j16, null);
        View view = this.f90385o;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateOtherAccRoot", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateOtherAccRoot", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f90394x.setText(l0.b(j16));
        this.D.setEnabled(j16 > 0);
        View view2 = this.D;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateOtherAccRoot", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateOtherAccRoot", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void R6(long j16) {
        m2.j("MicroMsg.CleanNewUI", "updateWeChatRoot: " + j16, null);
        long[] jArrD = l0.d();
        this.G.a(0);
        this.f90390t.setText(l0.b(j16));
        View view = this.f90388r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateWeChatRoot", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateWeChatRoot", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f90389s;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateWeChatRoot", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanNewUI", "updateWeChatRoot", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i16 = (int) (displayMetrics.density * 4.0f);
        int measuredWidth = this.f90387q.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = displayMetrics.widthPixels - ((int) (displayMetrics.density * 48.0f));
        }
        m2.j("MicroMsg.CleanNewUI", ">>> totalWidth: " + measuredWidth, null);
        ViewGroup.LayoutParams layoutParams = this.f90388r.getLayoutParams();
        long j17 = (long) measuredWidth;
        layoutParams.width = Math.max(i16, (int) ((j17 * j16) / jArrD[1]));
        this.f90388r.setLayoutParams(layoutParams);
        long j18 = (jArrD[1] - jArrD[0]) - j16;
        ViewGroup.LayoutParams layoutParams2 = this.f90389s.getLayoutParams();
        layoutParams2.width = Math.max(i16, (int) ((j17 * j18) / jArrD[1]));
        this.f90389s.setLayoutParams(layoutParams2);
        int i17 = (int) ((j16 * 100) / jArrD[1]);
        if (i17 <= 0) {
            this.f90396z.setText(R.string.b8c);
            return;
        }
        this.f90396z.setText(getString(R.string.b8b, i17 + "%"));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44737yw;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        long j16;
        long j17;
        k0 k0Var = this.I;
        if (i16 == 1 && i17 == -1 && intent != null) {
            long[] longArrayExtra = intent.getLongArrayExtra("tagsResult");
            if (longArrayExtra != null && longArrayExtra.length == 21) {
                synchronized (k0Var) {
                    System.arraycopy(longArrayExtra, 0, k0Var.f263685l, 0, longArrayExtra.length);
                    long j18 = 0;
                    for (long j19 : longArrayExtra) {
                        j18 += j19;
                    }
                    long j26 = k0Var.f263677d - j18;
                    long jMax = Long.max(0L, k0Var.f263676c - j26);
                    long jMax2 = Long.max(0L, k0Var.f263677d - j26);
                    k0Var.f263676c = jMax;
                    k0Var.f263677d = jMax2;
                }
            }
        } else if (i16 == 2 && i17 == -1 && intent != null) {
            long longExtra = intent.getLongExtra("tds", 0L);
            if (longExtra > 0) {
                synchronized (k0Var) {
                    j16 = k0Var.f263676c - longExtra;
                    k0Var.f263676c = j16;
                    j17 = k0Var.f263678e - longExtra;
                    k0Var.f263678e = j17;
                }
                m2.j("MicroMsg.CleanNewUI", "Update data, total: %d, account: %d", Long.valueOf(j16), Long.valueOf(j17));
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0086  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r18) {
        /*
            Method dump skipped, instructions count: 1035
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.clean.ui.fileindexui.CleanNewUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        CancellationSignal cancellationSignal = this.F;
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
            this.F = null;
        }
        this.f90377J.ma(this.K);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        this.f90377J.ma(this.K);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws JSONException {
        long j16;
        long j17;
        long j18;
        long j19;
        long j26;
        long j27;
        super.onResume();
        this.f90377J.ya(this.H, this.K);
        w5 w5Var = this.G;
        if (w5Var.f292530d >= w5Var.f292531e.length) {
            k0 k0Var = this.I;
            if (k0Var.f263688o == null) {
                M6();
                return;
            }
            synchronized (k0Var) {
                j16 = k0Var.f263676c;
                j17 = k0Var.f263678e;
                j18 = k0Var.f263677d;
                j19 = k0Var.f263683j + k0Var.f263684k;
                j26 = k0Var.f263681h;
                j27 = k0Var.f263679f;
            }
            if (l0.e(j26, k0Var.f263674a)) {
                j27 += j26;
            }
            R6(j16);
            N6(j18, j19);
            P6(j17);
            Q6(j27);
            O6(-1L);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        m2.j("MicroMsg.CleanNewUI", "onStop: lastCleanDoneOrCancelled=" + this.f90382i, null);
        AtomicBoolean atomicBoolean = this.f90382i;
        if (atomicBoolean == null || !atomicBoolean.get()) {
            return;
        }
        m2.j("MicroMsg.CleanNewUI", "update sLastExitTimeMs for cachingInterval cfg", null);
        Q = System.currentTimeMillis();
    }
}

package com.tencent.mm.pluginsdk.ui.tools;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

@tw4.a(7)
/* loaded from: classes6.dex */
public class AppChooserUI extends MMActivity {

    /* renamed from: y0, reason: collision with root package name */
    public static final /* synthetic */ int f180896y0 = 0;
    public int A;
    public com.tencent.mm.pluginsdk.ui.otherway.v B;
    public final com.tencent.mm.pluginsdk.ui.otherway.v C;
    public final ArrayList D;
    public final ArrayList E;
    public boolean F;
    public String G;
    public String H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f180897J;
    public boolean K;
    public boolean L;
    public boolean M;
    public long N;
    public e0 P;
    public d0 Q;
    public final AdapterView.OnItemClickListener R;
    public final DialogInterface.OnClickListener S;
    public final View.OnClickListener T;
    public final DialogInterface.OnClickListener U;
    public final c75.x V;
    public final View.OnClickListener W;
    public final com.tencent.mm.ui.widget.dialog.e2 X;
    public final com.tencent.mm.ui.widget.dialog.e2 Y;
    public final DialogInterface.OnDismissListener Z;

    /* renamed from: e, reason: collision with root package name */
    public PackageManager f180898e;

    /* renamed from: f, reason: collision with root package name */
    public a0 f180899f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.v1 f180900g;

    /* renamed from: h, reason: collision with root package name */
    public WxRecyclerView f180901h;

    /* renamed from: i, reason: collision with root package name */
    public WxRecyclerAdapter f180902i;

    /* renamed from: m, reason: collision with root package name */
    public final com.tencent.mm.pluginsdk.ui.otherway.v f180903m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.v1 f180904n;

    /* renamed from: o, reason: collision with root package name */
    public WxRecyclerView f180905o;

    /* renamed from: p, reason: collision with root package name */
    public WxRecyclerAdapter f180906p;

    /* renamed from: p0, reason: collision with root package name */
    public final com.tencent.mm.plugin.downloader.model.g1 f180907p0;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.ui.otherway.v f180908q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.ui.otherway.v f180909r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f180910s;

    /* renamed from: t, reason: collision with root package name */
    public Intent f180911t;

    /* renamed from: u, reason: collision with root package name */
    public int f180912u;

    /* renamed from: v, reason: collision with root package name */
    public String f180913v;

    /* renamed from: w, reason: collision with root package name */
    public Bundle f180914w;

    /* renamed from: x, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.model.k3 f180915x;

    /* renamed from: x0, reason: collision with root package name */
    public final List f180916x0;

    /* renamed from: y, reason: collision with root package name */
    public ArrayList f180917y;

    /* renamed from: z, reason: collision with root package name */
    public int f180918z;

    public AppChooserUI() {
        com.tencent.mm.pluginsdk.ui.otherway.v vVar = new com.tencent.mm.pluginsdk.ui.otherway.v();
        this.f180903m = vVar;
        this.f180908q = vVar;
        this.f180909r = vVar;
        this.f180910s = true;
        this.f180911t = null;
        this.f180913v = null;
        this.f180914w = null;
        this.f180915x = null;
        this.f180917y = null;
        this.f180918z = 0;
        this.A = 0;
        this.B = null;
        this.C = new com.tencent.mm.pluginsdk.ui.otherway.v();
        this.D = new ArrayList();
        this.E = new ArrayList();
        this.F = false;
        this.H = null;
        this.K = false;
        this.L = false;
        this.M = false;
        this.P = e0.UNINSTALL;
        this.R = new m(this);
        this.S = new n(this);
        this.T = new o(this);
        this.U = new p(this);
        this.V = new q(this);
        this.W = new r(this);
        this.X = new s(this);
        this.Y = new t(this);
        this.Z = new u(this);
        this.f180907p0 = new g(this);
        this.f180916x0 = Arrays.asList(1, 2, 8, 7);
    }

    public static int L6(int i16, String str, int i17) {
        return str != null ? i16 + i17 + str.hashCode() : i16 + i17;
    }

    public final boolean K6() {
        this.N = ((Long) rg0.j1.u().d().l(L6(274560, this.H, this.f180912u), 0L)).longValue();
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        FileDownloadTaskInfo fileDownloadTaskInfoP = com.tencent.mm.plugin.downloader.model.r0.i().p(this.N);
        if (3 != fileDownloadTaskInfoP.f91602f || !com.tencent.mm.vfs.w6.k(fileDownloadTaskInfoP.f91603g)) {
            return false;
        }
        P6(e0.DOWNLOADED);
        a0 a0Var = this.f180899f;
        if (a0Var != null) {
            a0Var.notifyDataSetChanged();
        }
        WxRecyclerAdapter wxRecyclerAdapter = this.f180902i;
        if (wxRecyclerAdapter == null) {
            return true;
        }
        wxRecyclerAdapter.notifyDataSetChanged();
        return true;
    }

    public final ArrayList M6(Intent intent, boolean z16, ArrayList arrayList) {
        boolean z17;
        ArrayList arrayList2 = new ArrayList();
        List<ResolveInfo> listQueryIntentActivities = this.f180898e.queryIntentActivities(intent, 65536);
        bs.u uVarB = this.f180915x.b();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(uVarB.f17569c)) {
            this.f180913v = uVarB.f17569c;
        } else if (uVarB.f17568b > 0) {
            this.f180913v = getResources().getString(uVarB.f17568b);
        }
        int i16 = uVarB.f17567a;
        com.tencent.mm.pluginsdk.ui.otherway.v vVar = this.C;
        if (i16 > 0) {
            vVar.f180593f = getResources().getDrawable(uVarB.f17567a);
        }
        if (uVarB.f17570d > 0) {
            vVar.f180592e = getResources().getString(uVarB.f17570d);
        } else {
            vVar.f180592e = uVarB.f17571e;
        }
        vVar.f180595h = true;
        boolean z18 = this.K;
        vVar.f180596i = z18;
        if (z18) {
            vVar.f180598n = true;
        }
        if (this.L) {
            vVar.f180597m = true;
        }
        if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0) {
            z17 = false;
        } else {
            int size = listQueryIntentActivities.size();
            z17 = false;
            for (int i17 = 0; i17 < size; i17++) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppChooserUI", "cpan name:%s", listQueryIntentActivities.get(i17).activityInfo.name);
                ResolveInfo resolveInfo = listQueryIntentActivities.get(i17);
                if (resolveInfo != null) {
                    String str = resolveInfo.activityInfo.packageName;
                    if (arrayList == null || arrayList.isEmpty() || arrayList.contains(str)) {
                        if (this.f180915x.h(str)) {
                            vVar.f180591d = resolveInfo;
                            vVar.f180598n = true;
                            if ((!z16 && this.K) || !z16) {
                                arrayList2.add(0, vVar);
                                z17 = true;
                            }
                        } else {
                            com.tencent.mm.pluginsdk.ui.otherway.v vVar2 = new com.tencent.mm.pluginsdk.ui.otherway.v(resolveInfo, this.f180915x.a(getContext(), resolveInfo), false, true, false);
                            arrayList2.add(vVar2);
                            if (this.f180915x.h(vVar2.f180591d.activityInfo.packageName)) {
                                z17 = true;
                            }
                        }
                    }
                }
            }
        }
        if (z16 && !z17) {
            if (this.f180912u != 0 || this.H == null) {
                arrayList2.add(0, vVar);
            } else {
                arrayList2.add(0, vVar);
                if (this.L) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11168, 2, Integer.valueOf(this.f180918z));
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11168, 1, Integer.valueOf(this.f180918z));
                }
            }
        }
        int i18 = this.f180918z;
        if ((i18 == 4 || i18 == 8) && vVar.f180591d == null) {
            vVar.f180591d = new ResolveInfo();
            vVar.f180591d.activityInfo = new ActivityInfo();
            vVar.f180591d.activityInfo.packageName = "com.tencent.mtt";
        }
        HashSet hashSet = new HashSet();
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ResolveInfo resolveInfo2 = ((com.tencent.mm.pluginsdk.ui.otherway.v) arrayList2.get(size2)).f180591d;
            if (resolveInfo2 != null) {
                String str2 = resolveInfo2.activityInfo.packageName;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str2) && !hashSet.add(str2)) {
                    arrayList2.remove(size2);
                }
            }
        }
        return arrayList2;
    }

    public final boolean N6() {
        com.tencent.mm.sdk.platformtools.x8.P0(this);
        return this.M && this.I < this.f180897J && !com.tencent.mm.sdk.platformtools.x8.P0(this) && com.tencent.mm.sdk.platformtools.a0.f181947b != 1;
    }

    public final void O6(int i16, String str, boolean z16) {
        Intent intent = new Intent();
        intent.putExtra("selectpkg", str);
        intent.putExtra("isalways", z16);
        intent.putExtra("transferback", this.f180914w);
        setResult(i16, intent);
        finish();
    }

    public void P6(e0 e0Var) {
        if (Q6()) {
            this.P = e0Var;
            return;
        }
        a0 a0Var = this.f180899f;
        if (a0Var != null) {
            a0Var.f181058e = e0Var;
        }
    }

    public final boolean Q6() {
        return this.f180916x0.contains(Integer.valueOf(this.f180918z));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        O6(0, null, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0115  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r17) {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.tools.AppChooserUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        com.tencent.mm.plugin.downloader.model.r0.i().s(this.f180907p0);
        d0 d0Var = this.Q;
        if (d0Var != null) {
            d0Var.f181116b.dismiss();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        Intent intent;
        super.onResume();
        boolean z16 = this.L;
        com.tencent.mm.pluginsdk.ui.otherway.v vVar = this.C;
        if (z16 && (intent = this.f180911t) != null && this.f180915x.i(this, intent)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppChooserUI", "user installed lasted recommend app", null);
            this.L = false;
            vVar.f180597m = false;
        }
        this.K = this.f180915x.g(getContext());
        ArrayList arrayList = this.D;
        arrayList.clear();
        arrayList.addAll(M6(this.f180911t, N6(), this.f180917y));
        ArrayList arrayList2 = this.E;
        arrayList2.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.pluginsdk.ui.otherway.v vVar2 = (com.tencent.mm.pluginsdk.ui.otherway.v) it.next();
            if (vVar2.f180596i) {
                arrayList2.add(vVar2);
            }
        }
        d0 d0Var = this.Q;
        if (d0Var != null && this.K && this.B == null && !this.F) {
            this.B = vVar;
            d0Var.a(true);
        }
        a0 a0Var = this.f180899f;
        if (a0Var != null) {
            a0Var.f181057d = arrayList;
            a0Var.notifyDataSetChanged();
        }
        WxRecyclerAdapter wxRecyclerAdapter = this.f180902i;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
        }
    }
}

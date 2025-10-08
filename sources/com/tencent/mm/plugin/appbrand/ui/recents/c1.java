package com.tencent.mm.plugin.appbrand.ui.recents;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WAMainFrameEnterHistoryListExposeStruct;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.plugin.appbrand.appusage.n6;
import com.tencent.mm.plugin.appbrand.appusage.o2;
import com.tencent.mm.plugin.appbrand.keylogger.KeyStepAnalyserActivity;
import com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandLauncherDesktopReporter;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI;
import com.tencent.mm.plugin.appbrand.ui.AppBrandProfileUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import h21.f5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import tw4.t4;

/* loaded from: classes8.dex */
public final class c1 extends h3 implements View.OnCreateContextMenuListener, t4, View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final View f84816d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f84817e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f84818f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f84819g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f84820h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f84821i;

    /* renamed from: m, reason: collision with root package name */
    public final View f84822m;

    /* renamed from: n, reason: collision with root package name */
    public final ImageView f84823n;

    /* renamed from: o, reason: collision with root package name */
    public final WeImageView f84824o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84825p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(AppBrandLauncherRecentsList appBrandLauncherRecentsList, View view) {
        super(view);
        this.f84825p = appBrandLauncherRecentsList;
        this.f84816d = view.findViewById(R.id.d0v);
        this.f84817e = (TextView) view.findViewById(R.id.l5_);
        this.f84818f = (TextView) view.findViewById(R.id.mgb);
        this.f84819g = (TextView) view.findViewById(R.id.nx7);
        this.f84820h = (TextView) view.findViewById(R.id.cjl);
        this.f84821i = (ImageView) view.findViewById(R.id.h5n);
        this.f84822m = view.findViewById(R.id.f43302ng4);
        this.f84823n = (ImageView) view.findViewById(R.id.oim);
        this.f84824o = (WeImageView) view.findViewById(R.id.f43042mg5);
        view.setOnClickListener(this);
        new w0(this, this.itemView.getContext()).j(this.itemView, this, this);
    }

    public AppBrandRecentTaskInfo h() {
        try {
            AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84825p;
            return (AppBrandRecentTaskInfo) appBrandLauncherRecentsList.f84787y.v(appBrandLauncherRecentsList.f84784w.f1(this));
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrandLauncherRecentsList", e16, "getAppInfo", new Object[0]);
            return null;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        o2 o2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentsItem", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandRecentTaskInfo appBrandRecentTaskInfoH = h();
        if (appBrandRecentTaskInfoH == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentsItem", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84825p;
        if (appBrandLauncherRecentsList.getActivity() == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentsItem", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = 1001;
        appBrandStatObject.f82714g = "" + (ud.r.c(appBrandRecentTaskInfoH.D, 6) ? 1 : 0) + ":" + (ud.r.a(appBrandRecentTaskInfoH.F, 6) ? 1 : 0);
        int i16 = appBrandLauncherRecentsList.f84144e;
        if (i16 == 10) {
            appBrandStatObject.f82711d = 11;
        } else if (i16 == 11) {
            appBrandStatObject.f82711d = 12;
        } else if (i16 == 13) {
            appBrandStatObject.f82711d = 13;
        }
        int iF1 = appBrandLauncherRecentsList.f84784w.f1(this);
        c2 c2Var = appBrandLauncherRecentsList.C;
        WAMainFrameEnterHistoryListExposeStruct wAMainFrameEnterHistoryListExposeStruct = c2Var.f84829d;
        String str = appBrandRecentTaskInfoH.f71955e;
        if (wAMainFrameEnterHistoryListExposeStruct != null) {
            wAMainFrameEnterHistoryListExposeStruct.f59049f = 2L;
            wAMainFrameEnterHistoryListExposeStruct.f59050g = iF1;
            str = str;
            wAMainFrameEnterHistoryListExposeStruct.f59051h = wAMainFrameEnterHistoryListExposeStruct.b("ClickAppid", str, true);
            WAMainFrameEnterHistoryListExposeStruct wAMainFrameEnterHistoryListExposeStruct2 = c2Var.f84829d;
            wAMainFrameEnterHistoryListExposeStruct2.f59052i = wAMainFrameEnterHistoryListExposeStruct2.b("ClickAppidName", appBrandRecentTaskInfoH.f71958h, true);
            c2Var.f84829d.f59053j = appBrandRecentTaskInfoH.B ? 1L : 0L;
        }
        AppBrandLauncherDesktopReporter appBrandLauncherDesktopReporterA = com.tencent.mm.plugin.appbrand.report.k0.f82815d.a(appBrandLauncherRecentsList.getActivity());
        int iF12 = appBrandLauncherRecentsList.f84784w.f1(this);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[7];
        objArr[0] = 6;
        objArr[1] = "";
        objArr[2] = "";
        objArr[3] = Integer.valueOf(iF12);
        if (str == null) {
            str = "";
        }
        objArr[4] = str;
        objArr[5] = "";
        objArr[6] = Long.valueOf(appBrandLauncherDesktopReporterA.f82696d);
        g0Var.c(19468, objArr);
        AppBrandLaunchProxyUI.V6(appBrandLauncherRecentsList.getActivity(), appBrandRecentTaskInfoH.f71948w, appBrandRecentTaskInfoH.f71955e, null, appBrandRecentTaskInfoH.A, -1, appBrandStatObject, null, null);
        if (appBrandLauncherRecentsList.getActivity() != null && (appBrandLauncherRecentsList.getActivity() instanceof AppBrandLauncherUI) && (o2Var = ((AppBrandLauncherUI) appBrandLauncherRecentsList.getActivity()).f84140i) != null) {
            o2Var.f72127a[7] = "1";
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentsItem", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        AppBrandRecentTaskInfo appBrandRecentTaskInfoH = h();
        if (appBrandRecentTaskInfoH == null) {
            return;
        }
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84825p;
        if (appBrandLauncherRecentsList.f84772i) {
            if (appBrandRecentTaskInfoH.B) {
                contextMenu.add(0, 1, 0, this.itemView.getContext().getString(R.string.f46304s1));
            } else {
                if (!appBrandLauncherRecentsList.P || appBrandLauncherRecentsList.Q == 1) {
                    contextMenu.add(0, 1, 0, this.itemView.getContext().getString(R.string.f46300rx));
                }
            }
        }
        contextMenu.add(0, 2, 0, this.itemView.getContext().getString(R.string.f46162nd));
        if (tb1.a.a()) {
            contextMenu.add(0, 3, 0, this.itemView.getContext().getString(R.string.f48192g70));
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            contextMenu.add(0, 4, 0, a3.f181960a.getString(R.string.f46306s3));
            contextMenu.add(0, 5, 0, "\u534a\u5c4f & \u666e\u901a\u80f6\u56ca\u6a21\u5f0f\u542f\u52a8\u5c0f\u7a0b\u5e8f (\u6d4b\u8bd5)");
        }
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str;
        ArrayList arrayList;
        AppBrandRecentTaskInfo appBrandRecentTaskInfoH = h();
        if (appBrandRecentTaskInfoH == null || menuItem == null || this.f84825p.getActivity() == null) {
            return;
        }
        int i17 = this.f84825p.getActivity().getIntent().getIntExtra("extra_get_usage_reason", 3) != 9 ? 1 : 7;
        if (i17 == 7) {
            str = com.tencent.mm.plugin.appbrand.report.v0.f83322b;
        } else {
            if (TextUtils.isEmpty(this.f84825p.N)) {
                this.f84825p.N = com.tencent.mm.plugin.appbrand.report.v0.a();
            }
            str = this.f84825p.N;
        }
        if (1 == menuItem.getItemId()) {
            AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84825p;
            if (!appBrandLauncherRecentsList.f84773m) {
                o1 o1Var = appBrandLauncherRecentsList.f84788z;
                synchronized (o1Var) {
                    arrayList = o1Var.f84905d;
                }
                int size = arrayList.size();
                AppBrandLauncherRecentsList appBrandLauncherRecentsList2 = this.f84825p;
                if (size >= appBrandLauncherRecentsList2.f84771h && !appBrandRecentTaskInfoH.B) {
                    if (appBrandLauncherRecentsList2.getActivity() != null) {
                        tw4.e1.D(this.f84825p.getActivity(), this.f84825p.getResources().getString(R.string.f46076ky, Integer.valueOf(this.f84825p.f84771h)), "", this.f84825p.getResources().getString(R.string.f46478x1), false, null);
                        return;
                    }
                    return;
                }
            }
            this.f84825p.A.post(new a1(this, appBrandRecentTaskInfoH, i17, str));
            this.f84825p.I.f84800u = true;
            return;
        }
        if (2 == menuItem.getItemId()) {
            if (appBrandRecentTaskInfoH.B) {
                AppBrandLauncherRecentsList appBrandLauncherRecentsList3 = this.f84825p;
                if (!appBrandLauncherRecentsList3.f84773m) {
                    appBrandLauncherRecentsList3.A.post(new b1(this, appBrandRecentTaskInfoH, i17, str));
                }
            }
            AppBrandLauncherRecentsList appBrandLauncherRecentsList4 = this.f84825p;
            appBrandLauncherRecentsList4.f84788z.remove(appBrandLauncherRecentsList4.f84784w.f1(this));
            AppBrandLauncherRecentsList appBrandLauncherRecentsList5 = this.f84825p;
            appBrandLauncherRecentsList5.I.f84800u = true;
            appBrandLauncherRecentsList5.T.f84920a.I.f84799t = true;
            appBrandLauncherRecentsList5.f84787y.notifyItemRemoved(appBrandLauncherRecentsList5.f84784w.f1(this));
            AppBrandLauncherRecentsList.X(this.f84825p);
            n6.a(appBrandRecentTaskInfoH.f71948w, appBrandRecentTaskInfoH.f71955e, appBrandRecentTaskInfoH.A, null);
        }
        if (3 == menuItem.getItemId()) {
            String str2 = appBrandRecentTaskInfoH.f71951z == 4 ? "game" : "mp";
            String[] strArr = {appBrandRecentTaskInfoH.f71955e, appBrandRecentTaskInfoH.f71954d};
            Map map = com.tencent.mm.plugin.appbrand.keylogger.b0.f79260a;
            StringBuilder sb6 = new StringBuilder();
            for (int i18 = 0; i18 < 2; i18++) {
                sb6.append(strArr[i18]);
                if (i18 != 1) {
                    sb6.append("|");
                }
            }
            sb6.append(".*");
            Pattern patternCompile = Pattern.compile(sb6.toString());
            Context context = a3.f181960a;
            Intent intent = new Intent();
            intent.setClass(context, KeyStepAnalyserActivity.class);
            intent.addFlags(268435456);
            intent.putExtra("process", KSProcessWeAppLaunch.class);
            intent.putExtra("category", str2);
            intent.putExtra("session_id_prefix", patternCompile);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyser", "analyse", "(Ljava/lang/Class;Ljava/lang/String;Ljava/util/regex/Pattern;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyser", "analyse", "(Ljava/lang/Class;Ljava/lang/String;Ljava/util/regex/Pattern;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (4 == menuItem.getItemId()) {
            Context context2 = this.f84825p.getContext();
            String str3 = appBrandRecentTaskInfoH.f71948w;
            f5 f5Var = new f5();
            f5Var.f258179a = appBrandRecentTaskInfoH.f71955e;
            f5Var.f258188j = 3;
            AppBrandProfileUI.M6(context2, str3, 3, "", true, f5Var.a(), null, null);
            return;
        }
        if (5 == menuItem.getItemId()) {
            j11.w0 w0Var = new j11.w0();
            w0Var.f275950a = appBrandRecentTaskInfoH.f71954d;
            w0Var.f275952b = appBrandRecentTaskInfoH.f71955e;
            w0Var.f275954c = appBrandRecentTaskInfoH.f71956f;
            com.tencent.mm.plugin.appbrand.config.k kVar = new com.tencent.mm.plugin.appbrand.config.k();
            kVar.f73119v = true;
            kVar.G = false;
            kVar.f73108k = h21.a2.f258100d;
            kVar.f73104g = true;
            kVar.K = h21.c2.f258131d;
            kVar.f73098a = true;
            kVar.f73097J = true;
            kVar.C = true;
            kVar.H = true;
            kVar.E = false;
            kVar.f73110m = false;
            kVar.f73123z = false;
            kVar.B = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36520d1);
            kVar.f73099b = oj.n(0.75f);
            kVar.f73113p = h21.f2.f258169d;
            kVar.f73109l = true;
            kVar.I = false;
            w0Var.G = kVar.a();
            w0Var.f275967k = 1001;
            ((oc) ((b5) bv4.n0.c(b5.class))).Ia(this.f84825p.getActivity(), w0Var);
        }
    }
}

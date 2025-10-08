package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.matrix.util.MemInfo;
import com.tencent.mm.R;
import com.tencent.xweb.WebView;
import com.tencent.xwebsdk.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes9.dex */
public class r5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public long f151956d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsAboutMMHeaderPreference f151957e;

    public r5(SettingsAboutMMHeaderPreference settingsAboutMMHeaderPreference) {
        this.f151957e = settingsAboutMMHeaderPreference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsAboutMMHeaderPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = this.f151956d;
        if (j16 > jCurrentTimeMillis || jCurrentTimeMillis - j16 > 300) {
            this.f151956d = jCurrentTimeMillis;
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutMMHeaderPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        this.f151956d = jCurrentTimeMillis;
        Context context = this.f151957e.f186180d;
        StringBuilder sb6 = new StringBuilder();
        int i16 = tq4.lf.f366626g;
        sb6.append(String.format("[ver  ] %s %08X\n", com.tencent.mm.sdk.platformtools.a0.b(context, i16, true), Integer.valueOf(i16)));
        sb6.append(com.tencent.mm.sdk.platformtools.z.a());
        sb6.append(String.format("[storage] %s|%s\n", vj0.b.f0(), Integer.valueOf(com.tencent.mm.sdcard_migrate.h.a(vj0.b.c()) ? 1 : 0)));
        sb6.append(String.format("[cid  ] %d\n", Integer.valueOf(com.tencent.mm.sdk.platformtools.a0.f181947b)));
        sb6.append(String.format("[target.ver] %d\n", Integer.valueOf(com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationInfo().targetSdkVersion)));
        sb6.append(String.format("[s.ver] %d\n", Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(0))));
        sb6.append(String.format("[t.ver] %d\n", Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(6))));
        Integer numValueOf = Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(1));
        ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).getClass();
        com.tencent.xweb.f1 f1Var = WebView.f204177m;
        sb6.append(String.format("[l.ver] %d %s\n", numValueOf, com.tencent.xweb.f1.WV_KIND_PINUS));
        sb6.append(String.format("[w.ver] %d\n", Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(3))));
        sb6.append(String.format("[box.ver] %d\n", Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(2))));
        sb6.append(String.format("[pardus.ver] %d\n", Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(5))));
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).getClass();
        sb6.append(String.format("[ts.ver] %d\n", Long.valueOf(p64.i.a().o())));
        sb6.append(String.format("[r.ver] %s\n", com.tencent.mm.sdk.platformtools.z.f182637v));
        this.f151957e.getClass();
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).getClass();
        byte[] bArr = com.tencent.mm.plugin.expansions.i0.f94206a;
        sb6.append(String.format("[exp.ver] %s\n", "disabled"));
        sb6.append(String.format("[app.usrid] %s\n", Integer.valueOf(com.tencent.mm.sdk.platformtools.g7.b())));
        sb6.append(String.format("[app.usrinfo] %s\n", com.tencent.mm.sdk.platformtools.g7.c(com.tencent.mm.sdk.platformtools.a3.f181960a)));
        sb6.append(String.format("[app.profile] %s\n", com.tencent.mm.sdk.platformtools.g7.a(com.tencent.mm.sdk.platformtools.a3.f181960a)));
        sb6.append(String.format("[app.source] %s\n", wi.e.e(com.tencent.mm.sdk.platformtools.a3.f181960a)));
        sb6.append(String.format("[application] %s\n", this.f151957e.f186180d.getPackageName()));
        sb6.append(String.format("[brand] %d %s\n", Integer.valueOf(com.tencent.mm.sdk.platformtools.q9.f182457a), com.tencent.mm.sdk.platformtools.d9.f182035a));
        sb6.append(String.format("[xweb] %s %s %s\n", Integer.valueOf(BuildConfig.SDK_VERSION_CODE), Integer.valueOf(com.tencent.xweb.z2.f(com.tencent.mm.sdk.platformtools.a3.f181960a)), Integer.valueOf(com.tencent.xweb.z2.i().ordinal())));
        if (com.tencent.mm.sdk.platformtools.v9.f182561c) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((ArrayList) zg.c.n(view.getContext())).iterator();
            while (it.hasNext()) {
                String strH = yh.i.h((String) ((f4.d) it.next()).f225779b);
                if (strH.length() > 10) {
                    strH = strH.substring(strH.length() - 10);
                }
                arrayList2.add(strH);
            }
            sb6.append(String.format("[proc] %s\n", ym5.l.h(arrayList2, " ")));
        }
        String strFa = ((com.tencent.mm.feature.performance.r4) ((lf3.h) bv4.n0.c(lf3.h.class))).fa();
        if (TextUtils.isEmpty(strFa)) {
            strFa = "";
        }
        sb6.append(strFa);
        TextView textView = new TextView(context);
        textView.setText(sb6);
        textView.setGravity(19);
        textView.setTextSize(1, 10.0f);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        textView.setTextColor(this.f151957e.f186180d.getResources().getColor(R.color.FG_0));
        textView.setTypeface(Typeface.MONOSPACE);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.f36677hf);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        tw4.e1.p(context, null, textView, null);
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        rd5.u0 u0Var = rd5.t0.f344539d;
        Callable callable = new Callable() { // from class: com.tencent.mm.plugin.setting.ui.setting.r5$$a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                long j17 = jCurrentTimeMillis2;
                s5 s5Var = s5.f152000a;
                try {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutMMHeaderReporter", "do report: time = " + j17, null);
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).getClass();
                    g0Var.c(28255, Long.valueOf(j17), com.tencent.mm.sdk.platformtools.z.f182616a, com.tencent.mm.sdk.platformtools.z.f182620e, Integer.valueOf(BuildConfig.SDK_VERSION_CODE), Integer.valueOf(XWalkEnvironment.d()), yh.l0.b(s5Var.a(MemInfo.f34508p.a())), Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(0)), Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(6)), Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(1)), Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(3)), Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(2)), Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(5)), Long.valueOf(p64.i.a().o()));
                } catch (Throwable th6) {
                    vi.j.d("MicroMsg.SettingsAboutMMHeaderReporter", th6, "", new Object[0]);
                }
                return s5Var;
            }
        };
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.u(callable, 0L, "SettingsAboutHeader");
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutMMHeaderPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package mr2;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.View;
import bd4.c1;
import bd4.z0;
import bv4.n0;
import com.tencent.mm.plugin.voip.model.i2;
import com.tencent.mm.plugin.voip.ui.VideoActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.pigeon.flutter_voip.VoIPFlutterApi;
import io.flutter.embedding.android.PatchedFlutterActivityController;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineCache;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.l0;
import ph5.x0;
import sr2.b0;

/* loaded from: classes12.dex */
public final class c extends PatchedFlutterActivityController {

    /* renamed from: f */
    public static final /* synthetic */ int f306322f = 0;

    /* renamed from: d */
    public boolean f306323d;

    /* renamed from: e */
    public a f306324e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(VideoActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // io.flutter.embedding.android.FlutterActivityAndFragmentDelegate.Host
    public boolean attachToEngineAutomatically() {
        return true;
    }

    @Override // io.flutter.embedding.android.PatchedFlutterActivityController, io.flutter.embedding.android.FlutterActivityAndFragmentDelegate.Host, io.flutter.embedding.android.FlutterEngineConfigurator
    public void configureFlutterEngine(FlutterEngine flutterEngine) {
        kotlin.jvm.internal.o.g(flutterEngine, "flutterEngine");
    }

    @Override // io.flutter.embedding.android.PatchedFlutterActivityController, zc4.a
    public void dealContentView(View view) {
    }

    @Override // io.flutter.embedding.android.PatchedFlutterActivityController, zc4.a
    public void finish() {
        this.vActivity.L6();
    }

    @Override // io.flutter.embedding.android.PatchedFlutterActivityController, io.flutter.embedding.android.FlutterActivityAndFragmentDelegate.Host
    public String getCachedEngineId() {
        String cachedEngineId = super.getCachedEngineId();
        if (cachedEngineId == null || FlutterEngineCache.getInstance().get(cachedEngineId) == null) {
            this.f306323d = false;
            return null;
        }
        this.f306323d = true;
        return cachedEngineId;
    }

    @Override // io.flutter.embedding.android.PatchedFlutterActivityController, zc4.a
    public int getForceOrientation() {
        return 1;
    }

    @Override // io.flutter.embedding.android.PatchedFlutterActivityController, zc4.a
    public int getLayoutId() {
        return -1;
    }

    @Override // io.flutter.embedding.android.PatchedFlutterActivityController, zc4.a
    public void importUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
    }

    @Override // io.flutter.embedding.android.PatchedFlutterActivityController, zc4.a
    public boolean onBackPressed() {
        i2 i2VarFa = yc4.v.fa();
        if (i2VarFa == null || i2VarFa.f166575b == null) {
            return true;
        }
        b0 b0Var = b0.f358301d;
        VoIPFlutterApi voIPFlutterApi = b0.f358302e;
        if (voIPFlutterApi == null) {
            return true;
        }
        voIPFlutterApi.onMinimized(sr2.l.f358328d);
        return true;
    }

    @Override // io.flutter.embedding.android.PatchedFlutterActivityController, zc4.a
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        setupConfiguration(newConfig);
        m2.j("MicroMsg.CachedFlutterActivity", "onConfigurationChanged: " + newConfig, null);
    }

    @Override // io.flutter.embedding.android.PatchedFlutterActivityController, zc4.a
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String cachedEngineId = super.getCachedEngineId();
        m2.j("MicroMsg.CachedFlutterActivity", "onCreate: cachedEngineId=" + cachedEngineId, null);
        if (cachedEngineId == null) {
            if (((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_flutter_voip_finish_if_invalid_intent, true)) {
                m2.s("MicroMsg.CachedFlutterActivity", "finish activity because null cachedEngineId", null);
                this.vActivity.L6();
                return;
            }
        }
        if (cachedEngineId != null && FlutterEngineCache.getInstance().get(cachedEngineId) == null) {
            m2.e("MicroMsg.CachedFlutterActivity", "launch with cached engine id " + cachedEngineId + ", but it has been destroyed", null);
            this.vActivity.L6();
            return;
        }
        i2 i2VarFa = yc4.v.fa();
        if (i2VarFa != null) {
            c1 c1Var = i2VarFa.f166597x;
            c1Var.getClass();
            z0.c(c1Var, false, false, false, 7, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0051  */
    @Override // io.flutter.embedding.android.PatchedFlutterActivityController, zc4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onKeyDown(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.o.g(r6, r0)
            mr2.a r6 = r4.f306324e
            r0 = 0
            if (r6 == 0) goto L5f
            qr2.k r6 = (qr2.k) r6
            qr2.t r6 = r6.f339341a
            rr2.m r6 = r6.f339363m
            if (r6 == 0) goto L5f
            r1 = 25
            java.lang.Class<jt.s0> r2 = jt.s0.class
            r3 = 1
            if (r5 != r1) goto L33
            com.tencent.mm.plugin.voip.model.i2 r1 = yc4.v.fa()
            boolean r1 = r1.x()
            if (r1 != 0) goto L51
            boolean r1 = r6.f166336r
            if (r1 == 0) goto L51
            bv4.m r5 = bv4.n0.c(r2)
            jt.s0 r5 = (jt.s0) r5
            jk.g r5 = (jk.g) r5
            r5.sb()
            goto L5e
        L33:
            r1 = 24
            if (r5 != r1) goto L51
            boolean r1 = r6.f166336r
            if (r1 == 0) goto L51
            com.tencent.mm.plugin.voip.model.i2 r1 = yc4.v.fa()
            boolean r1 = r1.x()
            if (r1 != 0) goto L51
            bv4.m r5 = bv4.n0.c(r2)
            jt.s0 r5 = (jt.s0) r5
            jk.g r5 = (jk.g) r5
            r5.vb()
            goto L5e
        L51:
            vn.e r1 = vn.v1.f384934b
            int r1 = r1.f384773f
            if (r1 != r3) goto L5f
            r1 = 700(0x2bc, float:9.81E-43)
            if (r5 != r1) goto L5f
            r6.G0()
        L5e:
            r0 = r3
        L5f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: mr2.c.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // io.flutter.embedding.android.PatchedFlutterActivityController, zc4.a
    public void onResume() {
        super.onResume();
    }

    @Override // io.flutter.embedding.android.PatchedFlutterActivityController, zc4.a
    public void onSwipeBackFinish() {
        yc4.a aVar;
        i2 i2VarFa = yc4.v.fa();
        if (i2VarFa == null || (aVar = i2VarFa.f166575b) == null) {
            return;
        }
        rr2.m mVar = (rr2.m) aVar;
        b0 b0Var = b0.f358301d;
        VoIPFlutterApi voIPFlutterApi = b0.f358302e;
        if (voIPFlutterApi != null) {
            voIPFlutterApi.onMinimized(sr2.l.f358328d);
        }
        mVar.m0(17);
    }

    @Override // io.flutter.embedding.android.PatchedFlutterActivityController, zc4.a
    public View provideCustomActivityContentView() {
        return null;
    }

    @Override // io.flutter.embedding.android.PatchedFlutterActivityController
    public void setupConfiguration(Configuration configuration) {
        kotlin.jvm.internal.o.g(configuration, "configuration");
        configuration.uiMode = oj.C() ? 32 : 16;
        configuration.fontScale = is4.a.q(a3.f181960a);
        String strD = k2.d();
        if (!(strD == null || strD.length() == 0)) {
            kotlin.jvm.internal.o.d(strD);
            List listA0 = wk5.n0.a0(strD, new char[]{'_'}, false, 0, 6, null);
            Locale locale = new Locale((String) listA0.get(0), listA0.size() > 1 ? (String) listA0.get(1) : "", "");
            LocaleList locales = configuration.getLocales();
            kotlin.jvm.internal.o.f(locales, "getLocales(...)");
            ji5.k kVarL = ji5.p.l(0, locales.size());
            ArrayList arrayList = new ArrayList(ph5.d0.q(kVarL, 10));
            Iterator it = kVarL.iterator();
            while (((ji5.j) it).hasNext()) {
                arrayList.add(locales.get(((x0) it).b()));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                Object next = it5.next();
                Locale locale2 = (Locale) next;
                if ((kotlin.jvm.internal.o.b(locale2.getLanguage(), locale.getLanguage()) || kotlin.jvm.internal.o.b(locale2.getCountry(), locale.getCountry())) ? false : true) {
                    arrayList2.add(next);
                }
            }
            Locale[] localeArr = (Locale[]) arrayList2.toArray(new Locale[0]);
            l0 l0Var = new l0(2);
            l0Var.a(locale);
            l0Var.b(localeArr);
            configuration.setLocales(new LocaleList((Locale[]) l0Var.d(new Locale[l0Var.c()])));
        }
        this.vActivity.getResources().getDisplayMetrics().setTo(a3.f181964e.getDisplayMetrics());
    }

    @Override // io.flutter.embedding.android.PatchedFlutterActivityController, io.flutter.embedding.android.FlutterActivityAndFragmentDelegate.Host
    public boolean shouldDestroyEngineWithHost() {
        String cachedEngineId = super.getCachedEngineId();
        if (!this.f306323d) {
            return true;
        }
        if (cachedEngineId == null || FlutterEngineCache.getInstance().get(cachedEngineId) != null) {
            return super.shouldDestroyEngineWithHost();
        }
        return false;
    }
}

package at0;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import bv4.n0;
import com.tencent.mm.mj_template.report.MaasPageFinderReporter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.mj_template.HostPageLaunch;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.PluginRegistry;
import iw1.f0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ls0.g5;
import org.json.JSONException;

/* loaded from: classes12.dex */
public final class r implements FlutterPlugin, HostPageLaunch, ActivityAware {

    /* renamed from: d, reason: collision with root package name */
    public final fs0.e f9086d;

    /* renamed from: e, reason: collision with root package name */
    public final ps0.i f9087e;

    /* renamed from: f, reason: collision with root package name */
    public Activity f9088f;

    /* renamed from: g, reason: collision with root package name */
    public PluginRegistry.ActivityResultListener f9089g;

    /* renamed from: h, reason: collision with root package name */
    public MaasPageFinderReporter f9090h;

    /* renamed from: i, reason: collision with root package name */
    public final x0 f9091i;

    public r(fs0.e finderApi, ps0.i plugin) {
        kotlin.jvm.internal.o.g(finderApi, "finderApi");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f9086d = finderApi;
        this.f9087e = plugin;
        this.f9091i = y0.a(p1.f293216c.plus(r3.a(null, 1, null)));
    }

    @Override // com.tencent.pigeon.mj_template.HostPageLaunch
    public long getMaasVersion() {
        return 1038042L;
    }

    @Override // com.tencent.pigeon.mj_template.HostPageLaunch
    public void getResourceList(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("MicroMsg.MJTemplateApiFlutterPlugin", "getResourceList", null);
        kotlinx.coroutines.l.d(this.f9091i, null, null, new n(callback, null), 3, null);
    }

    @Override // com.tencent.pigeon.mj_template.HostPageLaunch
    public long getWeVisionVersion() {
        if (qa5.i.f334114a == 0) {
            qa5.i.f334114a = 2014100;
        }
        return qa5.i.f334114a;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    @Override // com.tencent.pigeon.mj_template.HostPageLaunch
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void launchAlbum(com.tencent.pigeon.mj_template.AlbumRequest r13, di5.l r14) {
        /*
            r12 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.o.g(r13, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.o.g(r14, r0)
            android.app.Activity r0 = r12.f9088f
            java.lang.String r1 = "MicroMsg.MJTemplateApiFlutterPlugin"
            r2 = 0
            if (r0 != 0) goto L2f
            java.lang.String r13 = "activity is null"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r13, r2)
            kotlin.Result$Companion r13 = kotlin.Result.INSTANCE
            java.lang.Throwable r13 = new java.lang.Throwable
            java.lang.String r0 = "activity not attached"
            r13.<init>(r0)
            java.lang.Object r13 = kotlin.ResultKt.createFailure(r13)
            java.lang.Object r13 = kotlin.Result.m311constructorimpl(r13)
            kotlin.Result r13 = kotlin.Result.m310boximpl(r13)
            r14.invoke(r13)
            return
        L2f:
            wq4.gm6 r3 = new wq4.gm6
            r3.<init>()
            byte[] r4 = r13.getBuffer()     // Catch: java.lang.Exception -> L3c
            r3.parseFrom(r4)     // Catch: java.lang.Exception -> L3c
            goto L46
        L3c:
            r4 = move-exception
            java.lang.String r5 = "parse template info error"
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            com.tencent.mm.sdk.platformtools.m2.e(r1, r5, r4)
        L46:
            ls0.g5 r6 = ls0.g5.f299614a
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 7
            r11 = 0
            ls0.g5.s(r6, r7, r8, r9, r10, r11)
            ys0.o r1 = ys0.o.f439136a
            java.lang.String r4 = r3.f400051d
            java.lang.String r5 = ""
            if (r4 != 0) goto L59
            r4 = r5
        L59:
            r6 = 2
            r1.e(r4, r6)
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            com.tencent.mm.mj_template.api.MJTemplateSession r4 = new com.tencent.mm.mj_template.api.MJTemplateSession
            byte[] r13 = r13.getBuffer()
            r4.<init>(r13, r5)
            java.lang.String r13 = "mj_template_session"
            r1.putExtra(r13, r4)
            wq4.w30 r13 = r3.f400054g
            if (r13 == 0) goto L77
            java.lang.String r13 = r13.f413115f
            goto L78
        L77:
            r13 = r2
        L78:
            java.lang.String r4 = "album_footer_info_str"
            r1.putExtra(r4, r13)
            wq4.k6 r13 = r3.f400056i
            r4 = 0
            r5 = 1
            if (r13 == 0) goto L9c
            int r13 = r13.f402922e
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            int r6 = r13.intValue()
            if (r6 <= 0) goto L91
            r6 = r5
            goto L92
        L91:
            r6 = r4
        L92:
            if (r6 == 0) goto L95
            r2 = r13
        L95:
            if (r2 == 0) goto L9c
            int r13 = r2.intValue()
            goto L9e
        L9c:
            r13 = 20
        L9e:
            java.lang.String r2 = "max_select_count"
            r1.putExtra(r2, r13)
            wq4.k6 r13 = r3.f400056i
            if (r13 == 0) goto La9
            int r4 = r13.f402921d
        La9:
            java.lang.String r13 = "min_select_count"
            r1.putExtra(r13, r4)
            fs0.e r13 = r12.f9086d
            r13.a(r0, r5, r1)
            at0.o r13 = new at0.o
            r13.<init>(r14, r12)
            r12.f9089g = r13
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: at0.r.launchAlbum(com.tencent.pigeon.mj_template.AlbumRequest, di5.l):void");
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding p06) throws JSONException {
        androidx.lifecycle.o lifecycle;
        Intent intent;
        kotlin.jvm.internal.o.g(p06, "p0");
        m2.j("MicroMsg.MJTemplateApiFlutterPlugin", "onAttachedToActivity", null);
        this.f9088f = p06.getActivity();
        p06.addActivityResultListener(new p(this));
        String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        Activity activity = this.f9088f;
        Intent intent2 = activity != null ? activity.getIntent() : null;
        if (intent2 == null) {
            intent2 = new Intent();
        }
        MaasPageFinderReporter maasPageFinderReporter = new MaasPageFinderReporter(strYa, 134, "square_feed_template", intent2);
        Activity activity2 = this.f9088f;
        long longExtra = 0;
        if (activity2 != null && (intent = activity2.getIntent()) != null) {
            longExtra = intent.getLongExtra("key_topic_id", 0L);
        }
        maasPageFinderReporter.a("activityid", longExtra);
        this.f9090h = maasPageFinderReporter;
        ComponentCallbacks2 componentCallbacks2 = this.f9088f;
        y yVar = componentCallbacks2 instanceof y ? (y) componentCallbacks2 : null;
        if (yVar == null || (lifecycle = yVar.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(maasPageFinderReporter);
        lifecycle.a(new x() { // from class: com.tencent.mm.mj_template.template_square.MaasTemplateApiFlutterPlugin$onAttachedToActivity$2$1
            @l0(m.ON_DESTROY)
            public final void onDestroy(y owner) {
                o.g(owner, "owner");
                g5.x(g5.f299614a, false, false, 3, null);
            }
        });
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        m2.j("MicroMsg.MJTemplateApiFlutterPlugin", "onAttachedToEngine", null);
        HostPageLaunch.Companion companion = HostPageLaunch.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        HostPageLaunch.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        m2.j("MicroMsg.MJTemplateApiFlutterPlugin", "onDetachedFromActivity", null);
        this.f9088f = null;
        this.f9090h = null;
        ps0.i iVar = this.f9087e;
        iVar.getClass();
        m2.j("MicroMsg.PluginMJTemplate", "enter destroyEngine", null);
        iVar.f330450d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        m2.j("MicroMsg.MJTemplateApiFlutterPlugin", "onDetachedFromEngine", null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // com.tencent.pigeon.mj_template.HostPageLaunch
    public void reportTemplateListItemClicked(String templateId) throws JSONException {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        if (kotlin.jvm.internal.o.b(templateId, "empty_id")) {
            MaasPageFinderReporter maasPageFinderReporter = this.f9090h;
            if (maasPageFinderReporter != null) {
                maasPageFinderReporter.d(templateId, "no_template1");
                return;
            }
            return;
        }
        MaasPageFinderReporter maasPageFinderReporter2 = this.f9090h;
        if (maasPageFinderReporter2 != null) {
            maasPageFinderReporter2.d(templateId, maasPageFinderReporter2.f65701f);
        }
    }

    @Override // com.tencent.pigeon.mj_template.HostPageLaunch
    public void reportTemplateListItemExposed(String templateId) throws JSONException {
        MaasPageFinderReporter maasPageFinderReporter;
        kotlin.jvm.internal.o.g(templateId, "templateId");
        if (kotlin.jvm.internal.o.b(templateId, "empty_id") || (maasPageFinderReporter = this.f9090h) == null) {
            return;
        }
        maasPageFinderReporter.c(templateId, false, maasPageFinderReporter.f65701f);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cb  */
    @Override // com.tencent.pigeon.mj_template.HostPageLaunch
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void requestMusicPost(com.tencent.pigeon.mj_template.MusicPostRequest r9, di5.l r10) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: at0.r.requestMusicPost(com.tencent.pigeon.mj_template.MusicPostRequest, di5.l):void");
    }
}

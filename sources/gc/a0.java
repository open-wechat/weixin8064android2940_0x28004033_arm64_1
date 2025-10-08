package gc;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.liteapp.WxaLiteAppWidgetAdapter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetFlutterPluginApi;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.plugins.PluginRegistry;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f237162d;

    /* renamed from: e */
    public final /* synthetic */ b0 f237163e;

    /* renamed from: f */
    public final /* synthetic */ long f237164f;

    /* renamed from: g */
    public final /* synthetic */ String f237165g;

    /* renamed from: h */
    public final /* synthetic */ String f237166h;

    /* renamed from: i */
    public final /* synthetic */ String f237167i;

    /* renamed from: m */
    public final /* synthetic */ String f237168m;

    /* renamed from: n */
    public final /* synthetic */ String f237169n;

    /* renamed from: o */
    public final /* synthetic */ WxaLiteAppStartReport f237170o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var, long j16, String str, String str2, String str3, String str4, String str5, WxaLiteAppStartReport wxaLiteAppStartReport, Continuation continuation) {
        super(2, continuation);
        this.f237163e = b0Var;
        this.f237164f = j16;
        this.f237165g = str;
        this.f237166h = str2;
        this.f237167i = str3;
        this.f237168m = str4;
        this.f237169n = str5;
        this.f237170o = wxaLiteAppStartReport;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f237163e, this.f237164f, this.f237165g, this.f237166h, this.f237167i, this.f237168m, this.f237169n, this.f237170o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f237162d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.z zVar = this.f237163e.f237185n;
            this.f237162d = 1;
            if (((kotlinx.coroutines.a0) zVar).f(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        int i17 = (int) this.f237164f;
        Long l16 = this.f237163e.f237187p;
        kotlin.jvm.internal.o.d(l16);
        int iLongValue = (int) l16.longValue();
        int iHashCode = this.f237163e.hashCode();
        String str = this.f237165g;
        String str2 = this.f237166h;
        String str3 = this.f237167i;
        String str4 = this.f237168m;
        String str5 = this.f237169n;
        WxaLiteAppWidgetFlutterPluginApi wxaLiteAppWidgetFlutterPluginApi = this.f237163e.f237184m;
        kotlin.jvm.internal.o.d(wxaLiteAppWidgetFlutterPluginApi);
        Context context = this.f237163e.f237181g;
        kotlin.jvm.internal.o.d(context);
        FlutterEngine flutterEngine = this.f237163e.f237180f;
        kotlin.jvm.internal.o.d(flutterEngine);
        Activity activity = this.f237163e.f237178d;
        kotlin.jvm.internal.o.d(activity);
        Object obj2 = this.f237163e.f237179e;
        kotlin.jvm.internal.o.d(obj2);
        BinaryMessenger binaryMessenger = this.f237163e.f237182h;
        kotlin.jvm.internal.o.d(binaryMessenger);
        WxaLiteAppStartReport startReport = this.f237170o;
        kotlin.jvm.internal.o.f(startReport, "$startReport");
        PluginRegistry pluginRegistry = this.f237163e.f237183i;
        kotlin.jvm.internal.o.d(pluginRegistry);
        WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter = new WxaLiteAppWidgetAdapter(i17, iLongValue, iHashCode, str, str2, str3, str4, str5, wxaLiteAppWidgetFlutterPluginApi, context, flutterEngine, activity, obj2, binaryMessenger, startReport, pluginRegistry);
        wxaLiteAppWidgetAdapter.f27506t.D = System.currentTimeMillis();
        if (wxaLiteAppWidgetAdapter.f27506t.I != null) {
            HashMap<String, String> map = new HashMap<>();
            map.put(WxaLiteAppInfo.KEY_PAGE, wxaLiteAppWidgetAdapter.f27497h);
            map.put("query", wxaLiteAppWidgetAdapter.f27498i);
            wxaLiteAppWidgetAdapter.f27506t.I.logStart(StartAction.LOAD_HOME_PAGE, map);
        }
        qf5.n nVarI = qf5.n.i();
        nVarI.f336585f.put(wxaLiteAppWidgetAdapter.getFlutterViewId(), wxaLiteAppWidgetAdapter);
        nVarI.f336584e = wxaLiteAppWidgetAdapter;
        wxaLiteAppWidgetAdapter.f27509w = LiteAppCenter.readPageConfig(wxaLiteAppWidgetAdapter.f27496g, wxaLiteAppWidgetAdapter.f27499m, wxaLiteAppWidgetAdapter.f27500n, wxaLiteAppWidgetAdapter.f27497h);
        LiteAppCenter.LVUICallback lVUICallback = new LiteAppCenter.LVUICallback(wxaLiteAppWidgetAdapter.f27496g, wxaLiteAppWidgetAdapter);
        wxaLiteAppWidgetAdapter.f27510x = lVUICallback;
        LiteAppCenter.OpenExtraData uICallback = LiteAppCenter.setUICallback(wxaLiteAppWidgetAdapter.f27493d, lVUICallback);
        if ((uICallback != null ? uICallback.query : null) != null) {
            String query = uICallback.query;
            kotlin.jvm.internal.o.f(query, "query");
            wxaLiteAppWidgetAdapter.f27498i = query;
        }
        LiteAppCenter.setLocale(Locale.getDefault().getLanguage(), Locale.getDefault().getCountry());
        tc.n.c(wxaLiteAppWidgetAdapter.f27503q);
        wxaLiteAppWidgetAdapter.f27511y = wxaLiteAppWidgetAdapter.f27503q.getResources().getConfiguration().orientation == 2;
        boolean zIsCurrentDarkMode = LiteAppCenter.isCurrentDarkMode();
        wxaLiteAppWidgetAdapter.f27512z = zIsCurrentDarkMode;
        LiteAppCenter.updateDarkMode(zIsCurrentDarkMode);
        float f16 = LiteAppCenter.fontScaleFollowSystem ? wxaLiteAppWidgetAdapter.f27503q.getResources().getConfiguration().fontScale : LiteAppCenter.fontScale;
        wxaLiteAppWidgetAdapter.A = f16;
        LiteAppCenter.updateFontScale(f16);
        LiteAppCenter.setIsHalfScreen(wxaLiteAppWidgetAdapter.f27493d, false);
        sc.d.f354658b.a().a(new sc.a(wxaLiteAppWidgetAdapter.f27496g));
        LiteAppCenter.PageConfig pageConfig = wxaLiteAppWidgetAdapter.f27509w;
        wxaLiteAppWidgetAdapter.setPageOrientation(pageConfig != null ? pageConfig.pageOrientation : 0);
        LiteAppCenter.PageConfig pageConfig2 = wxaLiteAppWidgetAdapter.f27509w;
        kotlin.jvm.internal.o.d(pageConfig2);
        if (pageConfig2.backgroundImage != null && wxaLiteAppWidgetAdapter.N == null) {
            LiteAppCenter.PageConfig pageConfig3 = wxaLiteAppWidgetAdapter.f27509w;
            kotlin.jvm.internal.o.d(pageConfig3);
            String backgroundImagePath = pageConfig3.getBackgroundImagePath(wxaLiteAppWidgetAdapter.f27512z);
            kotlin.jvm.internal.o.f(backgroundImagePath, "getBackgroundImagePath(...)");
            Pattern patternCompile = Pattern.compile("./");
            kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
            String strReplaceFirst = patternCompile.matcher(backgroundImagePath).replaceFirst("");
            kotlin.jvm.internal.o.f(strReplaceFirst, "replaceFirst(...)");
            String str6 = wxaLiteAppWidgetAdapter.f27499m + "/pkg/" + strReplaceFirst;
            Activity activity2 = wxaLiteAppWidgetAdapter.f27503q;
            ImageView imageView = new ImageView(activity2);
            imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            LiteAppCenter.PageConfig pageConfig4 = wxaLiteAppWidgetAdapter.f27509w;
            kotlin.jvm.internal.o.d(pageConfig4);
            ImageView.ScaleType backgroundImageMode = pageConfig4.getBackgroundImageMode();
            imageView.setScaleType(backgroundImageMode);
            ArrayList arrayList = new ArrayList();
            arrayList.add(str6);
            Object obj3 = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj3, arrayList.toArray(), "com/tencent/liteapp/WxaLiteAppWidgetAdapter", "addBackgroundImage", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile((String) arrayList.get(0));
            ie0.a.e(obj3, bitmapDecodeFile, "com/tencent/liteapp/WxaLiteAppWidgetAdapter", "addBackgroundImage", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
            if (bitmapDecodeFile == null) {
                rc.c.b("LiteApp.WxaLiteAppWidgetAdapter", "backgroundImage load fail, path: " + str6, new Object[0]);
            }
            imageView.setImageBitmap(bitmapDecodeFile);
            FrameLayout frameLayout = new FrameLayout(activity2);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            frameLayout.setLayoutParams(layoutParams);
            frameLayout.addView(imageView);
            activity2.addContentView(frameLayout, layoutParams);
            wxaLiteAppWidgetAdapter.N = imageView;
            rc.c.c("LiteApp.WxaLiteAppWidgetAdapter", "add backgroundImage | relativeImagePath: " + strReplaceFirst + " | absoluteImagePath: " + str6 + " | scaleType: " + backgroundImageMode, new Object[0]);
        }
        if (wxaLiteAppWidgetAdapter.f27508v == null) {
            com.tencent.liteapp.ui.j jVar = new com.tencent.liteapp.ui.j(wxaLiteAppWidgetAdapter.f27503q);
            wxaLiteAppWidgetAdapter.f27508v = jVar;
            jVar.f27691b = wxaLiteAppWidgetAdapter;
        }
        if (wxaLiteAppWidgetAdapter.M == null) {
            wxaLiteAppWidgetAdapter.M = new tc.j(wxaLiteAppWidgetAdapter.f27503q, 2);
        }
        LiteAppCenter.registerAudioBroadCaseReceiver(wxaLiteAppWidgetAdapter.f27503q);
        x xVarC = wxaLiteAppWidgetAdapter.c();
        if (xVarC != null) {
            String appId = wxaLiteAppWidgetAdapter.f27496g;
            kotlin.jvm.internal.o.g(appId, "appId");
            ((MMFlutterViewActivity) xVarC).f129123u = new vq2.a();
        }
        x xVarC2 = wxaLiteAppWidgetAdapter.c();
        if (xVarC2 != null) {
            u uVar = new u(wxaLiteAppWidgetAdapter);
            vq2.a aVar2 = ((MMFlutterViewActivity) xVarC2).f129123u;
            if (aVar2 != null) {
                aVar2.f385501a = uVar;
            }
        }
        Object obj4 = wxaLiteAppWidgetAdapter.f27504r;
        if (obj4 instanceof HiddenLifecycleReference) {
            ((HiddenLifecycleReference) obj4).getLifecycle().a(wxaLiteAppWidgetAdapter);
        }
        String strCheckGlobalPkg = LiteAppCenter.checkGlobalPkg(wxaLiteAppWidgetAdapter.f27509w);
        kotlin.jvm.internal.o.f(strCheckGlobalPkg, "checkGlobalPkg(...)");
        LiteAppCenter.showView(wxaLiteAppWidgetAdapter.f27496g, wxaLiteAppWidgetAdapter.f27497h, wxaLiteAppWidgetAdapter.f27498i, "", wxaLiteAppWidgetAdapter.f27499m, wxaLiteAppWidgetAdapter.f27500n, wxaLiteAppWidgetAdapter.f27494e, wxaLiteAppWidgetAdapter.f27493d, false, "", new String[0], new String[0], null, 0, strCheckGlobalPkg);
        this.f237163e.f237186o.put(new Integer((int) this.f237164f), wxaLiteAppWidgetAdapter);
        return f0.f319900a;
    }
}

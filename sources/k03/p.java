package k03;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.feature.lite.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import i40.g0;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.view.TextureRegistry;
import java.util.Map;
import kotlin.jvm.internal.c0;

/* loaded from: classes11.dex */
public final class p implements PlatformView, MethodChannel.MethodCallHandler {

    /* renamed from: d */
    public final ViewGroup f285422d;

    /* renamed from: e */
    public String f285423e;

    /* renamed from: f */
    public long f285424f;

    /* renamed from: g */
    public long f285425g;

    /* renamed from: h */
    public final Context f285426h;

    /* renamed from: i */
    public final Map f285427i;

    /* renamed from: m */
    public final MethodChannel f285428m;

    /* renamed from: n */
    public final TextureRegistry f285429n;

    public p(Context context, int i16, Map map, MethodChannel methodChannel, TextureRegistry registry) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(registry, "registry");
        this.f285423e = "";
        this.f285424f = -1L;
        this.f285425g = -1L;
        m2.j("MicroMsg.LiteAppCameraView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        this.f285426h = context;
        this.f285427i = map;
        this.f285428m = methodChannel;
        this.f285429n = registry;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dp8, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f285422d = (ViewGroup) viewInflate;
        a();
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(this);
        }
    }

    public final void a() {
        Map map = this.f285427i;
        if (map != null) {
            if (map.containsKey("appId")) {
                this.f285423e = String.valueOf(map.get("appId"));
            }
            if (map.containsKey("appUuid")) {
                this.f285424f = Long.parseLong(String.valueOf(map.get("appUuid")));
            }
            if (map.containsKey("pageId")) {
                this.f285425g = Long.parseLong(String.valueOf(map.get("pageId")));
            }
        }
        g0 g0Var = (g0) n0.c(g0.class);
        Context context = this.f285426h;
        if (context == null) {
            kotlin.jvm.internal.o.o("mContext");
            throw null;
        }
        String str = this.f285423e;
        long j16 = this.f285424f;
        long j17 = this.f285425g;
        ViewGroup viewGroup = this.f285422d;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("view");
            throw null;
        }
        TextureRegistry textureRegistry = this.f285429n;
        if (textureRegistry == null) {
            kotlin.jvm.internal.o.o("mRegistry");
            throw null;
        }
        Map map2 = this.f285427i;
        o oVar = new o(this);
        com.tencent.mm.feature.lite.i iVar = (com.tencent.mm.feature.lite.i) g0Var;
        iVar.getClass();
        x3.h(new u0(iVar, false, j16, str, j17, context, viewGroup, textureRegistry, map2, oVar));
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() {
        m2.j("MicroMsg.LiteAppCameraView", "dispose", null);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public View getView() {
        ViewGroup viewGroup = this.f285422d;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("view");
        throw null;
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void onFlutterViewAttached(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        m2.j("MicroMsg.LiteAppCameraView", "onFlutterViewAttached", null);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void onFlutterViewDetached() {
        m2.j("MicroMsg.LiteAppCameraView", "onFlutterViewDetached", null);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void onInputConnectionLocked() {
        m2.j("MicroMsg.LiteAppCameraView", "onInputConnectionLocked", null);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void onInputConnectionUnlocked() {
        m2.j("MicroMsg.LiteAppCameraView", "onInputConnectionUnlocked", null);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        kotlin.jvm.internal.o.g(methodCall, "methodCall");
        kotlin.jvm.internal.o.g(result, "result");
        g0 g0Var = (g0) n0.c(g0.class);
        String str = methodCall.method;
        Map map = (Map) methodCall.arguments;
        if (kotlin.jvm.internal.o.b(str, "resumeCamera")) {
            a();
            return;
        }
        com.tencent.mm.feature.lite.i iVar = (com.tencent.mm.feature.lite.i) g0Var;
        iVar.ma(this.f285424f, this.f285425g, str, map, new n(new c0(), result, this));
    }
}

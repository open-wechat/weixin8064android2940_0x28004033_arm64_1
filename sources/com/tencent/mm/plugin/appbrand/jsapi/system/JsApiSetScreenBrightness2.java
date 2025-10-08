package com.tencent.mm.plugin.appbrand.jsapi.system;

import android.app.Activity;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.system.JsApiSetScreenBrightness2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import mt4.a;
import org.json.JSONException;
import org.json.JSONObject;
import r11.b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/system/JsApiSetScreenBrightness2;", "Lcom/tencent/mm/plugin/appbrand/jsapi/f;", "Lcom/tencent/mm/plugin/appbrand/jsapi/l;", "<init>", "()V", "Companion", "luggage-commons-jsapi-default-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class JsApiSetScreenBrightness2 extends f {
    public static final int CTRL_INDEX = 229;
    public static final String NAME = "setScreenBrightness";

    /* renamed from: i, reason: collision with root package name */
    public static final Companion f78540i = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    public float f78541g = Float.NaN;

    /* renamed from: h, reason: collision with root package name */
    public x f78542h;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\n\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/system/JsApiSetScreenBrightness2$Companion;", "", "", "CTRL_INDEX", "I", "", "MAGIC_OVERRIDE_NONE", "F", "", "NAME", "Ljava/lang/String;", "TAG", "<init>", "()V", "luggage-commons-jsapi-default-impl_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public static final void a(Companion companion, Activity activity, float f16) {
            WindowManager.LayoutParams attributes;
            companion.getClass();
            Window window = activity.getWindow();
            if (window == null || (attributes = window.getAttributes()) == null) {
                return;
            }
            if (Float.compare(-1.0f, f16) == 0) {
                attributes.screenBrightness = -1.0f;
            } else {
                attributes.screenBrightness = Float.max(f16, 0.01f);
            }
            activity.getWindow().setAttributes(attributes);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(final l env, final JSONObject data, final int i16) {
        o.g(env, "env");
        o.g(data, "data");
        final JsApiSetScreenBrightness2$invoke$logI$1 jsApiSetScreenBrightness2$invoke$logI$1 = new JsApiSetScreenBrightness2$invoke$logI$1(env, i16);
        env.p(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.jsapi.system.JsApiSetScreenBrightness2$invoke$1
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                StringBuilder sb6 = new StringBuilder("data:");
                JSONObject jSONObject = data;
                sb6.append(jSONObject);
                sb6.append(", appState:");
                final l lVar = env;
                sb6.append(lVar.getAppState());
                String string = sb6.toString();
                final di5.l lVar2 = jsApiSetScreenBrightness2$invoke$logI$1;
                lVar2.invoke(string);
                float fOptDouble = (float) jSONObject.optDouble("value", Double.NaN);
                final JsApiSetScreenBrightness2 jsApiSetScreenBrightness2 = this;
                jsApiSetScreenBrightness2.f78541g = fOptDouble;
                boolean zIsNaN = Float.isNaN(fOptDouble);
                int i17 = i16;
                if (!zIsNaN) {
                    float f16 = jsApiSetScreenBrightness2.f78541g;
                    if (f16 <= 1.0f && (f16 >= 0.0f || Float.compare(-1.0f, f16) == 0)) {
                        if (b.FOREGROUND == lVar.getAppState()) {
                            JsApiSetScreenBrightness2.Companion companion = JsApiSetScreenBrightness2.f78540i;
                            companion.getClass();
                            Activity activityA = a.a(lVar.getContext());
                            if (activityA != null) {
                                JsApiSetScreenBrightness2.Companion.a(companion, activityA, jsApiSetScreenBrightness2.f78541g);
                            }
                        }
                        if (jsApiSetScreenBrightness2.f78542h == null && lVar.getLifecycleOwner() != null) {
                            x xVar = new x() { // from class: com.tencent.mm.plugin.appbrand.jsapi.system.JsApiSetScreenBrightness2$invoke$1.1
                                @l0(m.ON_PAUSE)
                                public final void onPaused() {
                                    lVar2.invoke("onPaused, restore to BRIGHTNESS_OVERRIDE_NONE");
                                    JsApiSetScreenBrightness2.Companion companion2 = JsApiSetScreenBrightness2.f78540i;
                                    companion2.getClass();
                                    Activity activityA2 = a.a(lVar.getContext());
                                    if (activityA2 != null) {
                                        JsApiSetScreenBrightness2.Companion.a(companion2, activityA2, -1.0f);
                                    }
                                }

                                @l0(m.ON_RESUME)
                                public final void onResumed() {
                                    JsApiSetScreenBrightness2 jsApiSetScreenBrightness22 = jsApiSetScreenBrightness2;
                                    if (Float.isNaN(jsApiSetScreenBrightness22.f78541g)) {
                                        return;
                                    }
                                    lVar2.invoke("onResumed, restore to " + jsApiSetScreenBrightness22.f78541g);
                                    JsApiSetScreenBrightness2.Companion companion2 = JsApiSetScreenBrightness2.f78540i;
                                    companion2.getClass();
                                    Activity activityA2 = a.a(lVar.getContext());
                                    if (activityA2 != null) {
                                        JsApiSetScreenBrightness2.Companion.a(companion2, activityA2, jsApiSetScreenBrightness22.f78541g);
                                    }
                                }
                            };
                            y lifecycleOwner = lVar.getLifecycleOwner();
                            o.d(lifecycleOwner);
                            lifecycleOwner.getLifecycle().a(xVar);
                            jsApiSetScreenBrightness2.f78542h = xVar;
                        }
                        String str = TextUtils.isEmpty(null) ? "ok" : null;
                        if (str == null) {
                            str = "";
                        }
                        String str2 = z.f182616a;
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("errno", 0);
                        } catch (Exception e16) {
                            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                        }
                        lVar.a(i17, jsApiSetScreenBrightness2.u(str, jSONObject2));
                        return;
                    }
                }
                lVar.a(i17, jsApiSetScreenBrightness2.o("fail: value invalid"));
            }
        });
    }
}

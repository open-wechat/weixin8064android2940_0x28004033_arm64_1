package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class u5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Activity f77235d;

    /* renamed from: e */
    public final /* synthetic */ String f77236e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f77237f;

    /* renamed from: g */
    public final /* synthetic */ JSONObject f77238g;

    /* renamed from: h */
    public final /* synthetic */ w5 f77239h;

    /* renamed from: i */
    public final /* synthetic */ int f77240i;

    /* renamed from: m */
    public final /* synthetic */ boolean f77241m;

    public u5(Activity activity, String str, com.tencent.mm.plugin.appbrand.y yVar, JSONObject jSONObject, w5 w5Var, int i16, boolean z16) {
        this.f77235d = activity;
        this.f77236e = str;
        this.f77237f = yVar;
        this.f77238g = jSONObject;
        this.f77239h = w5Var;
        this.f77240i = i16;
        this.f77241m = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ue.h.a(this.f77235d).f(new t5(this.f77239h, this.f77237f, this.f77240i, this.f77241m, this.f77236e));
        String strO = new com.tencent.mm.vfs.r6(vj0.b.L(), "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG).o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiEditImage", "onPathResolve, tempOutputPath: ".concat(strO), null);
        RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(this.f77236e, strO);
        recordConfigProviderB.F = 294;
        boolean z16 = false;
        recordConfigProviderB.f146474z = false;
        UICustomParam uICustomParam = new UICustomParam((go.a) null);
        Map map = uICustomParam.f61692h;
        ((HashMap) map).put("plugin_filter", Boolean.TRUE);
        ((HashMap) map).put("plugin_poi", true);
        ((HashMap) map).put("plugin_tip", true);
        ((HashMap) map).put("plugin_menu", true);
        recordConfigProviderB.f146463o = uICustomParam;
        AppBrandRuntime runtime = this.f77237f.getRuntime();
        kotlin.jvm.internal.o.e(runtime, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.AppBrandRuntimeWC");
        if (((com.tencent.mm.plugin.appbrand.k6) runtime).w2()) {
            JSONObject jSONObject = this.f77238g;
            if (jSONObject != null && jSONObject.optBoolean("supportUndo", false)) {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiEditImage", "supportUndo, updatePhotoEditProvider", null);
                ((ri3.f) ((e80.z0) bv4.n0.c(e80.z0.class))).getClass();
                ri3.e.f346385a.a(recordConfigProviderB);
            }
        }
        gi3.i.f247264a.e(this.f77235d, this.f77239h.f77268g, R.anim.e0, -1, recordConfigProviderB, 1, 1);
    }
}

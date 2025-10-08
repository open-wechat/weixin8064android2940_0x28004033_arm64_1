package com.tencent.liteapp.ui;

import android.os.Bundle;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;

/* loaded from: classes12.dex */
public class k {

    /* renamed from: a */
    public final Class f27712a;

    /* renamed from: b */
    public final RenderMode f27713b = RenderMode.surface;

    /* renamed from: c */
    public final TransparencyMode f27714c = TransparencyMode.transparent;

    /* renamed from: d */
    public final boolean f27715d = true;

    /* renamed from: e */
    public String f27716e;

    /* renamed from: f */
    public WxaLiteAppInfo f27717f;

    public k(Class cls) {
        this.f27712a = cls;
    }

    public WxaLiteAppBaseFragment a() {
        Class cls = this.f27712a;
        try {
            WxaLiteAppBaseFragment wxaLiteAppBaseFragment = (WxaLiteAppBaseFragment) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            if (wxaLiteAppBaseFragment != null) {
                wxaLiteAppBaseFragment.setArguments(b());
                return wxaLiteAppBaseFragment;
            }
            throw new RuntimeException("The FlutterFragment subclass sent in the constructor (" + cls.getCanonicalName() + ") does not match the expected return type.");
        } catch (Exception e16) {
            throw new RuntimeException("Could not instantiate FlutterFragment subclass (" + cls.getName() + ")", e16);
        }
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        RenderMode renderMode = this.f27713b;
        if (renderMode == null) {
            renderMode = RenderMode.surface;
        }
        bundle.putString("flutterview_render_mode", renderMode.name());
        TransparencyMode transparencyMode = this.f27714c;
        bundle.putString("flutterview_transparency_mode", transparencyMode != null ? transparencyMode.name() : TransparencyMode.transparent.name());
        bundle.putBoolean("should_attach_engine_to_activity", this.f27715d);
        bundle.putBoolean("destroy_engine_with_fragment", true);
        String str = this.f27716e;
        if (str != null) {
            bundle.putString(WxaLiteAppInfo.KEY_LITE_APP_ID, str);
        }
        bundle.putBoolean(WxaLiteAppInfo.KEY_NEW_TAB, false);
        WxaLiteAppInfo wxaLiteAppInfo = this.f27717f;
        if (wxaLiteAppInfo != null) {
            bundle.putParcelable(WxaLiteAppInfo.KEY_LITE_APP, wxaLiteAppInfo);
        }
        return bundle;
    }
}

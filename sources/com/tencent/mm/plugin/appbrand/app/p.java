package com.tencent.mm.plugin.appbrand.app;

import android.content.Context;
import android.os.Parcelable;
import android.util.Pair;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.opensdk.modelbiz.WXLaunchWxaRedirectingPage;
import java.util.List;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes6.dex */
public final class p extends bv4.w implements com.tencent.mm.plugin.appbrand.service.h4 {

    /* renamed from: d, reason: collision with root package name */
    public static final p f70870d = new p();

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public com.tencent.mm.plugin.appbrand.jsapi.j0 Ab(int i16) {
        return i.a(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public Pair Bh(int i16) {
        return new Pair(com.tencent.mm.plugin.appbrand.appcache.p.a(i16), Integer.valueOf(R.drawable.f37626dc));
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public void I8() {
        throw new IllegalStateException("Not support".toString());
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public List J9() {
        throw new IllegalStateException("Not support".toString());
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public void M6(Context context, String str, String str2, String str3, boolean z16, String str4) {
        throw new IllegalStateException("Not support".toString());
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public Pair Qc(Context context, WXLaunchWxaRedirectingPage.Req req, String str, String str2, String str3) {
        throw new IllegalStateException("Not support".toString());
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public String Ua(String str, int i16, int i17, int i18) {
        String strD;
        return ((str == null || str.length() == 0) || (strD = com.tencent.mm.plugin.appbrand.jsapi.media.l7.d(str, i16, i17, i18)) == null) ? "" : strD;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public String Y1(String str) {
        throw new IllegalStateException("Not support".toString());
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public void b7(String str, Parcelable parcelable) {
        throw new IllegalStateException("Not support".toString());
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public List ib() {
        throw new IllegalStateException("Not support".toString());
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public void ng(com.tencent.mm.plugin.appbrand.service.r5 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        df0.a.c(new IPCString(scene.name()), n.f70846d, null, 4, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public void p7(com.tencent.mm.plugin.appbrand.service.r5 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        df0.a.c(new IPCString(scene.name()), m.f70831d, null, 4, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public String p8() {
        return h21.k0.a();
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public void s7() {
        throw new IllegalStateException("Not support".toString());
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public void w9(List list) {
        throw new IllegalStateException("Not support".toString());
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h4
    public void ze(com.tencent.mm.plugin.appbrand.service.r5 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        df0.a.c(new IPCString(scene.name()), o.f70858d, null, 4, null);
    }
}

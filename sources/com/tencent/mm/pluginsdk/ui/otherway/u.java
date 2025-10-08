package com.tencent.mm.pluginsdk.ui.otherway;

import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.tencent.mm.R;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialModel;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public final class u implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public v f180578d;

    /* renamed from: e, reason: collision with root package name */
    public AppBrandOpenMaterialDetailModel f180579e;

    /* renamed from: f, reason: collision with root package name */
    public NetworkDeviceInfo f180580f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.model.m0 f180581g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f180582h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f180583i;

    /* renamed from: m, reason: collision with root package name */
    public int f180584m;

    /* renamed from: n, reason: collision with root package name */
    public dj.b0 f180585n;

    /* renamed from: o, reason: collision with root package name */
    public ej.m f180586o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f180587p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f180588q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f180589r;

    /* renamed from: s, reason: collision with root package name */
    public String f180590s = "";

    public final String a() {
        CharSequence charSequence;
        String string;
        AppBrandOpenMaterialModel appBrandOpenMaterialModel;
        com.tencent.mm.pluginsdk.model.m0 m0Var;
        String str;
        int iH = h();
        if (iH == 1) {
            String string2 = a3.f181960a.getString(R.string.o0s);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            return string2;
        }
        if (iH == 2) {
            v vVar = this.f180578d;
            return (vVar == null || (charSequence = vVar.f180592e) == null || (string = charSequence.toString()) == null) ? "" : string;
        }
        if (iH != 3) {
            if (iH != 4) {
                return ((iH != 5 && iH != 7) || (m0Var = this.f180581g) == null || (str = m0Var.f179076b) == null) ? "" : str;
            }
            NetworkDeviceInfo networkDeviceInfo = this.f180580f;
            str = networkDeviceInfo != null ? networkDeviceInfo.f62745f : null;
            return str == null ? "" : str;
        }
        AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel = this.f180579e;
        if (appBrandOpenMaterialDetailModel != null && (appBrandOpenMaterialModel = appBrandOpenMaterialDetailModel.f81213d) != null) {
            str = appBrandOpenMaterialModel.f81225i;
        }
        return str == null ? "" : str;
    }

    public final String b() {
        ResolveInfo resolveInfo;
        ActivityInfo activityInfo;
        AppBrandOpenMaterialModel appBrandOpenMaterialModel;
        String str;
        AppBrandOpenMaterialModel appBrandOpenMaterialModel2;
        com.tencent.mm.pluginsdk.model.m0 m0Var;
        String str2;
        int iH = h();
        if (iH == 2) {
            v vVar = this.f180578d;
            if (vVar != null && (resolveInfo = vVar.f180591d) != null && (activityInfo = resolveInfo.activityInfo) != null) {
                str = activityInfo.packageName;
            }
            return str == null ? "" : str;
        }
        if (iH != 3) {
            if (iH != 4) {
                return ((iH != 5 && iH != 7) || (m0Var = this.f180581g) == null || (str2 = m0Var.f179075a) == null) ? "" : str2;
            }
            NetworkDeviceInfo networkDeviceInfo = this.f180580f;
            str = networkDeviceInfo != null ? networkDeviceInfo.f62743d : null;
            return str == null ? "" : str;
        }
        AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel = this.f180579e;
        if (appBrandOpenMaterialDetailModel == null || (appBrandOpenMaterialModel = appBrandOpenMaterialDetailModel.f81213d) == null || (str = appBrandOpenMaterialModel.f81220d) == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append('_');
        AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel2 = this.f180579e;
        sb6.append((appBrandOpenMaterialDetailModel2 == null || (appBrandOpenMaterialModel2 = appBrandOpenMaterialDetailModel2.f81213d) == null) ? 0 : appBrandOpenMaterialModel2.f81221e);
        String string = sb6.toString();
        return string == null ? "" : string;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        AppBrandOpenMaterialModel appBrandOpenMaterialModel;
        ResolveInfo resolveInfo;
        if (this.f180583i) {
            return 6;
        }
        if (this.f180584m > 0) {
            return 7;
        }
        if (this.f180582h) {
            return 1;
        }
        v vVar = this.f180578d;
        if (((vVar == null || (resolveInfo = vVar.f180591d) == null) ? null : resolveInfo.activityInfo) != null) {
            return 2;
        }
        AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel = this.f180579e;
        if (!x8.K0((appBrandOpenMaterialDetailModel == null || (appBrandOpenMaterialModel = appBrandOpenMaterialDetailModel.f81213d) == null) ? null : appBrandOpenMaterialModel.f81220d)) {
            return 3;
        }
        NetworkDeviceInfo networkDeviceInfo = this.f180580f;
        if (!x8.K0(networkDeviceInfo != null ? networkDeviceInfo.f62743d : null)) {
            return 4;
        }
        com.tencent.mm.pluginsdk.model.m0 m0Var = this.f180581g;
        return !x8.K0(m0Var != null ? m0Var.f179075a : null) ? 5 : 0;
    }
}

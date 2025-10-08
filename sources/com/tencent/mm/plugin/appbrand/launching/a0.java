package com.tencent.mm.plugin.appbrand.launching;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import wq4.fv3;

/* loaded from: classes8.dex */
public final class a0 implements Parcelable.Creator {
    public AppBrandLaunchErrorAction a(String str, int i16, g9 g9Var) {
        fv3 fv3Var;
        AppBrandLaunchErrorAction appBrandLaunchErrorActionStartActivity = null;
        if (g9Var != null && (fv3Var = g9Var.field_launchAction) != null) {
            int i17 = fv3Var.f399419d;
            if (i17 == 2) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", g9Var.field_launchAction.f399420e);
                intent.putExtra("forceHideShare", true);
                appBrandLaunchErrorActionStartActivity = new AppBrandLaunchErrorActionStartActivity(str, i16, "webview", ".ui.tools.WebViewUI", intent);
            } else if (i17 == 3) {
                appBrandLaunchErrorActionStartActivity = new AppBrandLaunchErrorActionAlert(str, i16, fv3Var.f399423h, fv3Var.f399422g);
            } else if (i17 == 5) {
                appBrandLaunchErrorActionStartActivity = new AppBrandLaunchErrorActionBlockBackgroundLaunch(str, i16);
            } else if (i17 == 7) {
                appBrandLaunchErrorActionStartActivity = new AppBrandLaunchErrorActionShowFallbackErrorReloadUI(str, i16, ym5.l.u(fv3Var.f399425m));
            }
            if (appBrandLaunchErrorActionStartActivity != null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandLaunchErrorAction", "createFromLaunchInfo hit error, appId:%s, versionType:%d, ActionCode:%d", str, Integer.valueOf(i16), Integer.valueOf(g9Var.field_launchAction.f399419d));
            }
        }
        return appBrandLaunchErrorActionStartActivity;
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        String string = parcel.readString();
        if (string == null) {
            return null;
        }
        try {
            return (AppBrandLaunchErrorAction) Class.forName(string).getDeclaredConstructor(Parcel.class).newInstance(parcel);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandLaunchErrorAction[i16];
    }
}

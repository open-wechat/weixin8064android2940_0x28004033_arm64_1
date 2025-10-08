package com.tencent.mm.plugin.webview.stub;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public abstract class a {
    public static final boolean a(Context context) {
        try {
            return zc1.b.a(context, "com.tencent.mobileqq") != null;
        } catch (Exception e16) {
            m2.e("MicroMsg.ConstantsWebViewStub", "exception has occurred in isQQSupportShare(), e : %s.", e16.getMessage());
            return false;
        }
    }

    public static final boolean b(Context context, String str) {
        PackageInfo packageInfoA;
        if (x8.K0(str)) {
            return false;
        }
        try {
            packageInfoA = zc1.b.a(context, "com.tencent.weread");
        } catch (Exception e16) {
            m2.e("MicroMsg.ConstantsWebViewStub", "exception has occurred in isQzoneSupportShare(), e : %s.", e16.getMessage());
        }
        if (packageInfoA != null && Uri.parse(str).getHost().startsWith(w9.a(R.string.fy9))) {
            return packageInfoA.versionCode > 2000812;
        }
        return false;
    }
}

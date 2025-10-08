package com.tencent.tmsqmsp.oaid2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.tencent.tmsqmsp.oaid2.o0;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes11.dex */
public class p0 {

    /* renamed from: f, reason: collision with root package name */
    public static final p0 f202246f = new p0();

    /* renamed from: a, reason: collision with root package name */
    public o0 f202247a;

    /* renamed from: b, reason: collision with root package name */
    public String f202248b;

    /* renamed from: c, reason: collision with root package name */
    public String f202249c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f202250d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public ServiceConnection f202251e = new q1(this);

    public boolean a(Context context) {
        boolean z16 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 0);
            if (Build.VERSION.SDK_INT < 28 ? !(packageInfo == null || packageInfo.versionCode <= 0) : !(packageInfo == null || packageInfo.getLongVersionCode() < 1)) {
                z16 = true;
            }
        } catch (Throwable unused) {
        }
        return z16;
    }

    public final String b(Context context, String str) throws NoSuchAlgorithmException {
        Signature[] signatureArr;
        if (TextUtils.isEmpty(this.f202248b)) {
            this.f202248b = context.getPackageName();
        }
        if (TextUtils.isEmpty(this.f202249c)) {
            String string = null;
            try {
                signatureArr = context.getPackageManager().getPackageInfo(this.f202248b, 64).signatures;
            } catch (PackageManager.NameNotFoundException unused) {
                signatureArr = null;
            }
            if (signatureArr != null && signatureArr.length > 0) {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1);
                    if (messageDigest != null) {
                        byte[] bArrDigest = messageDigest.digest(byteArray);
                        StringBuilder sb6 = new StringBuilder();
                        for (byte b16 : bArrDigest) {
                            sb6.append(Integer.toHexString((b16 & 255) | 256).substring(1, 3));
                        }
                        string = sb6.toString();
                    }
                } catch (NoSuchAlgorithmException unused2) {
                }
            }
            this.f202249c = string;
        }
        String strA = ((o0.a.C0068a) this.f202247a).a(this.f202248b, this.f202249c, str);
        return TextUtils.isEmpty(strA) ? "" : strA;
    }

    public String a(Context context, String str) {
        String strB;
        synchronized (this) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                if (this.f202247a == null) {
                    Intent intent = new Intent();
                    intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
                    intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
                    try {
                        if (context.bindService(intent, this.f202251e, 1)) {
                            synchronized (this.f202250d) {
                                try {
                                    this.f202250d.wait(3000L);
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                    if (this.f202247a != null) {
                        strB = b(context, str);
                    }
                    strB = "";
                } else {
                    strB = b(context, str);
                }
            } else {
                throw new IllegalStateException("Cannot run on MainThread");
            }
        }
        return strB;
    }
}

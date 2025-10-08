package com.tencent.wework.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.tencent.wework.api.IWWAPI;
import com.tencent.wework.api.model.BaseMessage;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes11.dex */
public class WWAPIImpl extends AbsWwAPIImpl {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f204123d = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Context f204124b;

    /* renamed from: c, reason: collision with root package name */
    public final SharedPreferences f204125c;

    static {
        new ArrayList<String>() { // from class: com.tencent.wework.api.WWAPIImpl.1
            {
                add("com.tencent.weworklocal");
                add("com.tencent.wework");
                add("com.tencent.wwgovernment");
            }
        };
        new ArrayList<String>() { // from class: com.tencent.wework.api.WWAPIImpl.2
            {
                add("com.tencent.wework");
            }
        };
    }

    public WWAPIImpl(Context context) {
        super(context);
        new HashMap();
        new BroadcastReceiver() { // from class: com.tencent.wework.api.WWAPIImpl.3
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                try {
                    WWAPIImpl wWAPIImpl = WWAPIImpl.this;
                    int i16 = WWAPIImpl.f204123d;
                    wWAPIImpl.getClass();
                    intent.getScheme();
                    throw null;
                } catch (Throwable unused) {
                }
            }
        };
        this.f204125c = null;
        this.f204124b = context;
        this.f204125c = context.getSharedPreferences("wxwork_wwapi_store", 0);
    }

    public static String g(byte[] bArr) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb6 = new StringBuilder(bArrDigest.length * 2);
            for (byte b16 : bArrDigest) {
                sb6.append(Integer.toHexString((b16 & 240) >>> 4));
                sb6.append(Integer.toHexString(b16 & 15));
            }
            return sb6.toString().toUpperCase();
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    @Override // com.tencent.wework.api.IWWAPI
    public boolean a(BaseMessage baseMessage, IWWAPI.WWAppType wWAppType) {
        return false;
    }

    @Override // com.tencent.wework.api.IWWAPI
    public boolean b(IWWAPI.WWAppType wWAppType) {
        if (wWAppType == IWWAPI.WWAppType.WwAppTypeDefault) {
            return h("com.tencent.wework") >= 20104;
        }
        if (wWAppType == IWWAPI.WWAppType.WwAppTypeWxwork) {
            return (h("com.tencent.wework") >= 20104) || i("wxwork");
        }
        if (wWAppType == IWWAPI.WWAppType.WwAppTypeLocal) {
            return i("wxworkgovuniform");
        }
        if (wWAppType == IWWAPI.WWAppType.WwAppTypeWxworkWithoutSaas) {
            return i("wxwork");
        }
        return false;
    }

    @Override // com.tencent.wework.api.IWWAPI
    public boolean c(IWWAPI.WWAppType wWAppType) {
        return false;
    }

    @Override // com.tencent.wework.api.IWWAPI
    public String d(IWWAPI.WWAppType wWAppType) {
        return null;
    }

    @Override // com.tencent.wework.api.IWWAPI
    public boolean e() {
        return h("com.tencent.wework") > 20104;
    }

    public final int h(String str) {
        try {
            PackageInfo packageInfo = this.f204124b.getPackageManager().getPackageInfo(str, 128);
            if (packageInfo == null) {
                return 0;
            }
            return packageInfo.versionCode;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public final boolean i(String str) {
        List<ResolveInfo> listQueryIntentActivities = this.f204124b.getPackageManager().queryIntentActivities(new Intent("com.tencent.wework.api.sharemsg", Uri.parse(str + "://jump")), 65536);
        return listQueryIntentActivities != null && listQueryIntentActivities.size() > 0 && h(listQueryIntentActivities.get(0).activityInfo.applicationInfo.packageName) >= 1030040000;
    }

    public boolean j(String str) {
        String strG;
        try {
            strG = g(this.f204124b.getPackageManager().getPackageInfo(str, 64).signatures[0].toByteArray());
        } catch (Throwable unused) {
            strG = "";
        }
        return "011A40266C8C75D181DDD8E4DDC50075".equals(strG);
    }
}

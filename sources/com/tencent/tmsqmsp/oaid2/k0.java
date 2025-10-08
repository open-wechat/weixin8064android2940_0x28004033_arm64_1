package com.tencent.tmsqmsp.oaid2;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import com.tencent.mm.plugin.appbrand.jsapi.b6;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import gl.d4;

/* loaded from: classes8.dex */
public class k0 {

    /* renamed from: a, reason: collision with root package name */
    private static final Uri f202213a = Uri.parse("content://cn.nubia.identity/identity");

    public static String a(Context context, String str) throws RemoteException {
        String string = null;
        try {
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(f202213a);
            Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call("getAAID", str, null);
            contentProviderClientAcquireUnstableContentProviderClient.close();
            if (bundleCall.getInt("code", -1) == 0) {
                string = bundleCall.getString(d4.COL_ID);
                t0.b("NubiaLog succeed:".concat(String.valueOf(string)));
            } else {
                string = bundleCall.getString(StateEvent.Name.MESSAGE);
                t0.b("NubiaLog failed:".concat(String.valueOf(string)));
            }
        } catch (Exception unused) {
        }
        return string;
    }

    public static String b(Context context) throws RemoteException {
        String string = null;
        try {
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(f202213a);
            Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(b6.NAME, null, null);
            contentProviderClientAcquireUnstableContentProviderClient.close();
            if (bundleCall.getInt("code", -1) == 0) {
                string = bundleCall.getString(d4.COL_ID);
                t0.b("NubiaLog succeed:".concat(String.valueOf(string)));
            } else {
                string = bundleCall.getString(StateEvent.Name.MESSAGE);
                t0.b("NubiaLog failed:".concat(String.valueOf(string)));
            }
        } catch (Exception unused) {
        }
        return string;
    }

    public static boolean a(Context context) throws RemoteException {
        Bundle bundleCall;
        try {
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(f202213a);
            bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call("isSupport", null, null);
            contentProviderClientAcquireUnstableContentProviderClient.close();
        } catch (Exception unused) {
        }
        if (bundleCall.getInt("code", -1) == 0) {
            t0.b("NubiaLog succeed");
            return bundleCall.getBoolean("issupport", true);
        }
        t0.b("NubiaLog failed:" + bundleCall.getString(StateEvent.Name.MESSAGE));
        return false;
    }
}

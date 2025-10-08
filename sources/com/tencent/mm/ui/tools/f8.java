package com.tencent.mm.ui.tools;

import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;

/* loaded from: classes9.dex */
public class f8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Uri f197121d;

    /* renamed from: e, reason: collision with root package name */
    public final h8 f197122e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ShareImgUI f197123f;

    public f8(ShareImgUI shareImgUI, Uri uri, h8 h8Var) {
        this.f197123f = shareImgUI;
        this.f197121d = uri;
        this.f197122e = h8Var;
    }

    public final boolean a(Uri uri) {
        if (uri == null || !nl.k.f312569q1.h() || Build.VERSION.SDK_INT < 30 || com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationInfo().targetSdkVersion < 30) {
            return false;
        }
        if (uri.toString().startsWith(MediaStore.Downloads.EXTERNAL_CONTENT_URI.toString())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "uri is Downloads file, should copy it for FLAG_GRANT_READ_URI_PERMISSION issue: " + uri, null);
            return true;
        }
        if (!uri.toString().startsWith(MediaStore.Files.getContentUri("external").toString())) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "uri is Files file, should copy it for FLAG_GRANT_READ_URI_PERMISSION issue: " + uri, null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 510
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.f8.run():void");
    }
}

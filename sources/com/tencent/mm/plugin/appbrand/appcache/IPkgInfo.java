package com.tencent.mm.plugin.appbrand.appcache;

import android.os.Parcelable;

/* loaded from: classes8.dex */
public interface IPkgInfo extends Parcelable {
    String checksumMd5();

    long lastModified();

    String pkgPath();

    int pkgVersion();
}

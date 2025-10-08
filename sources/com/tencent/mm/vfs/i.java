package com.tencent.mm.vfs;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.CancellationSignal;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Collections;
import java.util.List;
import tq4.lf;

/* loaded from: classes10.dex */
public class i extends m0 {

    /* renamed from: e */
    public final q2 f199672e;

    /* renamed from: f */
    public final List f199673f;

    /* renamed from: g */
    public final /* synthetic */ ApkCleanupFileSystem f199674g;

    public i(ApkCleanupFileSystem apkCleanupFileSystem, q2 q2Var) {
        this.f199674g = apkCleanupFileSystem;
        this.f199672e = q2Var;
        this.f199673f = Collections.singletonList(q2Var);
    }

    @Override // com.tencent.mm.vfs.m0
    public List H() {
        return this.f199673f;
    }

    @Override // com.tencent.mm.vfs.m0
    public q2 I(String str, int i16) {
        return this.f199672e;
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public void r(CancellationSignal cancellationSignal) {
        Bundle bundle;
        Iterable<x1> list = this.f199672e.list("");
        if (list == null) {
            list = Collections.emptyList();
        }
        x1 x1Var = null;
        int i16 = 0;
        x1 x1Var2 = null;
        for (x1 x1Var3 : list) {
            if (!x1Var3.f199922f) {
                String str = x1Var3.f199918b;
                boolean zEndsWith = str.endsWith(".temp");
                long j16 = x1Var3.f199921e;
                if (zEndsWith) {
                    boolean z16 = x8.f182599a;
                    if (System.currentTimeMillis() - j16 > 86400000) {
                        x1Var3.a();
                    } else {
                        if (x1Var != null) {
                            if (j16 > x1Var.f199921e) {
                                x1Var.a();
                            } else {
                                x1Var3.a();
                            }
                        }
                        x1Var = x1Var3;
                    }
                } else if (str.endsWith(".apk")) {
                    PackageInfo packageArchiveInfo = com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager().getPackageArchiveInfo(x1Var3.f199923g.z(x1Var3.f199917a, false), 128);
                    if (packageArchiveInfo != null) {
                        String str2 = packageArchiveInfo.packageName;
                        if (str2 == null || str2.equals(com.tencent.mm.sdk.platformtools.a3.f181961b)) {
                            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
                            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                                int i17 = bundle.getInt("com.tencent.mm.BuildInfo.CLIENT_VERSION");
                                int i18 = lf.f366620a;
                                if (i17 <= lf.f366626g) {
                                    x1Var3.a();
                                } else {
                                    if (x1Var2 != null) {
                                        if (i17 > i16) {
                                            x1Var2.a();
                                        } else {
                                            x1Var3.a();
                                        }
                                    }
                                    x1Var2 = x1Var3;
                                    i16 = i17;
                                }
                            }
                        } else {
                            x1Var3.a();
                        }
                    }
                    if (i16 != 0) {
                        x1Var3.a();
                    } else {
                        if (x1Var2 != null) {
                            if (j16 > x1Var2.f199921e) {
                                x1Var2.a();
                            } else {
                                x1Var3.a();
                            }
                        }
                        x1Var2 = x1Var3;
                    }
                }
            }
        }
        super.r(cancellationSignal);
    }

    @Override // com.tencent.mm.vfs.a
    public String toString() {
        return "apkClean <- " + this.f199672e;
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199674g;
    }
}

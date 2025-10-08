package com.tencent.mm.wexnet;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.File;

/* loaded from: classes6.dex */
public final class x {
    public x(kotlin.jvm.internal.i iVar) {
    }

    public final String a() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(vj0.b.f0());
        String str = File.separator;
        sb6.append(str);
        sb6.append("Xnet");
        sb6.append(str);
        sb6.append(ShareConstants.SO_PATH);
        sb6.append(str);
        sb6.append("debug");
        sb6.append(str);
        return sb6.toString();
    }

    public final String b() {
        return a3.f181960a.getFilesDir().getAbsolutePath() + File.separator + "XNetLibDebug";
    }

    public final String c() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(a3.f181960a.getFilesDir().getAbsolutePath());
        String str = File.separator;
        sb6.append(str);
        sb6.append("XNetLib");
        sb6.append(str);
        sb6.append(com.tencent.mm.sdk.platformtools.z.f182626k ? "64" : "32");
        return sb6.toString();
    }
}

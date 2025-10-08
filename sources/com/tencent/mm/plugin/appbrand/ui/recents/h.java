package com.tencent.mm.plugin.appbrand.ui.recents;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.appusage.s6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import wq4.gh0;

/* loaded from: classes8.dex */
public class h implements k {

    /* renamed from: a */
    public final /* synthetic */ gh0 f84855a;

    /* renamed from: b */
    public final /* synthetic */ s6 f84856b;

    /* renamed from: c */
    public final /* synthetic */ m f84857c;

    public h(m mVar, gh0 gh0Var, s6 s6Var) {
        this.f84857c = mVar;
        this.f84855a = gh0Var;
        this.f84856b = s6Var;
    }

    public void a(Bitmap bitmap, byte[] bArr) {
        StringBuilder sb6 = new StringBuilder("[LoadShowcaseImageTask#onLoadDone]  bitmap == null ");
        sb6.append(bitmap == null);
        sb6.append(" rightImageBytes length=");
        sb6.append(bArr != null ? bArr.length : 0);
        m2.j("AppBrandLauncherListHeaderFolderEntrance", sb6.toString(), null);
        x3.h(new g(this, bitmap, bArr));
    }
}

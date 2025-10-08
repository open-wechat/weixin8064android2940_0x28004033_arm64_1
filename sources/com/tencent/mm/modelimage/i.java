package com.tencent.mm.modelimage;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f66935d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f66936e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f66937f;

    public i(String str, HashMap map, boolean z16) {
        this.f66935d = str;
        this.f66936e = map;
        this.f66937f = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        d30.y yVar;
        String str = this.f66935d;
        byte[] bArrT0 = x8.t0(str);
        Bitmap bitmapC = null;
        HashMap map = this.f66936e;
        if (bArrT0 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnImageService", "download fail: url[%s] data is null", str);
            x3.h(new h(str, null, map, bArrT0));
            return;
        }
        try {
            bitmapC = com.tencent.mm.sdk.platformtools.x.C(bArrT0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnImageService", "download fail: url[%s] decode bitmap error[%s]", str, e16.getLocalizedMessage());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnImageService", "download finish, url[%s], do post job", str);
        if (this.f66937f) {
            x3.h(new h(str, bitmapC, map, bArrT0));
            return;
        }
        c2.da().c(str, bitmapC);
        if (map != null && (yVar = (d30.y) map.remove(str)) != null) {
            yVar.a(bitmapC, bArrT0);
        }
        Object[] objArr = new Object[1];
        if (str == null) {
            str = "null";
        }
        objArr[0] = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnImageService", "finish download post job, url[%s]", objArr);
    }
}

package com.tencent.mm.modelimage;

import android.graphics.Bitmap;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f66925d;

    /* renamed from: e, reason: collision with root package name */
    public final Bitmap f66926e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f66927f;

    /* renamed from: g, reason: collision with root package name */
    public final byte[] f66928g;

    public h(String str, Bitmap bitmap, HashMap map, byte[] bArr) {
        this.f66925d = str;
        this.f66926e = bitmap;
        this.f66927f = map;
        this.f66928g = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        d30.y yVar;
        j jVarDa = c2.da();
        String str = this.f66925d;
        Bitmap bitmap = this.f66926e;
        jVarDa.c(str, bitmap);
        HashMap map = this.f66927f;
        if (map != null && (yVar = (d30.y) map.remove(str)) != null) {
            yVar.a(bitmap, this.f66928g);
        }
        Object[] objArr = new Object[1];
        if (str == null) {
            str = "null";
        }
        objArr[0] = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnImageService", "finish download post job, url[%s]", objArr);
    }
}

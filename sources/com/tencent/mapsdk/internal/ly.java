package com.tencent.mapsdk.internal;

import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;

/* loaded from: classes11.dex */
public class ly extends mc {

    /* renamed from: b, reason: collision with root package name */
    protected String f31841b;

    private String c() {
        return this.f31841b;
    }

    @Override // com.tencent.mapsdk.internal.mc, com.tencent.mapsdk.internal.lu
    public final InputStream e(String str) {
        try {
            String file = new URL(str).getFile();
            if (!hr.a(file)) {
                this.f31841b = file.substring(file.lastIndexOf("/") + 1).replace("%20", " ");
            }
        } catch (MalformedURLException unused) {
        }
        return super.e(str);
    }
}

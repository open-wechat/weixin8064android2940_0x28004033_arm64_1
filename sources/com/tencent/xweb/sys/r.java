package com.tencent.xweb.sys;

import android.webkit.WebStorage;
import gg5.w3;

/* loaded from: classes6.dex */
public class r implements zf5.e {

    /* renamed from: a, reason: collision with root package name */
    public final WebStorage f204561a;

    public r() {
        w3.c("SysWebStorage", "SysWebStorage, Default.");
        this.f204561a = WebStorage.getInstance();
    }

    @Override // zf5.e
    public void a() {
        this.f204561a.deleteAllData();
    }

    @Override // zf5.e
    public void b(String str) {
        this.f204561a.deleteOrigin(str);
    }

    public r(WebStorage webStorage) {
        this.f204561a = webStorage;
    }
}

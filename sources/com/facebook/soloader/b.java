package com.facebook.soloader;

import java.io.File;

/* loaded from: classes11.dex */
public class b extends r {

    /* renamed from: h, reason: collision with root package name */
    public final File f25629h;

    /* renamed from: i, reason: collision with root package name */
    public final int f25630i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f25631m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, s sVar) {
        super(cVar, sVar);
        this.f25631m = cVar;
        this.f25629h = new File(cVar.f25677c.getApplicationInfo().nativeLibraryDir);
        this.f25630i = cVar.f25632h;
    }
}

package com.tencent.mm.vfs;

import java.io.File;

/* loaded from: classes10.dex */
public class g4 implements j65.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ File f199637d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h4 f199638e;

    public g4(h4 h4Var, File file) {
        this.f199638e = h4Var;
        this.f199637d = file;
    }

    @Override // j65.j
    public Object d(Object obj) {
        return this.f199638e.H(new File(this.f199637d, (String) obj));
    }
}

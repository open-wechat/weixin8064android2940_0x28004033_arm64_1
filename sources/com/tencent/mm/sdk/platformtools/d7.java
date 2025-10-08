package com.tencent.mm.sdk.platformtools;

import java.io.FileNotFoundException;
import java.io.OutputStream;

/* loaded from: classes6.dex */
public class d7 extends e7 {

    /* renamed from: d, reason: collision with root package name */
    public final String f182034d;

    public d7(String str) {
        super(null, null, null);
        this.f182034d = str;
    }

    @Override // com.tencent.mm.sdk.platformtools.e7
    public void a() {
        com.tencent.mm.vfs.w6.h(this.f182034d);
    }

    @Override // com.tencent.mm.sdk.platformtools.e7
    public OutputStream b() {
        try {
            return com.tencent.mm.vfs.w6.L(this.f182034d, false);
        } catch (FileNotFoundException e16) {
            m2.s("MicroMsg.ScopedStorageUtil", "VFSFileOp openWrite fail: " + e16.getMessage(), null);
            return null;
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.e7
    public void c() {
    }
}

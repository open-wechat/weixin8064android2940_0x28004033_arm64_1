package com.tencent.mm.sdk.platformtools;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes6.dex */
public class b7 extends c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f181993a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean[] f181994b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c7 f181995c;

    public b7(String str, boolean[] zArr, c7 c7Var) {
        this.f181993a = str;
        this.f181994b = zArr;
        this.f181995c = c7Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.c7
    public void a(e7 e7Var) {
        super.a(e7Var);
        this.f181994b[0] = false;
        c7 c7Var = this.f181995c;
        if (c7Var != null) {
            c7Var.a(e7Var);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.c7
    public void b(e7 e7Var) throws IOException {
        OutputStream outputStreamB;
        try {
            outputStreamB = e7Var.b();
            try {
            } finally {
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.ScopedStorageUtil", e16, "copyFile fail", new Object[0]);
            a(e7Var);
        }
        if (outputStreamB == null) {
            throw new IOException("Open file fail");
        }
        com.tencent.mm.vfs.u6 u6Var = new com.tencent.mm.vfs.u6(this.f181993a);
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i16 = u6Var.read(bArr);
                if (-1 == i16) {
                    break;
                } else {
                    outputStreamB.write(bArr, 0, i16);
                }
            }
            e7Var.c();
            this.f181994b[0] = true;
            u6Var.close();
            outputStreamB.close();
            c7 c7Var = this.f181995c;
            if (c7Var != null) {
                c7Var.b(e7Var);
            }
        } finally {
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.c7
    public boolean c() {
        return true;
    }
}

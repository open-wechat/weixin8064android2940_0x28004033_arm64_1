package com.tencent.mm.plugin.webview.luggage;

import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.InputStream;
import java.io.PipedOutputStream;

/* loaded from: classes8.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f172683d;

    public z(a0 a0Var) {
        this.f172683d = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        a0 a0Var = this.f172683d;
        InputStream inputStreamF = null;
        try {
            try {
                inputStreamF = w6.F(a0Var.f172104d.f172089h);
                PipedOutputStream pipedOutputStream = a0Var.f172105e;
                byte[] bArr = new byte[1024];
                while (true) {
                    int i16 = inputStreamF.read(bArr);
                    if (i16 == -1) {
                        break;
                    } else {
                        pipedOutputStream.write(bArr, 0, i16);
                    }
                }
                inputStreamF.close();
            } catch (Exception unused) {
                if (inputStreamF != null) {
                    inputStreamF.close();
                }
            } catch (Throwable th6) {
                if (inputStreamF != null) {
                    try {
                        inputStreamF.close();
                    } catch (Exception unused2) {
                        throw th6;
                    }
                }
                a0Var.f172105e.close();
                throw th6;
            }
            a0Var.f172105e.close();
        } catch (Exception unused3) {
        }
    }
}

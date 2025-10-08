package com.tencent.mm.plugin.appbrand.keylogger;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a7;
import java.io.BufferedWriter;
import java.io.IOException;

/* loaded from: classes6.dex */
public class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f79274d;

    /* renamed from: e */
    public final /* synthetic */ Object[] f79275e;

    /* renamed from: f */
    public final /* synthetic */ String f79276f;

    /* renamed from: g */
    public final /* synthetic */ f0 f79277g;

    public c0(f0 f0Var, String str, Object[] objArr, String str2) {
        this.f79277g = f0Var;
        this.f79274d = str;
        this.f79275e = objArr;
        this.f79276f = str2;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        BufferedWriter bufferedWriter;
        String str = String.format(this.f79274d, this.f79275e);
        f0 f0Var = this.f79277g;
        f0Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strD = f0Var.d(jCurrentTimeMillis);
        BufferedWriter bufferedWriter2 = null;
        String str2 = x8.K0(strD) ? null : String.format("%s%s_%s_%s.keylog", strD, this.f79276f, f0.f79281a.format(Long.valueOf(jCurrentTimeMillis)), com.tencent.mm.app.z.f51272c);
        if (x8.K0(str2)) {
            return;
        }
        try {
            try {
                try {
                    bufferedWriter = new BufferedWriter(new a7(str2, true));
                    try {
                        bufferedWriter.write(str);
                        bufferedWriter.newLine();
                        bufferedWriter.flush();
                        bufferedWriter.close();
                    } catch (IOException e16) {
                        e = e16;
                        bufferedWriter2 = bufferedWriter;
                        m2.s("MicroMsg.DefaultKeyStepLogger", "appendLog exp:%s", e.getLocalizedMessage());
                        if (bufferedWriter2 != null) {
                            bufferedWriter2.close();
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException e17) {
                    e = e17;
                }
            } catch (IOException unused2) {
            }
        } catch (Throwable th7) {
            th = th7;
            bufferedWriter = bufferedWriter2;
        }
    }
}

package com.tencent.matrix.resource;

import java.io.File;

/* loaded from: classes11.dex */
public class w implements Runnable {
    public w(x xVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        File[] fileArrListFiles;
        ei.k kVar = ei.k.f221376e;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (kVar.b().exists() && kVar.b().isDirectory() && (fileArrListFiles = kVar.b().listFiles(new ei.f(kVar, jCurrentTimeMillis))) != null) {
                for (File file : fileArrListFiles) {
                    if (file.exists()) {
                        vi.j.c("Matrix.HprofFileManager", "expired: " + file.getAbsolutePath(), new Object[0]);
                        file.delete();
                    }
                }
            }
        } catch (Throwable th6) {
            vi.j.d("Matrix.HprofFileManager", th6, "", new Object[0]);
        }
    }
}

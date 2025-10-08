package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

/* loaded from: classes11.dex */
public abstract class j8 {
    public static File a(Context context) {
        File dir = context.getDir("threadstack_shinker", 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    public static void b(Context context, ih.a aVar) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(a(context), "ignored_patterns")));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return;
                    } else {
                        String strTrim = line.trim();
                        aVar.a(strTrim);
                        com.tencent.mm.app.b5.e("MicroMsg.ThreadStackShinkerWrapper", "Pattern %s was loaded into config.", strTrim);
                    }
                } finally {
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.app.b5.d("MicroMsg.ThreadStackShinkerWrapper", th6, "Fail to load ignored creator so patterns.", new Object[0]);
        }
    }
}

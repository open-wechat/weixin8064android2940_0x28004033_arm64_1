package qc5;

import java.io.File;
import java.io.IOException;

/* loaded from: classes11.dex */
public abstract class a {
    public static boolean a(String str) throws Throwable {
        if (!new File(str).exists()) {
            return true;
        }
        try {
            boolean zA = rc5.a.a(str);
            if (!zA) {
                vc5.g.b("BootScriptChecker found no-elf file : " + str);
            }
            return zA;
        } catch (IOException e16) {
            vc5.g.e(e16);
            return true;
        }
    }

    public static boolean b(String str) {
        File file = new File(str);
        if (!file.exists() || file.length() > 51200) {
            return true;
        }
        try {
            String str2 = new String(rc5.a.b(file.getAbsolutePath()));
            boolean zContains = str2.contains("applypatch ");
            vc5.g.c("RiskScanner", "BootScriptChecker script (" + str + ") content : \n" + str2);
            if (!zContains) {
                vc5.g.b("BootScriptChecker found unofficial file : " + str);
            }
            return zContains;
        } catch (Exception e16) {
            vc5.g.e(e16);
            return true;
        }
    }
}

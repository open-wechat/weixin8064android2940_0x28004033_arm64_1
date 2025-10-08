package qg;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class z {

    /* renamed from: a, reason: collision with root package name */
    public static Map f336698a;

    public static int a(Context context, String str) throws IOException {
        if (f336698a == null) {
            HashMap map = new HashMap();
            File fileJ = a0.j(context);
            String strH = a0.h(fileJ, 512000);
            if (strH == null) {
                vi.j.f("Matrix.Backtrace.WarmUp", "Read unfinished maps file failed, file size %s", Long.valueOf(fileJ.length()));
                if (fileJ.length() > 512000) {
                    fileJ.delete();
                }
            } else {
                for (String str2 : strH.split("\n")) {
                    int iLastIndexOf = str2.lastIndexOf("|");
                    if (iLastIndexOf >= 0) {
                        try {
                            map.put(str2.substring(0, iLastIndexOf), Integer.valueOf(Integer.parseInt(str2.substring(iLastIndexOf + 1))));
                        } catch (Throwable th6) {
                            vi.j.d("Matrix.Backtrace.WarmUp", th6, "", new Object[0]);
                        }
                    }
                }
            }
            f336698a = map;
        }
        Integer num = (Integer) f336698a.get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }
}

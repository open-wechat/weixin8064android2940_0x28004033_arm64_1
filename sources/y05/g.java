package y05;

import android.graphics.drawable.Drawable;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public abstract class g {
    public static Drawable a(String str, String str2) {
        com.tencent.mm.plugin.gif.b bVarA;
        if (((f) n0.c(f.class)) != null) {
            try {
                bVarA = com.tencent.mm.plugin.gif.d.c().a(str, str2);
            } catch (Throwable th6) {
                m2.n("MicroMsg.MMAnimateService", th6, "", new Object[0]);
                bVarA = null;
            }
            if (bVarA instanceof Drawable) {
                return bVarA;
            }
        }
        return null;
    }
}

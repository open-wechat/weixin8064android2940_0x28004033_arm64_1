package nt1;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.InputStream;

/* loaded from: classes10.dex */
public abstract class e {
    public static InputStream a(Context context, String str) {
        if (context != null && !x8.K0(str)) {
            try {
                return context.getResources().openRawResource(context.getResources().getIdentifier(str.split("\\.")[0], "drawable", context.getPackageName()));
            } catch (Exception e16) {
                m2.s("MicroMsg.EmojiInfoUtil", "get emoji file fail, %s", e16.getMessage());
            }
        }
        return null;
    }
}

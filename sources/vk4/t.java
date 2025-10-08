package vk4;

import android.content.Intent;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;

/* loaded from: classes.dex */
public abstract class t {
    public static Intent a(String str) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", i1.b(a3.f181960a, new r6(b(str))));
        return intent;
    }

    public static String b(String str) {
        r6 r6Var = new r6(vj0.b.m());
        if (!r6Var.H()) {
            m2.j("MicroMsg.WebJSSDKUtil", "mkdirs failed.File is exist = " + r6Var.m(), null);
        }
        if (!r6Var.m()) {
            m2.e("MicroMsg.WebJSSDKUtil", "camera storage path do not exist.(%s)", vj0.b.m());
        }
        String str2 = r6Var.o() + "/" + str + ResourcesUtils.JPG;
        m2.j("MicroMsg.WebJSSDKUtil", "get file path from capture file name : %s == %s", str, str2);
        return str2;
    }
}

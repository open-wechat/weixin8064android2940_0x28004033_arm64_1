package s03;

import android.graphics.Bitmap;
import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.security.NoSuchAlgorithmException;
import rg0.j1;
import rt.a0;
import rt.c0;

/* loaded from: classes.dex */
public class d implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) throws NoSuchAlgorithmException {
        IPCString iPCString = (IPCString) obj;
        ((com.tencent.mm.feature.avatar.w) ((a0) n0.c(a0.class))).getClass();
        String strF = b1.da().f(iPCString.f64406d, true, false);
        if (x8.K0(strF) || !w6.k(strF)) {
            ((com.tencent.mm.feature.avatar.w) ((a0) n0.c(a0.class))).getClass();
            strF = b1.da().f(iPCString.f64406d, false, false);
        }
        if (x8.K0(strF) || !w6.k(strF)) {
            m2.e("MicroMsg.IPCSyncInvokeTask_GetAvatarPath", "getAvatarFullPath file not exist", strF);
            if (x8.K0(strF)) {
                StringBuilder sb6 = new StringBuilder(128);
                sb6.append(j1.u().h());
                sb6.append("avatar/");
                String strG = rj.k.g(iPCString.f64406d.getBytes());
                sb6.append(strG.substring(0, 2));
                sb6.append('/');
                sb6.append(strG.substring(2, 4));
                sb6.append("/user_");
                sb6.append(strG);
                sb6.append(".png");
                strF = sb6.toString();
                w6.v(w6.s(strF));
            }
            Bitmap bitmapBa = ((com.tencent.mm.feature.avatar.w) ((c0) n0.c(c0.class))).Ba(iPCString.f64406d, true);
            if (bitmapBa == null) {
                m2.e("MicroMsg.IPCSyncInvokeTask_GetAvatarPath", "getHeadImage null", iPCString.f64406d);
            } else {
                try {
                    if (!com.tencent.mm.sdk.platformtools.x.z0(bitmapBa, 100, Bitmap.CompressFormat.JPEG, strF, true)) {
                        m2.e("MicroMsg.IPCSyncInvokeTask_GetAvatarPath", "save headImage failed", null);
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.IPCSyncInvokeTask_GetAvatarPath", "save headImage failed", e16);
                }
            }
        }
        String strI = w6.i(strF, false);
        new Bundle().putString(ConstantsKinda.INTENT_LITEAPP_PATH, strI);
        return new IPCString(strI);
    }
}

package nu2;

import com.tencent.mm.plugin.game.commlib.util.l;
import com.tencent.mm.plugin.game.commlib.util.m;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import du2.i;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import nt0.w1;
import rd5.t0;

/* loaded from: classes9.dex */
public abstract class c {
    public static final String a(boolean z16, String str, String str2, String str3, i downloadCallback) {
        String string;
        o.g(downloadCallback, "downloadCallback");
        h0 h0Var = new h0();
        StringBuilder sb6 = new StringBuilder("gameimgdownload_");
        StringBuilder sb7 = new StringBuilder();
        sb7.append(w1.s());
        boolean z17 = x8.f182599a;
        sb7.append(System.currentTimeMillis());
        sb6.append(z2.a(sb7.toString()));
        String string2 = sb6.toString();
        h0Var.f292782d = string2;
        if (str == null) {
            return string2;
        }
        if (z16) {
            StringBuilder sb8 = new StringBuilder("thumb_download_");
            sb8.append(z2.a(str + str2));
            string = sb8.toString();
        } else {
            StringBuilder sb9 = new StringBuilder("image_download_");
            sb9.append(z2.a(str + str2));
            string = sb9.toString();
        }
        String str4 = m.b(l.ONE_WEEK) + "image/chatroom/" + string;
        z7 z7VarA = z7.a(str4);
        String str5 = z7VarA.f199965f;
        if (str5 != null) {
            String strK = e8.k(str5, false, false);
            if (!z7VarA.f199965f.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
            m2.j("MicroMsg.ChatRoomMediaDownloader", "local cache file", null);
            downloadCallback.b(true, 0, (String) h0Var.f292782d, str4);
            return (String) h0Var.f292782d;
        }
        ((t0) t0.f344539d).g(new a(h0Var, z16, str, str4, str2, new b(downloadCallback, str4)));
        return (String) h0Var.f292782d;
    }
}

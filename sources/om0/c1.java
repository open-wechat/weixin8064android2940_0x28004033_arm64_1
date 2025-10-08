package om0;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.z2;
import com.tencent.mm.vfs.w6;
import rg0.j1;

/* loaded from: classes.dex */
public final class c1 {
    public c1(kotlin.jvm.internal.i iVar) {
    }

    public final String a(String file) {
        kotlin.jvm.internal.o.g(file, "file");
        if (a3.q()) {
            String str = j1.u().h() + "videoMix/";
            w6.v(str);
            return str + w6.q(file) + "_cp_video.temp";
        }
        String str2 = z2.f184811a + "tmp";
        if (!w6.k(str2)) {
            w6.v(str2);
        }
        return str2 + '/' + w6.q(file) + "_cp_video.temp";
    }
}

package nn3;

import android.graphics.Point;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public abstract class v {
    public static final t a(s checkRequest, int i16) {
        kotlin.jvm.internal.o.g(checkRequest, "checkRequest");
        t tVar = new t();
        boolean zK = w6.k(checkRequest.f312886b);
        Point point = checkRequest.f312887c;
        oh5.g gVar = i.f312863a;
        boolean z16 = false;
        if (point != null && point.x * point.y > i16) {
            z16 = true;
        }
        if (zK && z16) {
            tVar.f312892a = 1;
        } else if (zK) {
            tVar.f312892a = 2;
        } else {
            tVar.f312892a = 3;
        }
        m2.j("MicroMsg.AiScanImageCDNCheckHelper", "checkImageValid imageSrc: %s, compressType: %d, imageSize: %s, imagePath: %s, fileExist: %s, checkResult: %s", Integer.valueOf(checkRequest.f312885a), Integer.valueOf(checkRequest.f312890f), checkRequest.f312887c, checkRequest.f312886b, Boolean.valueOf(zK), Integer.valueOf(tVar.f312892a));
        return tVar;
    }
}

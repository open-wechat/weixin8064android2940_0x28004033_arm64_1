package mg;

import com.github.henryye.nativeiv.BaseImageDecodeService;
import fg.f0;
import hg.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import lg.e;
import ph5.c0;

/* loaded from: classes8.dex */
public abstract class d {
    public static final void a(com.tencent.magicbrush.a aVar, String message) {
        o.g(aVar, "<this>");
        o.g(message, "message");
        if (aVar.f30049p) {
            i.b("MagicBrush", message, new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(com.tencent.magicbrush.a r8) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mg.d.b(com.tencent.magicbrush.a):void");
    }

    public static final void c(com.tencent.magicbrush.a aVar) {
        o.g(aVar, "<this>");
        f0 f0Var = aVar.f30041h;
        if (!f0Var.f228805a) {
            if (f0Var.f228809e == null) {
                a(aVar, "ImageHandler invalid, BindingImage can not use. BE CAUTIOUS!");
                return;
            }
            return;
        }
        BaseImageDecodeService baseImageDecodeService = new BaseImageDecodeService();
        baseImageDecodeService.addImageStreamFetcher(new e(), false);
        List list = f0Var.f228806b;
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            x7.c cVar = (x7.c) obj;
            boolean z16 = true;
            if (i16 != ((ArrayList) list).size() - 1) {
                z16 = false;
            }
            baseImageDecodeService.addImageStreamFetcher(cVar, z16);
            i16 = i17;
        }
        w7.i iVar = f0Var.f228807c;
        if (iVar != null) {
            baseImageDecodeService.setKvReportDelegate(iVar);
        }
        u7.b bVar = f0Var.f228808d;
        if (bVar != null) {
            o.d(bVar);
            baseImageDecodeService.setBitmapDecodeSlave(bVar);
        }
        f0Var.f228809e = baseImageDecodeService;
    }
}

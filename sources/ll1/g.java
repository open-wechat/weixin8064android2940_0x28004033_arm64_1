package ll1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import lh4.k;
import lh4.y;
import ph5.d0;
import rd5.t0;

/* loaded from: classes6.dex */
public abstract class g {
    public static final void a(List resUrlList, String host, String documentUrl) {
        o.g(resUrlList, "resUrlList");
        o.g(host, "host");
        o.g(documentUrl, "documentUrl");
        ArrayList arrayList = new ArrayList(d0.q(resUrlList, 10));
        Iterator it = resUrlList.iterator();
        while (it.hasNext()) {
            arrayList.add(new d((String) it.next()));
        }
        b(arrayList, host, documentUrl);
    }

    public static final void b(List list, String str, String str2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            String strO = com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.o(str, dVar.f298681a);
            k kVar = y.I;
            if (!y.P.M(strO)) {
                ((t0) t0.f344539d).g(new f(dVar, strO, str, str2));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:298:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0331  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean c(boolean r40, boolean r41, com.tencent.mm.vfs.r6 r42, fl1.o r43, fl1.o r44, java.lang.String r45, java.util.HashMap r46) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ll1.g.c(boolean, boolean, com.tencent.mm.vfs.r6, fl1.o, fl1.o, java.lang.String, java.util.HashMap):boolean");
    }
}

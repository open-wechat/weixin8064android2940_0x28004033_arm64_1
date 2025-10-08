package iy2;

import com.tencent.mm.app.m0;
import java.util.ArrayList;
import java.util.List;
import wq4.mr4;

/* loaded from: classes9.dex */
public abstract class f {
    public static void a(List list) {
        ArrayList arrayList = (ArrayList) m0.b();
        if (arrayList.size() >= 1) {
            list.add(b("crash-patch-id-1", (String) arrayList.get(0)));
        }
        if (arrayList.size() >= 2) {
            list.add(b("crash-patch-id-2", (String) arrayList.get(1)));
        }
        if (arrayList.size() >= 3) {
            list.add(b("crash-patch-id-3", (String) arrayList.get(2)));
        }
    }

    public static mr4 b(String str, String str2) {
        mr4 mr4Var = new mr4();
        mr4Var.f405113d = str;
        mr4Var.f405114e = str2;
        return mr4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0111 A[Catch: all -> 0x012b, LOOP:0: B:74:0x010b->B:76:0x0111, LOOP_END, TRY_LEAVE, TryCatch #2 {all -> 0x012b, blocks: (B:56:0x0034, B:61:0x008b, B:65:0x009c, B:69:0x00dc, B:71:0x00ff, B:73:0x0107, B:74:0x010b, B:76:0x0111), top: B:85:0x0034 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.LinkedList c() {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iy2.f.c():java.util.LinkedList");
    }
}

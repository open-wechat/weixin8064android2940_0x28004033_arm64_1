package p64;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes10.dex */
public final class b {
    public b(kotlin.jvm.internal.i iVar) {
    }

    public final int a(long j16, List list) {
        kotlin.jvm.internal.o.g(list, "list");
        int size = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                i16 = -1;
                break;
            }
            if (((e64.n1) list.get(i16)).f219255m == j16) {
                break;
            }
            i16++;
        }
        m2.j("MicroMsg.TextStatus.HistoryItemLoader", "getIndexByKey: index=" + i16 + ", key=" + j16 + ", listSize=" + list.size(), null);
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0228  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(long r20, android.content.Context r22) {
        /*
            Method dump skipped, instructions count: 653
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p64.b.b(long, android.content.Context):void");
    }
}

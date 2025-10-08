package j42;

import com.tencent.mm.autogen.events.FinderExposeInfoChangeEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.platformtools.m2;
import dl.eb;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ud2;
import wq4.xw0;

/* loaded from: classes2.dex */
public abstract class v {
    /* JADX WARN: Removed duplicated region for block: B:40:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String a(wq4.xw0 r2, android.content.Context r3, int r4) throws android.content.res.Resources.NotFoundException {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r3, r0)
            if (r2 == 0) goto Lf
            r0 = 11
            java.lang.String r0 = r2.getString(r0)
            if (r0 != 0) goto L11
        Lf:
            java.lang.String r0 = ""
        L11:
            int r1 = r0.length()
            if (r1 != 0) goto L19
            r1 = 1
            goto L1a
        L19:
            r1 = 0
        L1a:
            if (r1 == 0) goto L50
            long r0 = (long) r4
            java.lang.String r4 = com.tencent.mm.plugin.finder.assist.w2.h(r0)
            if (r2 == 0) goto L3b
            r0 = 2
            java.lang.String r2 = r2.getString(r0)
            if (r2 == 0) goto L3b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            if (r2 != 0) goto L4f
        L3b:
            android.content.res.Resources r2 = r3.getResources()
            r3 = 2131761612(0x7f1019cc, float:1.9154278E38)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r2 = r2.getString(r3, r4)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.o.f(r2, r3)
        L4f:
            r0 = r2
        L50:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j42.v.a(wq4.xw0, android.content.Context, int):java.lang.String");
    }

    public static final boolean b(xw0 xw0Var) {
        return !kotlin.jvm.internal.o.b(" ", xw0Var != null ? xw0Var.getString(11) : null);
    }

    public static final boolean c(long j16) {
        return (j16 & 1) != 1;
    }

    public static final void d(FinderItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderExposeInfoChangeEvent finderExposeInfoChangeEvent = new FinderExposeInfoChangeEvent();
        long j16 = it.field_id;
        eb ebVar = finderExposeInfoChangeEvent.f51620g;
        ebVar.f212693a = j16;
        ebVar.f212695c = it.getCommentCount();
        finderExposeInfoChangeEvent.e();
    }

    public static final void e(LinkedList commentList, long j16, long j17, String clientId) {
        kotlin.jvm.internal.o.g(commentList, "commentList");
        kotlin.jvm.internal.o.g(clientId, "clientId");
        int i16 = -1;
        if (j17 != 0) {
            Iterator it = commentList.iterator();
            int i17 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((FinderCommentInfo) it.next()).getCommentId() == j17) {
                    i16 = i17;
                    break;
                }
                i17++;
            }
        } else {
            Iterator it5 = commentList.iterator();
            int i18 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (kotlin.jvm.internal.o.b(((FinderCommentInfo) it5.next()).getClient_id(), clientId)) {
                    i16 = i18;
                    break;
                }
                i18++;
            }
        }
        if (i16 >= 0) {
            commentList.remove(i16);
            m2.j("FinderActivityExt", "update expose commentList, remove at " + i16, null);
            FinderExposeInfoChangeEvent finderExposeInfoChangeEvent = new FinderExposeInfoChangeEvent();
            eb ebVar = finderExposeInfoChangeEvent.f51620g;
            ebVar.f212693a = j16;
            ud2 ud2Var = new ud2();
            ud2Var.set(0, commentList);
            ebVar.f212694b = ud2Var;
            finderExposeInfoChangeEvent.e();
        }
    }
}

package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ry {
    public ry(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a() {
        /*
            r5 = this;
            qb2.nc r0 = qb2.nc.f334681a
            ni0.s r0 = r0.q0()
            r1 = 0
            if (r0 == 0) goto L57
            sh0.u r0 = r0.G1
            if (r0 == 0) goto L57
            vh0.g r0 = r0.f356127b
            if (r0 == 0) goto L57
            java.util.HashMap r0 = r0.f381691k
            java.util.Collection r0 = r0.values()
            java.lang.String r2 = "<get-values>(...)"
            kotlin.jvm.internal.o.f(r0, r2)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r2 = r0 instanceof java.util.Collection
            if (r2 == 0) goto L2c
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L2c
            goto L57
        L2c:
            java.util.Iterator r0 = r0.iterator()
        L30:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L57
            java.lang.Object r2 = r0.next()
            vh0.r r2 = (vh0.r) r2
            int r3 = r2.f381743b
            r4 = 1
            if (r3 == 0) goto L53
            java.lang.String r2 = r2.f381744c
            if (r2 == 0) goto L4e
            int r2 = r2.length()
            if (r2 != 0) goto L4c
            goto L4e
        L4c:
            r2 = r1
            goto L4f
        L4e:
            r2 = r4
        L4f:
            if (r2 != 0) goto L53
            r2 = r4
            goto L54
        L53:
            r2 = r1
        L54:
            if (r2 == 0) goto L30
            r1 = r4
        L57:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.ry.a():boolean");
    }

    public final boolean b(Context context, tb2.e buContext) {
        Object next;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        List list = ((zd2.d4) buContext.a(zd2.d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next).f422719a, ((zd2.v0) buContext.a(zd2.v0.class)).k5())) {
                    break;
                }
            }
        }
        boolean z16 = next != null;
        boolean zP4 = ((zd2.d4) buContext.a(zd2.d4.class)).p4();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVideoDefinitionWidget", "showCustomerVideoLevel linking:" + z16 + ",linkWait:" + zP4, null);
        if (z16 || zP4) {
            tw4.u7.b(context, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.egv));
            return false;
        }
        boolean z17 = ((zd2.v0) buContext.a(zd2.v0.class)).L4 != 0;
        boolean zS = com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a);
        if (!z17 && zS) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVideoDefinitionWidget", "anchor pause live:" + z17 + ",networkEnable:" + zS + '!', null);
        tw4.u7.b(context, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.egu));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final vh0.r c(boolean r9) {
        /*
            r8 = this;
            qb2.nc r0 = qb2.nc.f334681a
            ni0.s r0 = r0.q0()
            r1 = 0
            if (r0 == 0) goto Lc
            sh0.u r0 = r0.G1
            goto Ld
        Lc:
            r0 = r1
        Ld:
            if (r0 == 0) goto L1a
            vh0.g r2 = r0.f356127b
            if (r2 == 0) goto L1a
            int r3 = r0.f356130e
            vh0.r r2 = r2.g(r3)
            goto L1b
        L1a:
            r2 = r1
        L1b:
            if (r9 == 0) goto Lae
            r9 = 1
            r3 = 0
            if (r0 == 0) goto L50
            vh0.g r4 = r0.f356127b
            if (r4 == 0) goto L50
            wq4.rz3 r4 = r4.f381695o
            if (r4 == 0) goto L50
            java.util.LinkedList r4 = r4.f409431m
            if (r4 == 0) goto L50
            java.util.Iterator r4 = r4.iterator()
        L31:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L48
            java.lang.Object r5 = r4.next()
            r6 = r5
            wq4.ps r6 = (wq4.ps) r6
            int r6 = r6.f407600o
            if (r6 != r9) goto L44
            r6 = r9
            goto L45
        L44:
            r6 = r3
        L45:
            if (r6 == 0) goto L31
            goto L49
        L48:
            r5 = r1
        L49:
            wq4.ps r5 = (wq4.ps) r5
            if (r5 == 0) goto L50
            java.lang.String r4 = r5.f407593e
            goto L51
        L50:
            r4 = r1
        L51:
            if (r4 != 0) goto L55
            java.lang.String r4 = ""
        L55:
            if (r2 == 0) goto L5a
            int r5 = r2.f381743b
            goto L5b
        L5a:
            r5 = r3
        L5b:
            if (r0 == 0) goto L9b
            vh0.g r0 = r0.f356127b
            if (r0 == 0) goto L9b
            java.util.HashMap r0 = r0.f381691k
            if (r0 == 0) goto L9b
            java.util.Collection r0 = r0.values()
            if (r0 == 0) goto L9b
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L71:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L9b
            java.lang.Object r6 = r0.next()
            vh0.r r6 = (vh0.r) r6
            int r7 = r6.f381743b
            if (r7 <= r5) goto L71
            java.lang.String r7 = r6.f381744c
            if (r7 == 0) goto L8e
            int r7 = r7.length()
            if (r7 != 0) goto L8c
            goto L8e
        L8c:
            r7 = r3
            goto L8f
        L8e:
            r7 = r9
        L8f:
            if (r7 != 0) goto L71
            java.lang.String r7 = r6.f381742a
            boolean r7 = kotlin.jvm.internal.o.b(r7, r4)
            if (r7 != 0) goto L71
            r2 = r6
            goto L71
        L9b:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "heightest level:"
            r9.<init>(r0)
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            java.lang.String r0 = "FinderLiveVideoDefinitionWidget"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r9, r1)
        Lae:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.ry.c(boolean):vh0.r");
    }
}

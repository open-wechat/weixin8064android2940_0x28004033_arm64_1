package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.autogen.events.HomeUITabChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class f implements pp2.e9 {

    /* renamed from: a */
    public pp2.d9 f99682a;

    /* renamed from: c */
    public j9 f99684c;

    /* renamed from: f */
    public final DiscoveryFinderRedDotManager$mainUiIndexChangeListener$1 f99687f;

    /* renamed from: b */
    public int f99683b = -1;

    /* renamed from: d */
    public final androidx.lifecycle.k0 f99685d = new c(this);

    /* renamed from: e */
    public final androidx.lifecycle.k0 f99686e = new b(this);

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.extension.reddot.DiscoveryFinderRedDotManager$mainUiIndexChangeListener$1] */
    public f() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f99687f = new IListener<HomeUITabChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.extension.reddot.DiscoveryFinderRedDotManager$mainUiIndexChangeListener$1
            {
                this.__eventId = -1095690568;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                HomeUITabChangeEvent event = (HomeUITabChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (event.f51785g.f213766a == 2) {
                    return false;
                }
                pp2.c9.X(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke(), "Discovery", null, 2, null);
                return false;
            }
        };
    }

    public final boolean a(a aVar) {
        if (!kotlin.jvm.internal.o.b(aVar != null ? aVar.f99561e : null, "FinderMentionEntrance")) {
            return false;
        }
        kr2 kr2Var = aVar.f99558b;
        return (kr2Var != null && kr2Var.f403372d == 2) && !((dz0.x7) ((pp2.w8) bv4.n0.c(pp2.w8.class))).ma();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:90:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(int r11, com.tencent.mm.plugin.finder.extension.reddot.ra r12, wq4.kr2 r13) {
        /*
            r10 = this;
            if (r13 == 0) goto Lb2
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[reportDiscoveryTabRedDot] action="
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r1 = " tipsId="
            r0.append(r1)
            r1 = 0
            if (r12 == 0) goto L17
            java.lang.String r2 = r12.field_tipsId
            goto L18
        L17:
            r2 = r1
        L18:
            r0.append(r2)
            java.lang.String r2 = " path="
            r0.append(r2)
            java.lang.String r2 = r13.f403377i
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "DiscoveryFinderRedDotMgr"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            r0 = 0
            if (r12 == 0) goto L36
            wq4.lk2 r2 = r12.field_ctrInfo
            int r2 = r2.f404135e
            goto L37
        L36:
            r2 = r0
        L37:
            java.lang.String r3 = r13.f403377i
            if (r3 == 0) goto L8e
            int r4 = r3.hashCode()
            r5 = 2
            switch(r4) {
                case -58348260: goto L83;
                case 691368744: goto L6f;
                case 935133594: goto L66;
                case 1122432629: goto L5b;
                case 1882760592: goto L44;
                default: goto L43;
            }
        L43:
            goto L8e
        L44:
            java.lang.String r4 = "Discovery"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L4d
            goto L8e
        L4d:
            int r3 = r13.f403376h
            if (r3 != r5) goto L8c
            r3 = 16
            if (r2 != r3) goto L8c
            g12.g r2 = g12.g.f235098a
            r2.c()
            goto L8e
        L5b:
            java.lang.String r2 = "NearbyEntrance"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L64
            goto L8e
        L64:
            r2 = 3
            goto L8f
        L66:
            java.lang.String r2 = "FinderMentionEntrance"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L8c
            goto L8e
        L6f:
            java.lang.String r2 = "FinderLiveEntrance"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L78
            goto L8e
        L78:
            g12.g r2 = g12.g.f235098a
            boolean r2 = r2.c()
            if (r2 == 0) goto L81
            r5 = 5
        L81:
            r2 = r5
            goto L8f
        L83:
            java.lang.String r2 = "FinderEntrance"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L8c
            goto L8e
        L8c:
            r2 = 1
            goto L8f
        L8e:
            r2 = r0
        L8f:
            long r5 = (long) r2
            fk2.q2 r3 = fk2.q2.f230565a
            if (r12 == 0) goto L96
            java.lang.String r1 = r12.field_username
        L96:
            org.json.JSONObject r1 = r3.c(r1)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            java.lang.String r2 = ","
            java.lang.String r4 = ";"
            java.lang.String r9 = wk5.i0.r(r1, r2, r4, r0)
            r4 = r11
            r7 = r12
            r8 = r13
            r3.o(r4, r5, r7, r8, r9)
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.f.b(int, com.tencent.mm.plugin.finder.extension.reddot.ra, wq4.kr2):void");
    }
}

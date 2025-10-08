package cd4;

import com.tencent.mm.sdk.event.n;

/* loaded from: classes.dex */
public class e extends n {
    public e() {
        super(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    @Override // com.tencent.mm.sdk.event.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean callback(com.tencent.mm.sdk.event.IEvent r11) {
        /*
            r10 = this;
            com.tencent.mm.autogen.events.PostSyncTaskEvent r11 = (com.tencent.mm.autogen.events.PostSyncTaskEvent) r11
            boolean r11 = com.tencent.mm.plugin.voip.model.f0.a()
            r0 = 0
            if (r11 == 0) goto Ldc
            boolean r11 = rg0.j1.a()
            if (r11 == 0) goto L1a
            rg0.j1.b()
            boolean r11 = rg0.m.s()
            if (r11 != 0) goto L1a
            r11 = 1
            goto L1b
        L1a:
            r11 = r0
        L1b:
            if (r11 == 0) goto Lc6
            boolean r11 = com.tencent.mm.plugin.voip.model.f0.a()
            if (r11 == 0) goto Lc6
            rg0.b0 r11 = rg0.j1.u()
            com.tencent.mm.storage.r2 r11 = r11.d()
            r1 = 77829(0x13005, float:1.09062E-40)
            r2 = 0
            java.lang.Object r11 = r11.l(r1, r2)
            java.lang.String r11 = (java.lang.String) r11
            if (r11 == 0) goto Lc6
            java.util.Map r11 = com.tencent.mm.plugin.voip.model.e0.b(r11)
            if (r11 == 0) goto Lc6
            int r3 = r11.size()
            if (r3 <= 0) goto Lc6
            java.util.LinkedList r3 = new java.util.LinkedList
            r3.<init>()
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
        L50:
            boolean r4 = r11.hasNext()
            if (r4 == 0) goto L9d
            java.lang.Object r4 = r11.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getValue()
            com.tencent.mm.plugin.voip.model.e0 r5 = (com.tencent.mm.plugin.voip.model.e0) r5
            if (r5 == 0) goto L50
            int r6 = r5.f166383a
            int r5 = r5.f166384b
            if (r6 > 0) goto L6c
            if (r5 <= 0) goto L96
        L6c:
            lv0.p r7 = new lv0.p
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.Object r9 = r4.getKey()
            java.lang.String r9 = (java.lang.String) r9
            r8.append(r9)
            java.lang.String r9 = ","
            r8.append(r9)
            r8.append(r6)
            r8.append(r9)
            r8.append(r5)
            java.lang.String r5 = r8.toString()
            r6 = 10166(0x27b6, float:1.4246E-41)
            r7.<init>(r6, r5)
            r3.add(r7)
        L96:
            java.lang.Object r4 = r4.getKey()
            java.lang.String r4 = (java.lang.String) r4
            goto L50
        L9d:
            boolean r11 = r3.isEmpty()
            if (r11 != 0) goto Lc6
            java.lang.Class<r53.i3> r11 = r53.i3.class
            wg0.a r11 = rg0.j1.s(r11)
            r53.i3 r11 = (r53.i3) r11
            com.tencent.mm.plugin.messenger.foundation.u1 r11 = (com.tencent.mm.plugin.messenger.foundation.u1) r11
            s53.g0 r11 = r11.Ma()
            lv0.q r4 = new lv0.q
            r4.<init>(r3)
            lv0.b0 r11 = (lv0.b0) r11
            r11.f(r4)
            rg0.b0 r11 = rg0.j1.u()
            com.tencent.mm.storage.r2 r11 = r11.d()
            r11.w(r1, r2)
        Lc6:
            rg0.b0 r11 = rg0.j1.u()
            com.tencent.mm.storage.r2 r11 = r11.d()
            long r1 = com.tencent.mm.sdk.platformtools.x8.i1()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r2 = 77828(0x13004, float:1.0906E-40)
            r11.w(r2, r1)
        Ldc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cd4.e.callback(com.tencent.mm.sdk.event.IEvent):boolean");
    }
}

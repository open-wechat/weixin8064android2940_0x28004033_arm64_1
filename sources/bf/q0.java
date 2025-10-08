package bf;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class q0 implements t21.a {

    /* renamed from: d */
    public final /* synthetic */ c1 f14973d;

    public q0(c1 c1Var) {
        this.f14973d = c1Var;
    }

    @Override // t21.a
    public void N2(t21.h device) {
        kotlin.jvm.internal.o.g(device, "device");
        try {
            m2.j("MicroMsg.MediaCastDeviceManager", "[search]onUpdateDevice, " + device, null);
        } catch (Exception e16) {
            m2.e("MicroMsg.MediaCastDeviceManager", "[search]onUpdateDevice", e16);
        }
    }

    @Override // t21.a
    public void o(t21.h device) {
        kotlin.jvm.internal.o.g(device, "device");
        c1 c1Var = this.f14973d;
        c1Var.f14867c.remove(new u81.i(device));
        c1Var.f14868d.remove(new u81.i(device));
        di5.a aVar = c1Var.f14869e;
        if (aVar != null) {
            aVar.invoke();
        }
        StringBuilder sb6 = new StringBuilder("[search]onRemoveDevice, ");
        t21.c cVar = device.f360317a;
        sb6.append(cVar != null ? cVar.f360309g : null);
        m2.j("MicroMsg.MediaCastDeviceManager", sb6.toString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x007b  */
    @Override // t21.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z2(t21.h r11) {
        /*
            r10 = this;
            java.lang.String r0 = "MicroMsg.MediaCastDeviceManager"
            java.lang.String r1 = "[search]onAddDevice, "
            java.lang.String r2 = "device"
            kotlin.jvm.internal.o.g(r11, r2)
            r2 = 0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L1a
            r3.<init>(r1)     // Catch: java.lang.Exception -> L1a
            r3.append(r11)     // Catch: java.lang.Exception -> L1a
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L1a
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r2)     // Catch: java.lang.Exception -> L1a
            goto L24
        L1a:
            r3 = move-exception
            java.lang.String r4 = "[search]onAddDevice"
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            com.tencent.mm.sdk.platformtools.m2.e(r0, r4, r3)
        L24:
            bf.c1 r3 = r10.f14973d
            com.tencent.mm.sdk.platformtools.r4 r4 = r3.d()
            t21.c r5 = r11.f360317a
            r6 = 0
            if (r4 == 0) goto L3b
            if (r5 == 0) goto L35
            java.lang.String r8 = r5.f360311i
            goto L36
        L35:
            r8 = r2
        L36:
            long r8 = r4.getLong(r8, r6)
            goto L3c
        L3b:
            r8 = r6
        L3c:
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            r6 = 0
            r7 = 1
            if (r4 == 0) goto L44
            r4 = r7
            goto L45
        L44:
            r4 = r6
        L45:
            if (r4 == 0) goto L86
            java.util.ArrayList r4 = r3.f14868d
            boolean r8 = r4 instanceof java.util.Collection
            if (r8 == 0) goto L55
            boolean r8 = r4.isEmpty()
            if (r8 == 0) goto L55
        L53:
            r6 = r7
            goto L79
        L55:
            java.util.Iterator r4 = r4.iterator()
        L59:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L53
            java.lang.Object r8 = r4.next()
            u81.i r8 = (u81.i) r8
            t21.h r8 = r8.f371349a
            t21.c r8 = r8.f360317a
            kotlin.jvm.internal.o.d(r8)
            java.lang.String r8 = r8.f360311i
            kotlin.jvm.internal.o.d(r5)
            java.lang.String r9 = r5.f360311i
            boolean r8 = kotlin.jvm.internal.o.b(r8, r9)
            if (r8 == 0) goto L59
        L79:
            if (r6 == 0) goto Lc4
            java.util.ArrayList r4 = r3.f14868d
            u81.i r6 = new u81.i
            r6.<init>(r11)
            r4.add(r6)
            goto Lc4
        L86:
            java.util.ArrayList r4 = r3.f14867c
            boolean r8 = r4 instanceof java.util.Collection
            if (r8 == 0) goto L94
            boolean r8 = r4.isEmpty()
            if (r8 == 0) goto L94
        L92:
            r6 = r7
            goto Lb8
        L94:
            java.util.Iterator r4 = r4.iterator()
        L98:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L92
            java.lang.Object r8 = r4.next()
            u81.i r8 = (u81.i) r8
            t21.h r8 = r8.f371349a
            t21.c r8 = r8.f360317a
            kotlin.jvm.internal.o.d(r8)
            java.lang.String r8 = r8.f360311i
            kotlin.jvm.internal.o.d(r5)
            java.lang.String r9 = r5.f360311i
            boolean r8 = kotlin.jvm.internal.o.b(r8, r9)
            if (r8 == 0) goto L98
        Lb8:
            if (r6 == 0) goto Lc4
            java.util.ArrayList r4 = r3.f14867c
            u81.i r6 = new u81.i
            r6.<init>(r11)
            r4.add(r6)
        Lc4:
            di5.a r11 = r3.f14869e
            if (r11 == 0) goto Lcb
            r11.invoke()
        Lcb:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r1)
            if (r5 == 0) goto Ld5
            java.lang.String r1 = r5.f360309g
            goto Ld6
        Ld5:
            r1 = r2
        Ld6:
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r11, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.q0.z2(t21.h):void");
    }
}

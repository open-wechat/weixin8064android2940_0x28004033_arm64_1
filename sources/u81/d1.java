package u81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class d1 implements t21.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f371333d;

    public d1(k1 k1Var) {
        this.f371333d = k1Var;
    }

    @Override // t21.a
    public void N2(t21.h device) {
        kotlin.jvm.internal.o.g(device, "device");
        try {
            m2.j("MicroMsg.VideoCast.VideoCastDeviceManager", "onUpdateDevice: " + device, null);
        } catch (Exception e16) {
            m2.e("MicroMsg.VideoCast.VideoCastDeviceManager", "onUpdateDevice", e16);
        }
    }

    @Override // t21.a
    public void o(t21.h device) {
        kotlin.jvm.internal.o.g(device, "device");
        k1 k1Var = this.f371333d;
        k1Var.f371372d.remove(new i(device));
        k1Var.f371373e.remove(new i(device));
        di5.a aVar = k1Var.f371374f;
        if (aVar != null) {
            aVar.invoke();
        }
        StringBuilder sb6 = new StringBuilder("onRemoveDevice: ");
        t21.c cVar = device.f360317a;
        sb6.append(cVar != null ? cVar.f360309g : null);
        m2.j("MicroMsg.VideoCast.VideoCastDeviceManager", sb6.toString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    @Override // t21.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z2(t21.h r11) {
        /*
            r10 = this;
            java.lang.String r0 = "MicroMsg.VideoCast.VideoCastDeviceManager"
            java.lang.String r1 = "onAddDevice: "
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
            java.lang.String r4 = "onAddDevice"
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            com.tencent.mm.sdk.platformtools.m2.e(r0, r4, r3)
        L24:
            com.tencent.mm.sdk.platformtools.r4 r3 = com.tencent.mm.sdk.platformtools.r4.G()
            t21.c r4 = r11.f360317a
            if (r4 == 0) goto L2f
            java.lang.String r5 = r4.f360311i
            goto L30
        L2f:
            r5 = r2
        L30:
            r6 = 0
            long r8 = r3.getLong(r5, r6)
            int r3 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            r5 = 0
            r6 = 1
            if (r3 == 0) goto L3e
            r3 = r6
            goto L3f
        L3e:
            r3 = r5
        L3f:
            u81.k1 r7 = r10.f371333d
            if (r3 == 0) goto L82
            java.util.ArrayList r3 = r7.f371373e
            boolean r8 = r3 instanceof java.util.Collection
            if (r8 == 0) goto L51
            boolean r8 = r3.isEmpty()
            if (r8 == 0) goto L51
        L4f:
            r5 = r6
            goto L75
        L51:
            java.util.Iterator r3 = r3.iterator()
        L55:
            boolean r8 = r3.hasNext()
            if (r8 == 0) goto L4f
            java.lang.Object r8 = r3.next()
            u81.i r8 = (u81.i) r8
            t21.h r8 = r8.f371349a
            t21.c r8 = r8.f360317a
            kotlin.jvm.internal.o.d(r8)
            java.lang.String r8 = r8.f360311i
            kotlin.jvm.internal.o.d(r4)
            java.lang.String r9 = r4.f360311i
            boolean r8 = kotlin.jvm.internal.o.b(r8, r9)
            if (r8 == 0) goto L55
        L75:
            if (r5 == 0) goto Lc0
            java.util.ArrayList r3 = r7.f371373e
            u81.i r5 = new u81.i
            r5.<init>(r11)
            r3.add(r5)
            goto Lc0
        L82:
            java.util.ArrayList r3 = r7.f371372d
            boolean r8 = r3 instanceof java.util.Collection
            if (r8 == 0) goto L90
            boolean r8 = r3.isEmpty()
            if (r8 == 0) goto L90
        L8e:
            r5 = r6
            goto Lb4
        L90:
            java.util.Iterator r3 = r3.iterator()
        L94:
            boolean r8 = r3.hasNext()
            if (r8 == 0) goto L8e
            java.lang.Object r8 = r3.next()
            u81.i r8 = (u81.i) r8
            t21.h r8 = r8.f371349a
            t21.c r8 = r8.f360317a
            kotlin.jvm.internal.o.d(r8)
            java.lang.String r8 = r8.f360311i
            kotlin.jvm.internal.o.d(r4)
            java.lang.String r9 = r4.f360311i
            boolean r8 = kotlin.jvm.internal.o.b(r8, r9)
            if (r8 == 0) goto L94
        Lb4:
            if (r5 == 0) goto Lc0
            java.util.ArrayList r3 = r7.f371372d
            u81.i r5 = new u81.i
            r5.<init>(r11)
            r3.add(r5)
        Lc0:
            di5.a r11 = r7.f371374f
            if (r11 == 0) goto Lc7
            r11.invoke()
        Lc7:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r1)
            if (r4 == 0) goto Ld1
            java.lang.String r1 = r4.f360309g
            goto Ld2
        Ld1:
            r1 = r2
        Ld2:
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r11, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u81.d1.z2(t21.h):void");
    }
}

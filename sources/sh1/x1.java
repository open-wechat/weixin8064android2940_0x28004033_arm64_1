package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;
import java.util.List;

/* loaded from: classes7.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f356438d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356439e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(List list, CreatePackageUI createPackageUI) {
        super(1);
        this.f356438d = list;
        this.f356439e = createPackageUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004c A[EDGE_INSN: B:27:0x004c->B:20:0x004c BREAK  A[LOOP:0: B:3:0x000f->B:30:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[LOOP:0: B:3:0x000f->B:30:?, LOOP_END, SYNTHETIC] */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            java.util.List r1 = (java.util.List) r1
            java.lang.String r2 = "deviceList"
            kotlin.jvm.internal.o.g(r1, r2)
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r2 = r1.hasNext()
            r3 = 1
            r4 = 0
            java.util.List r5 = r0.f356438d
            if (r2 == 0) goto L4b
            java.lang.Object r2 = r1.next()
            r6 = r2
            ih1.d r6 = (ih1.d) r6
            boolean r7 = r5 instanceof java.util.Collection
            if (r7 == 0) goto L2b
            boolean r7 = r5.isEmpty()
            if (r7 == 0) goto L2b
            goto L47
        L2b:
            java.util.Iterator r7 = r5.iterator()
        L2f:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L47
            java.lang.Object r8 = r7.next()
            ih1.d r8 = (ih1.d) r8
            java.lang.String r9 = r6.f270026f
            java.lang.String r8 = r8.f270026f
            boolean r8 = kotlin.jvm.internal.o.b(r9, r8)
            if (r8 == 0) goto L2f
            r6 = r3
            goto L48
        L47:
            r6 = 0
        L48:
            if (r6 == 0) goto Lf
            goto L4c
        L4b:
            r2 = r4
        L4c:
            ih1.d r2 = (ih1.d) r2
            r1 = 2131774340(0x7f104b84, float:1.9180093E38)
            java.lang.String r6 = "MicroMsg.CreatePackageUI"
            com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI r7 = r0.f356439e
            if (r2 != 0) goto L9a
            java.lang.Object r2 = ph5.n0.g0(r5)
            r8 = r2
            ih1.d r8 = (ih1.d) r8
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            java.lang.String r13 = "/"
            r14 = 0
            r15 = 0
            r16 = 111(0x6f, float:1.56E-43)
            r17 = 0
            ih1.d r2 = ih1.d.a(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r8 = "bound device is null, try first device="
            r5.<init>(r8)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r4)
            com.tencent.mm.ui.widget.dialog.r1 r4 = new com.tencent.mm.ui.widget.dialog.r1
            r4.<init>(r7)
            java.lang.String r1 = r7.getString(r1)
            r4.g(r1)
            r4.a(r3)
            sh1.v1 r1 = new sh1.v1
            r1.<init>(r7, r2)
            r4.b(r1)
            r4.o()
            goto Lc5
        L9a:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r8 = "find a bound device = "
            r5.<init>(r8)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r4)
            com.tencent.mm.ui.widget.dialog.r1 r4 = new com.tencent.mm.ui.widget.dialog.r1
            r4.<init>(r7)
            java.lang.String r1 = r7.getString(r1)
            r4.g(r1)
            r4.a(r3)
            sh1.w1 r1 = new sh1.w1
            r1.<init>(r7, r2)
            r4.b(r1)
            r4.o()
        Lc5:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: sh1.x1.invoke(java.lang.Object):java.lang.Object");
    }
}

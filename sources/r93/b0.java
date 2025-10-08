package r93;

import java.util.List;

/* loaded from: classes9.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f343559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f343560e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(List list, e0 e0Var) {
        super(0);
        this.f343559d = list;
        this.f343560e = e0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[LOOP:0: B:8:0x001d->B:44:?, LOOP_END, SYNTHETIC] */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r11 = this;
            java.util.List r0 = r11.f343559d
            int r1 = r0.size()
            r93.e0 r2 = r11.f343560e
            java.util.ArrayList r3 = r2.f343566g
            int r3 = r3.size()
            r4 = 1
            r5 = 0
            if (r1 != r3) goto L88
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L19
            goto L6f
        L19:
            java.util.Iterator r1 = r0.iterator()
        L1d:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L6f
            java.lang.Object r3 = r1.next()
            com.tencent.mm.plugin.multitask.model.MultiTaskInfo r3 = (com.tencent.mm.plugin.multitask.model.MultiTaskInfo) r3
            java.util.ArrayList r6 = r2.f343566g
            boolean r7 = r6 instanceof java.util.Collection
            if (r7 == 0) goto L36
            boolean r7 = r6.isEmpty()
            if (r7 == 0) goto L36
            goto L69
        L36:
            java.util.Iterator r6 = r6.iterator()
        L3a:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L69
            java.lang.Object r7 = r6.next()
            m93.a r7 = (m93.a) r7
            com.tencent.mm.plugin.multitask.model.MultiTaskInfo r8 = r7.f303648d
            java.lang.String r8 = r8.field_id
            java.lang.String r9 = r3.field_id
            boolean r8 = kotlin.jvm.internal.o.b(r8, r9)
            if (r8 == 0) goto L64
            com.tencent.mm.plugin.multitask.model.MultiTaskInfo r7 = r7.f303648d
            int r8 = r7.field_type
            int r9 = r3.field_type
            if (r8 != r9) goto L64
            long r7 = r7.field_updateTime
            long r9 = r3.field_updateTime
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 != 0) goto L64
            r7 = r4
            goto L65
        L64:
            r7 = r5
        L65:
            if (r7 == 0) goto L3a
            r3 = r4
            goto L6a
        L69:
            r3 = r5
        L6a:
            r3 = r3 ^ r4
            if (r3 == 0) goto L1d
            r1 = r4
            goto L70
        L6f:
            r1 = r5
        L70:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "refreshData needRefreshData: "
            r3.<init>(r6)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            r6 = 0
            java.lang.String r7 = "MicroMsg.MultiTask.MultiTaskMinusScreenUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r3, r6)
            if (r1 != 0) goto L88
            goto La0
        L88:
            r93.e0.J3(r2, r0, r5, r5, r5)
            com.tencent.mm.autogen.events.NotifyMulitTaskIconShowEvent r1 = new com.tencent.mm.autogen.events.NotifyMulitTaskIconShowEvent
            r1.<init>()
            int r0 = r0.size()
            if (r0 != 0) goto L97
            r5 = r4
        L97:
            r0 = r5 ^ 1
            dl.tl r2 = r1.f51894g
            r2.f214165a = r0
            r1.e()
        La0:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r93.b0.invoke():java.lang.Object");
    }
}

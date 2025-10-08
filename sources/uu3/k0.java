package uu3;

import java.util.Map;

/* loaded from: classes4.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f375864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f375865e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f375866f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f375867g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f375868h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Map f375869i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2, kotlin.jvm.internal.c0 c0Var3, kotlin.jvm.internal.c0 c0Var4, kotlin.jvm.internal.c0 c0Var5, Map map) {
        super(1);
        this.f375864d = c0Var;
        this.f375865e = c0Var2;
        this.f375866f = c0Var3;
        this.f375867g = c0Var4;
        this.f375868h = c0Var5;
        this.f375869i = map;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a0  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.String r0 = "invoke"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processOnExposedAnimations$2$2"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            org.json.JSONObject r6 = (org.json.JSONObject) r6
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "it"
            kotlin.jvm.internal.o.g(r6, r2)
            java.lang.String r2 = "name"
            java.lang.String r2 = r6.optString(r2)
            r3 = 0
            if (r2 == 0) goto L4c
            int r4 = r2.hashCode()
            switch(r4) {
                case -1659228270: goto L3f;
                case -530654603: goto L36;
                case 94842723: goto L2d;
                case 605322756: goto L24;
                default: goto L23;
            }
        L23:
            goto L4c
        L24:
            java.lang.String r4 = "background-color"
            boolean r4 = r2.equals(r4)
            if (r4 != 0) goto L48
            goto L4c
        L2d:
            java.lang.String r4 = "color"
            boolean r4 = r2.equals(r4)
            if (r4 != 0) goto L48
            goto L4c
        L36:
            java.lang.String r4 = "hover-background-color"
            boolean r4 = r2.equals(r4)
            if (r4 == 0) goto L4c
            goto L48
        L3f:
            java.lang.String r4 = "hover-color"
            boolean r4 = r2.equals(r4)
            if (r4 != 0) goto L48
            goto L4c
        L48:
            kotlin.jvm.internal.c0 r4 = r5.f375864d
            r4.f292771d = r3
        L4c:
            java.lang.String r4 = "translatex"
            boolean r4 = kotlin.jvm.internal.o.b(r2, r4)
            if (r4 != 0) goto L5e
            java.lang.String r4 = "translatey"
            boolean r4 = kotlin.jvm.internal.o.b(r2, r4)
            if (r4 == 0) goto L62
        L5e:
            kotlin.jvm.internal.c0 r4 = r5.f375865e
            r4.f292771d = r3
        L62:
            java.lang.String r4 = "scalex"
            boolean r4 = kotlin.jvm.internal.o.b(r2, r4)
            if (r4 != 0) goto L74
            java.lang.String r4 = "scaley"
            boolean r4 = kotlin.jvm.internal.o.b(r2, r4)
            if (r4 == 0) goto L78
        L74:
            kotlin.jvm.internal.c0 r4 = r5.f375866f
            r4.f292771d = r3
        L78:
            if (r2 == 0) goto La4
            int r4 = r2.hashCode()
            switch(r4) {
                case -925180581: goto L96;
                case 1384173181: goto L8c;
                case 1384173182: goto L82;
                default: goto L81;
            }
        L81:
            goto La4
        L82:
            java.lang.String r4 = "rotatey"
            boolean r4 = r2.equals(r4)
            if (r4 == 0) goto La4
            goto La0
        L8c:
            java.lang.String r4 = "rotatex"
            boolean r4 = r2.equals(r4)
            if (r4 != 0) goto La0
            goto La4
        L96:
            java.lang.String r4 = "rotate"
            boolean r4 = r2.equals(r4)
            if (r4 != 0) goto La0
            goto La4
        La0:
            kotlin.jvm.internal.c0 r4 = r5.f375867g
            r4.f292771d = r3
        La4:
            java.lang.String r4 = "alpha"
            boolean r4 = kotlin.jvm.internal.o.b(r2, r4)
            if (r4 == 0) goto Lb0
            kotlin.jvm.internal.c0 r4 = r5.f375868h
            r4.f292771d = r3
        Lb0:
            kotlin.jvm.internal.o.d(r2)
            java.util.Map r3 = r5.f375869i
            r3.put(r2, r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            oh5.f0 r6 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.k0.invoke(java.lang.Object):java.lang.Object");
    }
}

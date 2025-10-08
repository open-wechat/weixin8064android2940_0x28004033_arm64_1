package jm2;

/* loaded from: classes2.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f281187d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar) {
        super(1);
        this.f281187d = vVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r4) {
        /*
            r3 = this;
            sf2.j5 r4 = (sf2.j5) r4
            java.lang.String r0 = "it"
            kotlin.jvm.internal.o.g(r4, r0)
            boolean r0 = r4 instanceof com.tencent.mm.plugin.finder.model.BaseFinderFeed
            r1 = 0
            if (r0 == 0) goto Lf
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r4 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r4
            goto L10
        Lf:
            r4 = r1
        L10:
            if (r4 == 0) goto L1d
            b32.s1 r4 = r4.getContact()
            if (r4 == 0) goto L1d
            java.lang.String r4 = r4.O0()
            goto L1f
        L1d:
            java.lang.String r4 = ""
        L1f:
            java.lang.String r0 = "cleanFeed username:"
            java.lang.String r0 = r0.concat(r4)
            java.lang.String r2 = "Finder.FeedCleaner"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            jm2.v r0 = r3.f281187d
            jm2.x r2 = r0.f281198e
            if (r2 == 0) goto L53
            java.util.Set r2 = r2.f281232a
            boolean r2 = r2.contains(r4)
            if (r2 != 0) goto L4d
            jm2.x r0 = r0.f281199f
            if (r0 == 0) goto L47
            java.util.Set r0 = r0.f281232a
            boolean r4 = r0.contains(r4)
            if (r4 == 0) goto L45
            goto L4d
        L45:
            r4 = 0
            goto L4e
        L47:
            java.lang.String r4 = "noSeeAuthorRecorder"
            kotlin.jvm.internal.o.o(r4)
            throw r1
        L4d:
            r4 = 1
        L4e:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        L53:
            java.lang.String r4 = "followRecorder"
            kotlin.jvm.internal.o.o(r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jm2.t.invoke(java.lang.Object):java.lang.Object");
    }
}

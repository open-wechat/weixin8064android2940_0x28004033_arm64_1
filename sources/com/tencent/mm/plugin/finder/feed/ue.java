package com.tencent.mm.plugin.finder.feed;

import kotlin.coroutines.Continuation;
import wq4.la4;

/* loaded from: classes7.dex */
public final class ue extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ze f103309d;

    /* renamed from: e */
    public final /* synthetic */ la4 f103310e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue(ze zeVar, la4 la4Var, Continuation continuation) {
        super(2, continuation);
        this.f103309d = zeVar;
        this.f103310e = la4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ue(this.f103309d, this.f103310e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ue ueVar = (ue) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ueVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0038  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r9)
            float r9 = com.tencent.mm.plugin.finder.feed.ze.f105389u1
            com.tencent.mm.plugin.finder.feed.ze r9 = r8.f103309d
            java.lang.String r0 = "2"
            java.lang.String r0 = r9.L3(r0)
            java.lang.String r1 = r9.f105391d
            java.lang.String r2 = "#shareToSNS finally share url = "
            java.lang.String r2 = r2.concat(r0)
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            wq4.la4 r2 = r8.f103310e
            r4 = 3
            java.lang.String r5 = r2.getString(r4)
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L38
            int r5 = r5.length()
            if (r5 <= 0) goto L33
            r5 = r6
            goto L34
        L33:
            r5 = r7
        L34:
            if (r5 != r6) goto L38
            r5 = r6
            goto L39
        L38:
            r5 = r7
        L39:
            if (r5 == 0) goto L44
            java.lang.String r4 = r2.getString(r4)
            java.lang.String r5 = "Ksnsupload_imgurl"
            r1.putExtra(r5, r4)
        L44:
            java.lang.String r4 = "Ksnsupload_link"
            r1.putExtra(r4, r0)
            java.lang.String r0 = r2.getString(r7)
            java.lang.String r2 = "Ksnsupload_title"
            r1.putExtra(r2, r0)
            java.lang.String r0 = "Ksnsupload_type"
            r1.putExtra(r0, r6)
            android.app.Activity r9 = r9.getContext()
            java.lang.String r0 = "sns"
            java.lang.String r2 = ".ui.SnsUploadUI"
            oq4.l.j(r9, r0, r2, r1, r3)
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ue.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

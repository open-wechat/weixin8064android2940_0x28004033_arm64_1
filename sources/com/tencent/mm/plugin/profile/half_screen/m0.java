package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.ui.widget.dialog.c4;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f144733d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f144734e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f144735f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ModImageDescriptionUI f144736g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c4 f144737h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(List list, ModImageDescriptionUI modImageDescriptionUI, c4 c4Var, Continuation continuation) {
        super(2, continuation);
        this.f144735f = list;
        this.f144736g = modImageDescriptionUI;
        this.f144737h = c4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m0 m0Var = new m0(this.f144735f, this.f144736g, this.f144737h, continuation);
        m0Var.f144734e = obj;
        return m0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f144733d
            com.tencent.mm.ui.widget.dialog.c4 r2 = r8.f144737h
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L1e
            if (r1 != r4) goto L16
            java.lang.Object r0 = r8.f144734e
            kotlinx.coroutines.x0 r0 = (kotlinx.coroutines.x0) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5a
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.f144734e
            kotlinx.coroutines.x0 r9 = (kotlinx.coroutines.x0) r9
            java.util.List r1 = r8.f144735f
            if (r1 == 0) goto L5c
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r1 = r1.iterator()
        L32:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L4a
            java.lang.Object r7 = r1.next()
            com.tencent.mm.choosemsgfile.compat.MsgFile r7 = (com.tencent.mm.choosemsgfile.compat.MsgFile) r7
            if (r7 == 0) goto L43
            java.lang.String r7 = r7.f61675e
            goto L44
        L43:
            r7 = r5
        L44:
            if (r7 == 0) goto L32
            r6.add(r7)
            goto L32
        L4a:
            kotlin.jvm.internal.o.d(r2)
            r8.f144734e = r9
            r8.f144733d = r4
            com.tencent.mm.plugin.profile.half_screen.ModImageDescriptionUI r9 = r8.f144736g
            java.lang.Object r9 = com.tencent.mm.plugin.profile.half_screen.ModImageDescriptionUI.T6(r9, r2, r6, r8)
            if (r9 != r0) goto L5a
            return r0
        L5a:
            r9 = r3
            goto L5d
        L5c:
            r9 = r5
        L5d:
            if (r9 != 0) goto L69
            java.lang.String r9 = "MicroMsg.ModImageDescriptionUI"
            java.lang.String r0 = "onGetChatImage tempSelectImagePathList is null"
            com.tencent.mm.sdk.platformtools.m2.e(r9, r0, r5)
            r2.dismiss()
        L69:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.half_screen.m0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

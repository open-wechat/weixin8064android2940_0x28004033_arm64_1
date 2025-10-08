package com.tencent.mm.plugin.emoji.ui;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class i3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f92614d;

    /* renamed from: e, reason: collision with root package name */
    public int f92615e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f92616f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ EmoticonCustomCreateDirectFinderUI f92617g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(EmoticonCustomCreateDirectFinderUI emoticonCustomCreateDirectFinderUI, Continuation continuation) {
        super(2, continuation);
        this.f92617g = emoticonCustomCreateDirectFinderUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        i3 i3Var = new i3(this.f92617g, continuation);
        i3Var.f92616f = obj;
        return i3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c1  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r11.f92615e
            oh5.f0 r2 = oh5.f0.f319900a
            java.lang.String r3 = "MicroMsg.EmoticonCustomCreateDirectFinderLogic"
            r4 = 2
            r5 = 1
            com.tencent.mm.plugin.emoji.ui.EmoticonCustomCreateDirectFinderUI r6 = r11.f92617g
            r7 = 0
            if (r1 == 0) goto L2f
            if (r1 == r5) goto L27
            if (r1 != r4) goto L1f
            java.lang.Object r0 = r11.f92614d
            com.tencent.mm.plugin.emoji.ui.EmoticonCustomCreateDirectFinderUI r0 = (com.tencent.mm.plugin.emoji.ui.EmoticonCustomCreateDirectFinderUI) r0
            java.lang.Object r1 = r11.f92616f
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r12)
            goto L6b
        L1f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L27:
            java.lang.Object r1 = r11.f92616f
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r12)
            goto L4b
        L2f:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.f92616f
            r1 = r12
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            tt1.e r12 = new tt1.e
            r12.<init>(r7)
            long r8 = r6.f92456f
            java.lang.String r10 = r6.f92457g
            r11.f92616f = r1
            r11.f92615e = r5
            java.lang.Object r12 = r12.a(r8, r10, r11)
            if (r12 != r0) goto L4b
            return r0
        L4b:
            java.lang.String r12 = (java.lang.String) r12
            if (r12 == 0) goto L96
            tt1.g r8 = new tt1.g
            r8.<init>()
            tt1.f r9 = tt1.f.f366937e
            r8.f366940b = r9
            tt1.n r9 = new tt1.n
            r9.<init>(r12, r8)
            r11.f92616f = r1
            r11.f92614d = r6
            r11.f92615e = r4
            java.lang.Object r12 = r9.c(r11)
            if (r12 != r0) goto L6a
            return r0
        L6a:
            r0 = r6
        L6b:
            java.lang.String r12 = (java.lang.String) r12
            if (r12 == 0) goto L8e
            android.content.Intent r1 = new android.content.Intent
            android.content.Context r4 = r0.f92460m
            java.lang.Class<com.tencent.mm.plugin.emoji.ui.EmoticonEditorActivityDirectFinder> r8 = com.tencent.mm.plugin.emoji.ui.EmoticonEditorActivityDirectFinder.class
            r1.<init>(r4, r8)
            java.lang.String r4 = "is_video"
            r1.putExtra(r4, r5)
            java.lang.String r4 = "media_path"
            r1.putExtra(r4, r12)
            long r4 = r0.f92456f
            java.lang.String r12 = "feedId"
            r1.putExtra(r12, r4)
            r12 = 1048576(0x100000, float:1.469368E-39)
            r0.startActivityForResult(r1, r12)
        L8e:
            java.lang.String r12 = "preprocess video failed"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r12, r7)
            r12 = r2
            goto L97
        L96:
            r12 = r7
        L97:
            if (r12 != 0) goto Lb6
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "download finder video failed for feedId:"
            r12.<init>(r0)
            long r0 = r6.f92456f
            r12.append(r0)
            java.lang.String r0 = ", nonceId:"
            r12.append(r0)
            java.lang.String r0 = r6.f92457g
            r12.append(r0)
            java.lang.String r12 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r3, r12, r7)
        Lb6:
            com.tencent.mm.ui.widget.dialog.c4 r12 = r6.f92459i
            if (r12 == 0) goto Lc1
            r12.dismiss()
            r6.finish()
            return r2
        Lc1:
            java.lang.String r12 = "toast"
            kotlin.jvm.internal.o.o(r12)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emoji.ui.i3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

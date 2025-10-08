package com.tencent.mm.plugin.finder.view;

import kotlin.coroutines.Continuation;
import wq4.al2;
import wq4.hh2;

/* loaded from: classes2.dex */
public final class ve extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f125173d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderPopupBubbleView f125174e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hh2 f125175f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.extension.reddot.ra f125176g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ al2 f125177h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve(FinderPopupBubbleView finderPopupBubbleView, hh2 hh2Var, com.tencent.mm.plugin.finder.extension.reddot.ra raVar, al2 al2Var, Continuation continuation) {
        super(2, continuation);
        this.f125174e = finderPopupBubbleView;
        this.f125175f = hh2Var;
        this.f125176g = raVar;
        this.f125177h = al2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ve(this.f125174e, this.f125175f, this.f125176g, this.f125177h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ve) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0114 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0178 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01bf  */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21, types: [int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.ve.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package com.tencent.mm.ui.chatting.gallery;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f188997d;

    /* renamed from: e, reason: collision with root package name */
    public Object f188998e;

    /* renamed from: f, reason: collision with root package name */
    public int f188999f;

    /* renamed from: g, reason: collision with root package name */
    public int f189000g;

    /* renamed from: h, reason: collision with root package name */
    public int f189001h;

    /* renamed from: i, reason: collision with root package name */
    public int f189002i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f189003m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ w9 f189004n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ ga f189005o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189006p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ d74.d f189007q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9(w9 w9Var, ga gaVar, com.tencent.mm.storage.i8 i8Var, d74.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f189004n = w9Var;
        this.f189005o = gaVar;
        this.f189006p = i8Var;
        this.f189007q = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h9 h9Var = new h9(this.f189004n, this.f189005o, this.f189006p, this.f189007q, continuation);
        h9Var.f189003m = obj;
        return h9Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0118 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02e1  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 990
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.h9.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

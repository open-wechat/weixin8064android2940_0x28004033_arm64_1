package com.tencent.mm.plugin.finder.convert;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f97576d;

    /* renamed from: e */
    public Object f97577e;

    /* renamed from: f */
    public Object f97578f;

    /* renamed from: g */
    public int f97579g;

    /* renamed from: h */
    public /* synthetic */ Object f97580h;

    /* renamed from: i */
    public final /* synthetic */ kotlin.jvm.internal.f0 f97581i;

    /* renamed from: m */
    public final /* synthetic */ c75.s0 f97582m;

    /* renamed from: n */
    public final /* synthetic */ kotlinx.coroutines.x0 f97583n;

    /* renamed from: o */
    public final /* synthetic */ String f97584o;

    /* renamed from: p */
    public final /* synthetic */ kotlin.jvm.internal.f0 f97585p;

    /* renamed from: q */
    public final /* synthetic */ i f97586q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(kotlin.jvm.internal.f0 f0Var, c75.s0 s0Var, kotlinx.coroutines.x0 x0Var, String str, kotlin.jvm.internal.f0 f0Var2, i iVar, Continuation continuation) {
        super(2, continuation);
        this.f97581i = f0Var;
        this.f97582m = s0Var;
        this.f97583n = x0Var;
        this.f97584o = str;
        this.f97585p = f0Var2;
        this.f97586q = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        d dVar = new d(this.f97581i, this.f97582m, this.f97583n, this.f97584o, this.f97585p, this.f97586q, continuation);
        dVar.f97580h = obj;
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x03bf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03c7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x03c0 -> B:106:0x03c1). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r37) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 968
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

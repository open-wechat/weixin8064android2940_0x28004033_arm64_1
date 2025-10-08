package qb2;

import java.util.LinkedList;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class u6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f334985d;

    /* renamed from: e, reason: collision with root package name */
    public int f334986e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f334987f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedList f334988g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f334989h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ z52.h f334990i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6(LinkedList linkedList, String str, z52.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f334988g = linkedList;
        this.f334989h = str;
        this.f334990i = hVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.u6.a(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u6 u6Var = new u6(this.f334988g, this.f334989h, this.f334990i, continuation);
        u6Var.f334987f = obj;
        return u6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01dd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x01cc -> B:76:0x01cf). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.u6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

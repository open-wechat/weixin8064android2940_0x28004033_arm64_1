package cz4;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class o1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f207205d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f207206e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p1 f207207f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207208g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(p1 p1Var, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f207207f = p1Var;
        this.f207208g = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o1 o1Var = new o1(this.f207207f, this.f207208g, continuation);
        o1Var.f207206e = obj;
        return o1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0183  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cz4.o1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

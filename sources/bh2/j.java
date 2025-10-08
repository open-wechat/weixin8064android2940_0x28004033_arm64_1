package bh2;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f15915d;

    /* renamed from: e, reason: collision with root package name */
    public int f15916e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fc5.e f15917f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f15918g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f15919h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(fc5.e eVar, boolean z16, float f16, Continuation continuation) {
        super(2, continuation);
        this.f15917f = eVar;
        this.f15918g = z16;
        this.f15919h = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f15917f, this.f15918g, this.f15919h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f0 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bh2.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

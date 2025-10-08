package g4;

import android.view.ViewGroup;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class v1 extends vh5.k implements di5.p {

    /* renamed from: e, reason: collision with root package name */
    public Object f235955e;

    /* renamed from: f, reason: collision with root package name */
    public Object f235956f;

    /* renamed from: g, reason: collision with root package name */
    public int f235957g;

    /* renamed from: h, reason: collision with root package name */
    public int f235958h;

    /* renamed from: i, reason: collision with root package name */
    public int f235959i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f235960m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f235961n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(ViewGroup viewGroup, Continuation continuation) {
        super(2, continuation);
        this.f235961n = viewGroup;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v1 v1Var = new v1(this.f235961n, continuation);
        v1Var.f235960m = obj;
        return v1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v1) create((vk5.n) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00af -> B:29:0x00b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00b8 -> B:31:0x00bc). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 194
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g4.v1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package vk2;

import kotlin.coroutines.Continuation;
import sf2.j5;
import wk2.b4;

/* loaded from: classes3.dex */
public final class u0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f383899d;

    /* renamed from: e, reason: collision with root package name */
    public Object f383900e;

    /* renamed from: f, reason: collision with root package name */
    public Object f383901f;

    /* renamed from: g, reason: collision with root package name */
    public int f383902g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l1 f383903h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ j5 f383904i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ b4 f383905m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f383906n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(l1 l1Var, j5 j5Var, b4 b4Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f383903h = l1Var;
        this.f383904i = j5Var;
        this.f383905m = b4Var;
        this.f383906n = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u0(this.f383903h, this.f383904i, this.f383905m, this.f383906n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0138 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0157 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0295  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1030
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vk2.u0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

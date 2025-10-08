package x32;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.c40;

/* loaded from: classes4.dex */
public final class h extends vh5.l implements p {

    /* renamed from: d */
    public Object f419812d;

    /* renamed from: e */
    public Object f419813e;

    /* renamed from: f */
    public int f419814f;

    /* renamed from: g */
    public int f419815g;

    /* renamed from: h */
    public final /* synthetic */ k f419816h;

    /* renamed from: i */
    public final /* synthetic */ c40 f419817i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, c40 c40Var, Continuation continuation) {
        super(2, continuation);
        this.f419816h = kVar;
        this.f419817i = c40Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f419816h, this.f419817i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ec  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x00c7 -> B:79:0x00ca). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x32.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

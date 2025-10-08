package e95;

import di5.p;
import java.nio.ByteBuffer;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class b extends l implements p {

    /* renamed from: d */
    public Object f219903d;

    /* renamed from: e */
    public Object f219904e;

    /* renamed from: f */
    public Object f219905f;

    /* renamed from: g */
    public int f219906g;

    /* renamed from: h */
    public final /* synthetic */ c f219907h;

    /* renamed from: i */
    public final /* synthetic */ di5.l f219908i;

    /* renamed from: m */
    public final /* synthetic */ ByteBuffer f219909m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, di5.l lVar, ByteBuffer byteBuffer, Continuation continuation) {
        super(2, continuation);
        this.f219907h = cVar;
        this.f219908i = lVar;
        this.f219909m = byteBuffer;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f219907h, this.f219908i, this.f219909m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x00f8  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e95.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package rq0;

import com.tencent.maas.moviecomposing.segments.ClipSegment;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class ca extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f347848d;

    /* renamed from: e */
    public Object f347849e;

    /* renamed from: f */
    public Object f347850f;

    /* renamed from: g */
    public Object f347851g;

    /* renamed from: h */
    public int f347852h;

    /* renamed from: i */
    public final /* synthetic */ bo0.e f347853i;

    /* renamed from: m */
    public final /* synthetic */ String f347854m;

    /* renamed from: n */
    public final /* synthetic */ ClipSegment f347855n;

    /* renamed from: o */
    public final /* synthetic */ la f347856o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca(bo0.e eVar, String str, ClipSegment clipSegment, la laVar, Continuation continuation) {
        super(2, continuation);
        this.f347853i = eVar;
        this.f347854m = str;
        this.f347855n = clipSegment;
        this.f347856o = laVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ca(this.f347853i, this.f347854m, this.f347855n, this.f347856o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ca) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:227:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x024e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 649
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.ca.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

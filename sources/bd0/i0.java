package bd0;

import android.content.Context;
import android.graphics.Point;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f14289d;

    /* renamed from: e */
    public final /* synthetic */ j0 f14290e;

    /* renamed from: f */
    public final /* synthetic */ Context f14291f;

    /* renamed from: g */
    public final /* synthetic */ Point f14292g;

    /* renamed from: h */
    public final /* synthetic */ boolean f14293h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(j0 j0Var, Context context, Point point, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f14290e = j0Var;
        this.f14291f = context;
        this.f14292g = point;
        this.f14293h = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f14290e, this.f14291f, this.f14292g, this.f14293h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0279  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 829
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bd0.i0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package ql0;

import android.view.Surface;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f337925d;

    /* renamed from: e */
    public final /* synthetic */ Surface f337926e;

    /* renamed from: f */
    public final /* synthetic */ x f337927f;

    /* renamed from: g */
    public final /* synthetic */ Integer f337928g;

    /* renamed from: h */
    public final /* synthetic */ Integer f337929h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Surface surface, x xVar, Integer num, Integer num2, Continuation continuation) {
        super(2, continuation);
        this.f337926e = surface;
        this.f337927f = xVar;
        this.f337928g = num;
        this.f337929h = num2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f337926e, this.f337927f, this.f337928g, this.f337929h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0113  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ql0.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

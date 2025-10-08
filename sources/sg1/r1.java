package sg1;

import android.content.Context;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class r1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f355930d;

    /* renamed from: e, reason: collision with root package name */
    public int f355931e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s1 f355932f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ tt.c0 f355933g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Map f355934h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f355935i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(s1 s1Var, tt.c0 c0Var, Map map, Context context, Continuation continuation) {
        super(2, continuation);
        this.f355932f = s1Var;
        this.f355933g = c0Var;
        this.f355934h = map;
        this.f355935i = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r1(this.f355932f, this.f355933g, this.f355934h, this.f355935i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e5  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sg1.r1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

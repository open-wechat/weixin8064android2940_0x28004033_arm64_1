package e72;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f219552d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f219553e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f219554f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String str, d0 d0Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f219552d = str;
        this.f219553e = d0Var;
        this.f219554f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f219552d, this.f219553e, this.f219554f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1099
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e72.v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

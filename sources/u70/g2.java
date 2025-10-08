package u70;

import android.view.View;
import java.util.List;
import kotlin.coroutines.Continuation;
import wq4.i95;

/* loaded from: classes.dex */
public final class g2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f370481d;

    /* renamed from: e, reason: collision with root package name */
    public int f370482e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i95 f370483f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f370484g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k2 f370485h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f370486i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f370487m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f370488n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(i95 i95Var, String str, k2 k2Var, List list, View view, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f370483f = i95Var;
        this.f370484g = str;
        this.f370485h = k2Var;
        this.f370486i = list;
        this.f370487m = view;
        this.f370488n = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g2(this.f370483f, this.f370484g, this.f370485h, this.f370486i, this.f370487m, this.f370488n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00de  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u70.g2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

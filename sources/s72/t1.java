package s72;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.coroutines.Continuation;
import wq4.al2;
import wq4.an0;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class t1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f353322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b2 f353323e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jp1 f353324f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f353325g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f353326h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FinderObject f353327i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ al2 f353328m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ an0 f353329n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f353330o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(b2 b2Var, jp1 jp1Var, int i16, Context context, FinderObject finderObject, al2 al2Var, an0 an0Var, int i17, Continuation continuation) {
        super(2, continuation);
        this.f353323e = b2Var;
        this.f353324f = jp1Var;
        this.f353325g = i16;
        this.f353326h = context;
        this.f353327i = finderObject;
        this.f353328m = al2Var;
        this.f353329n = an0Var;
        this.f353330o = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t1(this.f353323e, this.f353324f, this.f353325g, this.f353326h, this.f353327i, this.f353328m, this.f353329n, this.f353330o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0125  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r42) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.t1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

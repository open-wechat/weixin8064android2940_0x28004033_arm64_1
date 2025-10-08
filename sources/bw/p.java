package bw;

import android.content.Context;
import com.tencent.mm.storage.i8;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f18513d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f18514e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f18515f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i8 f18516g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelimage.e0 f18517h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f18518i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f18519m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(d0 d0Var, i8 i8Var, com.tencent.mm.modelimage.e0 e0Var, Context context, String str, Continuation continuation) {
        super(2, continuation);
        this.f18515f = d0Var;
        this.f18516g = i8Var;
        this.f18517h = e0Var;
        this.f18518i = context;
        this.f18519m = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        p pVar = new p(this.f18515f, this.f18516g, this.f18517h, this.f18518i, this.f18519m, continuation);
        pVar.f18514e = obj;
        return pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0136  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bw.p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

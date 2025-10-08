package xq1;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426945d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f426946e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f426947f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b0 f426948g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.datareport.cgi.p f426949h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f426950i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(long j16, b0 b0Var, com.tencent.mm.plugin.datareport.cgi.p pVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f426947f = j16;
        this.f426948g = b0Var;
        this.f426949h = pVar;
        this.f426950i = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        w wVar = new w(this.f426947f, this.f426948g, this.f426949h, this.f426950i, continuation);
        wVar.f426946e = obj;
        return wVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00e9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ce  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xq1.w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

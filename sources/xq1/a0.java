package xq1;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f426875d;

    /* renamed from: e, reason: collision with root package name */
    public Object f426876e;

    /* renamed from: f, reason: collision with root package name */
    public int f426877f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f426878g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f426879h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b0 f426880i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.datareport.cgi.p f426881m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f426882n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(long j16, b0 b0Var, com.tencent.mm.plugin.datareport.cgi.p pVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f426879h = j16;
        this.f426880i = b0Var;
        this.f426881m = pVar;
        this.f426882n = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a0 a0Var = new a0(this.f426879h, this.f426880i, this.f426881m, this.f426882n, continuation);
        a0Var.f426878g = obj;
        return a0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x030b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0229  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 848
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xq1.a0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

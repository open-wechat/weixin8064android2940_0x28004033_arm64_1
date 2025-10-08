package at0;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f9055d;

    /* renamed from: e */
    public Object f9056e;

    /* renamed from: f */
    public int f9057f;

    /* renamed from: g */
    public /* synthetic */ Object f9058g;

    /* renamed from: h */
    public final /* synthetic */ m f9059h;

    /* renamed from: i */
    public final /* synthetic */ byte[] f9060i;

    /* renamed from: m */
    public final /* synthetic */ String f9061m;

    /* renamed from: n */
    public final /* synthetic */ String f9062n;

    /* renamed from: o */
    public final /* synthetic */ di5.l f9063o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m mVar, byte[] bArr, String str, String str2, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f9059h = mVar;
        this.f9060i = bArr;
        this.f9061m = str;
        this.f9062n = str2;
        this.f9063o = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j jVar = new j(this.f9059h, this.f9060i, this.f9061m, this.f9062n, this.f9063o, continuation);
        jVar.f9058g = obj;
        return jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00c1  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: at0.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

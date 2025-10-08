package dq4;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f215603d;

    /* renamed from: e, reason: collision with root package name */
    public long f215604e;

    /* renamed from: f, reason: collision with root package name */
    public int f215605f;

    /* renamed from: g, reason: collision with root package name */
    public Object f215606g;

    /* renamed from: h, reason: collision with root package name */
    public Object f215607h;

    /* renamed from: i, reason: collision with root package name */
    public Object f215608i;

    /* renamed from: m, reason: collision with root package name */
    public Object f215609m;

    /* renamed from: n, reason: collision with root package name */
    public Object f215610n;

    /* renamed from: o, reason: collision with root package name */
    public Object f215611o;

    /* renamed from: p, reason: collision with root package name */
    public int f215612p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f215613q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f215614r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(String str, int i16, Continuation continuation) {
        super(2, continuation);
        this.f215613q = str;
        this.f215614r = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f215613q, this.f215614r, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x01c5, code lost:
    
        r11 = r11 + 1;
        r17 = yf3.fe.f435552a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01c9, code lost:
    
        if (r21 != null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01cb, code lost:
    
        r19 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01d0, code lost:
    
        r19 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01d2, code lost:
    
        r3 = r14.f215598f;
        r13.f215606g = r6;
        r13.f215607h = r10;
        r8 = r28;
        r13.f215608i = r8;
        r13.f215609m = r5;
        r13.f215610n = r4;
        r13.f215611o = r15;
        r13.f215603d = r0;
        r13.f215605f = r2;
        r13.f215604e = r11;
        r13.f215612p = 1;
        r3 = r17.i(r18, r19, r3, r11, r13);
        r9 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01f7, code lost:
    
        if (r3 != r9) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01f9, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01fa, code lost:
    
        r24 = r0;
        r0 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x01fa -> B:63:0x01fd). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 929
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dq4.s.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

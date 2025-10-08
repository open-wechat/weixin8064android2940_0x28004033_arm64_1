package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class x4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f432122d;

    /* renamed from: e, reason: collision with root package name */
    public int f432123e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f432124f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k5 f432125g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f432126h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f432127i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f432128m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f432129n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f432130o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f432131p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v4 f432132q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f432133r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(String str, k5 k5Var, float f16, float f17, float f18, float f19, float f26, String str2, v4 v4Var, String str3, Continuation continuation) {
        super(2, continuation);
        this.f432124f = str;
        this.f432125g = k5Var;
        this.f432126h = f16;
        this.f432127i = f17;
        this.f432128m = f18;
        this.f432129n = f19;
        this.f432130o = f26;
        this.f432131p = str2;
        this.f432132q = v4Var;
        this.f432133r = str3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x4(this.f432124f, this.f432125g, this.f432126h, this.f432127i, this.f432128m, this.f432129n, this.f432130o, this.f432131p, this.f432132q, this.f432133r, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.x4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

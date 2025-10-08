package f74;

import android.content.Context;
import gf5.jx;
import gf5.nb0;
import gf5.vc0;
import java.util.List;
import kotlin.coroutines.Continuation;
import vj.la;

/* loaded from: classes9.dex */
public final class n6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f226856d;

    /* renamed from: e, reason: collision with root package name */
    public Object f226857e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f226858f;

    /* renamed from: g, reason: collision with root package name */
    public int f226859g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u7 f226860h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ jx f226861i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ vc0 f226862m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f226863n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f226864o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ byte[] f226865p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f226866q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ nb0 f226867r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Context f226868s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ la f226869t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f226870u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ di5.a f226871v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(u7 u7Var, jx jxVar, vc0 vc0Var, kotlin.jvm.internal.h0 h0Var, List list, byte[] bArr, String str, nb0 nb0Var, Context context, la laVar, boolean z16, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f226860h = u7Var;
        this.f226861i = jxVar;
        this.f226862m = vc0Var;
        this.f226863n = h0Var;
        this.f226864o = list;
        this.f226865p = bArr;
        this.f226866q = str;
        this.f226867r = nb0Var;
        this.f226868s = context;
        this.f226869t = laVar;
        this.f226870u = z16;
        this.f226871v = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n6(this.f226860h, this.f226861i, this.f226862m, this.f226863n, this.f226864o, this.f226865p, this.f226866q, this.f226867r, this.f226868s, this.f226869t, this.f226870u, this.f226871v, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0235 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0263 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 652
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.n6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

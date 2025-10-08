package s85;

import android.content.Context;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f353857d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f353858e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f353859f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f353860g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ de4.t f353861h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f353862i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f353863m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f353864n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ ArrayList f353865o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(String str, boolean z16, Context context, de4.t tVar, int i16, long j16, long j17, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f353858e = str;
        this.f353859f = z16;
        this.f353860g = context;
        this.f353861h = tVar;
        this.f353862i = i16;
        this.f353863m = j16;
        this.f353864n = j17;
        this.f353865o = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f353858e, this.f353859f, this.f353860g, this.f353861h, this.f353862i, this.f353863m, this.f353864n, this.f353865o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s85.b1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
